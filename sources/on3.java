// default package

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ un3 c;

    public /* synthetic */ on3(boolean z, un3 un3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = un3Var;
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
                un3 un3Var = this.c;
                un3[] un3VarArr = DictationAsr.a;
                if (z3 == (un3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(un3Var.l);
                    un3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((vn3) obj).a(z3);
                    }
                    break;
                }
                break;
            default:
                final boolean z4 = this.b;
                un3 un3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (xo3.d() && (e = xo3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = xo3.a();
                Future submit = DictationAsr.f.submit(new Callable() { // from class: sn3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        un3[] un3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", xo3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int v = DictationAsr.v(un3Var2.b(), xo3.f(a, un3Var2.c), un3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, v};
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
                un3Var2.j = false;
                if (z6) {
                    ye7.f1().edit().putLong("tinyasr_checked_" + un3Var2.a, System.currentTimeMillis()).apply();
                }
                if (DictationAsr.z(un3Var2) && (z5 || un3Var2.f == 0)) {
                    un3Var2.i = true;
                    DictationAsr.d.execute(new rn3(un3Var2, (byte) 1));
                } else if (!DictationAsr.z(un3Var2)) {
                    hm.c3(new on3(z2 ? 1 : 0, un3Var2, z ? 1 : 0));
                }
                DictationAsr.o();
                break;
        }
    }
}
