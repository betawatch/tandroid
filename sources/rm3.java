// default package

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xm3 c;

    public /* synthetic */ rm3(boolean z, xm3 xm3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = xm3Var;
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
                xm3 xm3Var = this.c;
                xm3[] xm3VarArr = DictationAsr.a;
                if (z3 == (xm3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(xm3Var.l);
                    xm3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ym3) obj).a(z3);
                    }
                    break;
                }
                break;
            default:
                final boolean z4 = this.b;
                xm3 xm3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (ao3.d() && (e = ao3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = ao3.a();
                Future submit = DictationAsr.f.submit(new Callable() { // from class: vm3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        xm3[] xm3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", ao3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int v = DictationAsr.v(xm3Var2.b(), ao3.f(a, xm3Var2.c), xm3Var2, z4);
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
                xm3Var2.j = false;
                if (z6) {
                    ce7.e1().edit().putLong("tinyasr_checked_" + xm3Var2.a, System.currentTimeMillis()).apply();
                }
                if (DictationAsr.z(xm3Var2) && (z5 || xm3Var2.f == 0)) {
                    xm3Var2.i = true;
                    DictationAsr.d.execute(new um3(xm3Var2, (byte) 1));
                } else if (!DictationAsr.z(xm3Var2)) {
                    gl.d3(new rm3(z2 ? 1 : 0, xm3Var2, z ? 1 : 0));
                }
                DictationAsr.o();
                break;
        }
    }
}
