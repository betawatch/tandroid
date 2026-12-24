// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ft3 c;

    public /* synthetic */ us3(boolean z, ft3 ft3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = ft3Var;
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
                ft3 ft3Var = this.c;
                ft3[] ft3VarArr = DictationAsr.a;
                if (z3 == (ft3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(ft3Var.o);
                    ft3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((gt3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                ft3 ft3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (ju3.d() && (e = ju3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = ju3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: zs3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        ft3[] ft3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", ju3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int G = DictationAsr.G(ft3Var2.b(), ju3.f(a, ft3Var2.c), ft3Var2, z4);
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
                ft3Var2.m = false;
                if (z5) {
                    pq7.f1().edit().putLong("tinyasr_checked_" + ft3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(ft3Var2);
                synchronized (ft3Var2.p) {
                    if (N) {
                        Iterator it = ft3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    ft3Var2.p.clear();
                }
                if (!N) {
                    cn.g3(new us3(z2 ? 1 : 0, ft3Var2, z ? 1 : 0));
                } else if (z6 || ft3Var2.f == 0) {
                    ft3Var2.l = true;
                    DictationAsr.e.execute(new at3(ft3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
