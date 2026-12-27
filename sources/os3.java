// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ys3 c;

    public /* synthetic */ os3(boolean z, ys3 ys3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = ys3Var;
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
                ys3 ys3Var = this.c;
                ys3[] ys3VarArr = DictationAsr.a;
                if (z3 == (ys3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(ys3Var.o);
                    ys3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((zs3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                ys3 ys3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (du3.d() && (e = du3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = du3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: ss3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        ys3[] ys3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", du3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int G = DictationAsr.G(ys3Var2.b(), du3.f(a, ys3Var2.c), ys3Var2, z4);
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
                ys3Var2.m = false;
                if (z5) {
                    kq7.g1().edit().putLong("tinyasr_checked_" + ys3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(ys3Var2);
                synchronized (ys3Var2.p) {
                    if (N) {
                        Iterator it = ys3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    ys3Var2.p.clear();
                }
                if (!N) {
                    an.h3(new os3(z2 ? 1 : 0, ys3Var2, z ? 1 : 0));
                } else if (z6 || ys3Var2.f == 0) {
                    ys3Var2.l = true;
                    DictationAsr.e.execute(new ts3(ys3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
