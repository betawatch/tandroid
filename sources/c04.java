// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y14 b;

    public /* synthetic */ c04(y14 y14Var, byte b) {
        this.a = b;
        this.b = y14Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y14 y14Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                yz3 yz3Var = y14Var.x.U.K0;
                if (!yz3Var.J) {
                    yz3Var.d(true);
                    Utilities.C(new c04(y14Var, (byte) 1), new x14(y14Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = y14Var.r;
                ArrayList arrayList2 = y14Var.h;
                z14 z14Var = y14Var.x;
                d24 d24Var = z14Var.U;
                if (z14Var.Q == y14Var.b) {
                    arrayList2.remove(arrayList);
                    z14Var.I = y14Var.c;
                    z14Var.J = y14Var.d;
                    z14Var.K = y14Var.e;
                    z14Var.L = y14Var.f;
                    z14Var.M = arrayList2;
                    z14Var.N = y14Var.n;
                    z14Var.O = new ArrayList(arrayList);
                    d24Var.K0.d(false);
                    d89 adapter = d24Var.H0.getAdapter();
                    z14 z14Var2 = d24Var.D0;
                    if (adapter != z14Var2) {
                        d24Var.H0.setAdapter(z14Var2);
                    }
                    z14Var.f();
                    break;
                }
                break;
        }
    }
}
