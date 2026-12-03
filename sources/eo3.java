// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ mo3 c;

    public /* synthetic */ eo3(boolean z, mo3 mo3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = mo3Var;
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
                mo3 mo3Var = this.c;
                mo3[] mo3VarArr = DictationAsr.a;
                if (z3 == (mo3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(mo3Var.l);
                    mo3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((no3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                mo3 mo3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (rp3.d() && (e = rp3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = rp3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: jo3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        mo3[] mo3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", rp3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int v = DictationAsr.v(mo3Var2.b(), rp3.f(a, mo3Var2.c), mo3Var2, z4);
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
                mo3Var2.j = false;
                if (z6) {
                    ah7.e1().edit().putLong("tinyasr_checked_" + mo3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean z8 = DictationAsr.z(mo3Var2);
                synchronized (mo3Var2.m) {
                    if (z8) {
                        Iterator it = mo3Var2.m.iterator();
                        while (it.hasNext()) {
                            DictationAsr.O((String) it.next());
                        }
                    }
                    mo3Var2.m.clear();
                }
                if (!z8) {
                    pl.e3(new eo3(z2 ? 1 : 0, mo3Var2, z ? 1 : 0));
                } else if (z5 || mo3Var2.f == 0) {
                    mo3Var2.i = true;
                    DictationAsr.e.execute(new io3(mo3Var2, (byte) 1));
                }
                DictationAsr.o();
                return;
        }
    }
}
