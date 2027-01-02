// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class om3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ym3 c;

    public /* synthetic */ om3(boolean z, ym3 ym3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = ym3Var;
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
                ym3 ym3Var = this.c;
                ym3[] ym3VarArr = DictationAsr.a;
                if (z3 == (ym3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(ym3Var.o);
                    ym3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((zm3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                ym3 ym3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (eo3.d() && (e = eo3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = eo3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: sm3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        ym3[] ym3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", eo3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int G = DictationAsr.G(ym3Var2.a(), eo3.f(a, ym3Var2.c), ym3Var2, z4);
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
                ym3Var2.m = false;
                if (z5) {
                    rd7.g1().edit().putLong("tinyasr_checked_" + ym3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean M = DictationAsr.M(ym3Var2);
                synchronized (ym3Var2.p) {
                    if (M) {
                        Iterator it = ym3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.e0((String) it.next());
                        }
                    }
                    ym3Var2.p.clear();
                }
                if (!M) {
                    pm.h3(new om3(z2 ? 1 : 0, ym3Var2, z ? 1 : 0));
                } else if (z6 || ym3Var2.f == 0) {
                    ym3Var2.l = true;
                    DictationAsr.e.execute(new tm3(ym3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
