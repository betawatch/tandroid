// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q34 b;

    public /* synthetic */ d14(q34 q34Var, byte b) {
        this.a = b;
        this.b = q34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q34 q34Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                i14 i14Var = q34Var.x.R.H0;
                if (!i14Var.G) {
                    i14Var.d(true);
                    Utilities.B(new d14(q34Var, (byte) 1), new p34(q34Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = q34Var.r;
                ArrayList arrayList2 = q34Var.h;
                r34 r34Var = q34Var.x;
                w34 w34Var = r34Var.R;
                if (r34Var.N == q34Var.b) {
                    arrayList2.remove(arrayList);
                    r34Var.F = q34Var.c;
                    r34Var.G = q34Var.d;
                    r34Var.H = q34Var.e;
                    r34Var.I = q34Var.f;
                    r34Var.J = arrayList2;
                    r34Var.K = q34Var.n;
                    r34Var.L = new ArrayList(arrayList);
                    w34Var.H0.d(false);
                    cc9 adapter = w34Var.E0.getAdapter();
                    r34 r34Var2 = w34Var.A0;
                    if (adapter != r34Var2) {
                        w34Var.E0.setAdapter(r34Var2);
                    }
                    r34Var.f();
                    break;
                }
                break;
        }
    }
}
