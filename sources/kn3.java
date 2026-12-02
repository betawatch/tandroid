// default package

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ sn3 c;

    public /* synthetic */ kn3(boolean z, sn3 sn3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = sn3Var;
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
                sn3 sn3Var = this.c;
                sn3[] sn3VarArr = DictationAsr.a;
                if (z3 == (sn3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(sn3Var.l);
                    sn3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((tn3) obj).a(z3);
                    }
                    break;
                }
                break;
            default:
                final boolean z4 = this.b;
                sn3 sn3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (wo3.d() && (e = wo3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = wo3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: pn3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        sn3[] sn3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", wo3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int v = DictationAsr.v(sn3Var2.b(), wo3.f(a, sn3Var2.c), sn3Var2, z4);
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
                sn3Var2.j = false;
                if (z6) {
                    fg7.e1().edit().putLong("tinyasr_checked_" + sn3Var2.a, System.currentTimeMillis()).apply();
                }
                if (DictationAsr.z(sn3Var2) && (z5 || sn3Var2.f == 0)) {
                    sn3Var2.i = true;
                    DictationAsr.e.execute(new on3(sn3Var2, (byte) 1));
                } else if (!DictationAsr.z(sn3Var2)) {
                    gl.d3(new kn3(z2 ? 1 : 0, sn3Var2, z ? 1 : 0));
                }
                DictationAsr.o();
                break;
        }
    }
}
