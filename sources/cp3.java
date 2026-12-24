// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ np3 c;

    public /* synthetic */ cp3(boolean z, np3 np3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = np3Var;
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
                np3 np3Var = this.c;
                np3[] np3VarArr = DictationAsr.a;
                if (z3 == (np3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(np3Var.o);
                    np3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((op3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                np3 np3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (rq3.d() && (e = rq3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = rq3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: ip3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        np3[] np3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", rq3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int G = DictationAsr.G(np3Var2.b(), rq3.f(a, np3Var2.c), np3Var2, z4);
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
                np3Var2.m = false;
                if (z5) {
                    pk7.e1().edit().putLong("tinyasr_checked_" + np3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(np3Var2);
                synchronized (np3Var2.p) {
                    if (N) {
                        Iterator it = np3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    np3Var2.p.clear();
                }
                if (!N) {
                    bm.g3(new cp3(z2 ? 1 : 0, np3Var2, z ? 1 : 0));
                } else if (z6 || np3Var2.f == 0) {
                    np3Var2.l = true;
                    DictationAsr.e.execute(new xo3(np3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
