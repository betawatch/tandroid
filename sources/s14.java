// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r34 b;

    public /* synthetic */ s14(r34 r34Var, byte b) {
        this.a = b;
        this.b = r34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r34 r34Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                o14 o14Var = r34Var.x.U.K0;
                if (!o14Var.J) {
                    o14Var.d(true);
                    Utilities.C(new s14(r34Var, (byte) 1), new q34(r34Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = r34Var.r;
                ArrayList arrayList2 = r34Var.h;
                s34 s34Var = r34Var.x;
                w34 w34Var = s34Var.U;
                if (s34Var.Q == r34Var.b) {
                    arrayList2.remove(arrayList);
                    s34Var.I = r34Var.c;
                    s34Var.J = r34Var.d;
                    s34Var.K = r34Var.e;
                    s34Var.L = r34Var.f;
                    s34Var.M = arrayList2;
                    s34Var.N = r34Var.n;
                    s34Var.O = new ArrayList(arrayList);
                    w34Var.K0.d(false);
                    vb9 adapter = w34Var.H0.getAdapter();
                    s34 s34Var2 = w34Var.D0;
                    if (adapter != s34Var2) {
                        w34Var.H0.setAdapter(s34Var2);
                    }
                    s34Var.f();
                    break;
                }
                break;
        }
    }
}
