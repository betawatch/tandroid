// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ uo3 c;

    public /* synthetic */ mo3(boolean z, uo3 uo3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = uo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        CountDownLatch e;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                boolean z3 = this.b;
                uo3 uo3Var = this.c;
                uo3[] uo3VarArr = DictationAsr.a;
                if (z3 == (uo3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(uo3Var.o);
                    uo3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((vo3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                uo3 uo3Var2 = this.c;
                DictationAsr.t().mkdirs();
                if (yp3.d() && (e = yp3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = yp3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: so3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        uo3[] uo3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.w("silero_vad.onnx", yp3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int w = DictationAsr.w(uo3Var2.b(), yp3.f(a, uo3Var2.c), uo3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, w};
                int i3 = 0;
                boolean z5 = false;
                boolean z6 = true;
                while (i3 < 2) {
                    int i4 = iArr[i3];
                    boolean z7 = z6;
                    if (i4 < 0) {
                        z7 = false;
                    }
                    if (i4 > 0) {
                        z5 = true;
                    }
                    i3++;
                    z6 = z7;
                    z5 = z5;
                }
                uo3Var2.m = false;
                if (z6) {
                    li7.e1().edit().putLong("tinyasr_checked_" + uo3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean B = DictationAsr.B(uo3Var2);
                synchronized (uo3Var2.p) {
                    if (B) {
                        Iterator it = uo3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.R((String) it.next());
                        }
                    }
                    uo3Var2.p.clear();
                }
                if (!B) {
                    am.f3(new mo3(z2 ? 1 : 0, uo3Var2, z ? 1 : 0));
                } else if (z5 || uo3Var2.f == 0) {
                    uo3Var2.l = true;
                    DictationAsr.e.execute(new qo3(uo3Var2, (byte) 1));
                }
                DictationAsr.p();
                return;
        }
    }
}
