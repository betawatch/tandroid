// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ yr3 c;

    public /* synthetic */ pr3(boolean z, yr3 yr3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = yr3Var;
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
                yr3 yr3Var = this.c;
                yr3[] yr3VarArr = DictationAsr.a;
                if (z3 == (yr3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(yr3Var.o);
                    yr3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((zr3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                yr3 yr3Var2 = this.c;
                DictationAsr.u().mkdirs();
                if (ct3.d() && (e = ct3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = ct3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: wr3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        yr3[] yr3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.x("silero_vad.onnx", ct3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int x = DictationAsr.x(yr3Var2.b(), ct3.f(a, yr3Var2.c), yr3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, x};
                boolean z5 = true;
                int i3 = 0;
                boolean z6 = false;
                while (i3 < 2) {
                    int i4 = iArr[i3];
                    boolean z7 = z5;
                    if (i4 < 0) {
                        z7 = false;
                    }
                    if (i4 > 0) {
                        z6 = true;
                    }
                    i3++;
                    z5 = z7;
                    z6 = z6;
                }
                yr3Var2.m = false;
                if (z5) {
                    ep7.e1().edit().putLong("tinyasr_checked_" + yr3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean D = DictationAsr.D(yr3Var2);
                synchronized (yr3Var2.p) {
                    if (D) {
                        Iterator it = yr3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.V((String) it.next());
                        }
                    }
                    yr3Var2.p.clear();
                }
                if (!D) {
                    cm.f3(new pr3(z2 ? 1 : 0, yr3Var2, z ? 1 : 0));
                } else if (z6 || yr3Var2.f == 0) {
                    yr3Var2.l = true;
                    DictationAsr.e.execute(new lr3(yr3Var2, (byte) 0));
                }
                DictationAsr.p();
                return;
        }
    }
}
