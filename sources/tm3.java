// default package

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ an3 c;

    public /* synthetic */ tm3(boolean z, an3 an3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = an3Var;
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
                an3 an3Var = this.c;
                an3[] an3VarArr = DictationAsr.a;
                if (z3 == (an3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(an3Var.l);
                    an3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((bn3) obj).a(z3);
                    }
                    break;
                }
                break;
            default:
                final boolean z4 = this.b;
                an3 an3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (do3.d() && (e = do3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = do3.a();
                Future submit = DictationAsr.f.submit(new Callable() { // from class: ym3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        an3[] an3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", do3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int v = DictationAsr.v(an3Var2.b(), do3.f(a, an3Var2.c), an3Var2, z4);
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
                an3Var2.j = false;
                if (z6) {
                    ef7.e1().edit().putLong("tinyasr_checked_" + an3Var2.a, System.currentTimeMillis()).apply();
                }
                if (DictationAsr.z(an3Var2) && (z5 || an3Var2.f == 0)) {
                    an3Var2.i = true;
                    DictationAsr.d.execute(new xm3(an3Var2, (byte) 1));
                } else if (!DictationAsr.z(an3Var2)) {
                    hl.d3(new tm3(z2 ? 1 : 0, an3Var2, z ? 1 : 0));
                }
                DictationAsr.o();
                break;
        }
    }
}
