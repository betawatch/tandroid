// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class op3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ yp3 c;

    public /* synthetic */ op3(boolean z, yp3 yp3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = yp3Var;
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
                yp3 yp3Var = this.c;
                yp3[] yp3VarArr = DictationAsr.a;
                if (z3 == (yp3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(yp3Var.o);
                    yp3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((zp3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                yp3 yp3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (dr3.d() && (e = dr3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = dr3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: sp3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        yp3[] yp3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", dr3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int G = DictationAsr.G(yp3Var2.b(), dr3.f(a, yp3Var2.c), yp3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, G};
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
                yp3Var2.m = false;
                if (z5) {
                    mk7.g1().edit().putLong("tinyasr_checked_" + yp3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(yp3Var2);
                synchronized (yp3Var2.p) {
                    if (N) {
                        Iterator it = yp3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    yp3Var2.p.clear();
                }
                if (!N) {
                    nm.h3(new op3(z2 ? 1 : 0, yp3Var2, z ? 1 : 0));
                } else if (z6 || yp3Var2.f == 0) {
                    yp3Var2.l = true;
                    DictationAsr.e.execute(new tp3(yp3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
