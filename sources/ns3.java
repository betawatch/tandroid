// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xs3 c;

    public /* synthetic */ ns3(boolean z, xs3 xs3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = xs3Var;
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
                xs3 xs3Var = this.c;
                xs3[] xs3VarArr = DictationAsr.a;
                if (z3 == (xs3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(xs3Var.o);
                    xs3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ys3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                xs3 xs3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (cu3.d() && (e = cu3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = cu3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: rs3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        xs3[] xs3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", cu3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int G = DictationAsr.G(xs3Var2.b(), cu3.f(a, xs3Var2.c), xs3Var2, z4);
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
                xs3Var2.m = false;
                if (z5) {
                    wp7.g1().edit().putLong("tinyasr_checked_" + xs3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(xs3Var2);
                synchronized (xs3Var2.p) {
                    if (N) {
                        Iterator it = xs3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    xs3Var2.p.clear();
                }
                if (!N) {
                    an.h3(new ns3(z2 ? 1 : 0, xs3Var2, z ? 1 : 0));
                } else if (z6 || xs3Var2.f == 0) {
                    xs3Var2.l = true;
                    DictationAsr.e.execute(new ss3(xs3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
