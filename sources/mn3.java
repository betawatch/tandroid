// default package

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ tn3 c;

    public /* synthetic */ mn3(boolean z, tn3 tn3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = tn3Var;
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
                tn3 tn3Var = this.c;
                tn3[] tn3VarArr = DictationAsr.a;
                if (z3 == (tn3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(tn3Var.l);
                    tn3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((un3) obj).a(z3);
                    }
                    break;
                }
                break;
            default:
                final boolean z4 = this.b;
                tn3 tn3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (xo3.d() && (e = xo3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = xo3.a();
                Future submit = DictationAsr.f.submit(new Callable() { // from class: rn3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        tn3[] tn3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", xo3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int v = DictationAsr.v(tn3Var2.b(), xo3.f(a, tn3Var2.c), tn3Var2, z4);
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
                tn3Var2.j = false;
                if (z6) {
                    fg7.e1().edit().putLong("tinyasr_checked_" + tn3Var2.a, System.currentTimeMillis()).apply();
                }
                if (DictationAsr.z(tn3Var2) && (z5 || tn3Var2.f == 0)) {
                    tn3Var2.i = true;
                    DictationAsr.d.execute(new qn3(tn3Var2, (byte) 1));
                } else if (!DictationAsr.z(tn3Var2)) {
                    gl.d3(new mn3(z2 ? 1 : 0, tn3Var2, z ? 1 : 0));
                }
                DictationAsr.o();
                break;
        }
    }
}
