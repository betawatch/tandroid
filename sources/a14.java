// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n34 b;

    public /* synthetic */ a14(n34 n34Var, byte b) {
        this.a = b;
        this.b = n34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n34 n34Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                f14 f14Var = n34Var.x.R.H0;
                if (!f14Var.G) {
                    f14Var.d(true);
                    Utilities.B(new a14(n34Var, (byte) 1), new m34(n34Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = n34Var.r;
                ArrayList arrayList2 = n34Var.h;
                o34 o34Var = n34Var.x;
                t34 t34Var = o34Var.R;
                if (o34Var.N == n34Var.b) {
                    arrayList2.remove(arrayList);
                    o34Var.F = n34Var.c;
                    o34Var.G = n34Var.d;
                    o34Var.H = n34Var.e;
                    o34Var.I = n34Var.f;
                    o34Var.J = arrayList2;
                    o34Var.K = n34Var.n;
                    o34Var.L = new ArrayList(arrayList);
                    t34Var.H0.d(false);
                    aa9 adapter = t34Var.E0.getAdapter();
                    o34 o34Var2 = t34Var.A0;
                    if (adapter != o34Var2) {
                        t34Var.E0.setAdapter(o34Var2);
                    }
                    o34Var.f();
                    break;
                }
                break;
        }
    }
}
