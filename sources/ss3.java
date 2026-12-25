// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dt3 c;

    public /* synthetic */ ss3(boolean z, dt3 dt3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = dt3Var;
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
                dt3 dt3Var = this.c;
                dt3[] dt3VarArr = DictationAsr.a;
                if (z3 == (dt3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(dt3Var.o);
                    dt3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((et3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                dt3 dt3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (hu3.d() && (e = hu3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = hu3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: xs3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        dt3[] dt3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", hu3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int G = DictationAsr.G(dt3Var2.b(), hu3.f(a, dt3Var2.c), dt3Var2, z4);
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
                dt3Var2.m = false;
                if (z5) {
                    cq7.g1().edit().putLong("tinyasr_checked_" + dt3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(dt3Var2);
                synchronized (dt3Var2.p) {
                    if (N) {
                        Iterator it = dt3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    dt3Var2.p.clear();
                }
                if (!N) {
                    cn.g3(new ss3(z2 ? 1 : 0, dt3Var2, z ? 1 : 0));
                } else if (z6 || dt3Var2.f == 0) {
                    dt3Var2.l = true;
                    DictationAsr.e.execute(new ys3(dt3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
