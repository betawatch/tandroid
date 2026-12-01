// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r34 b;

    public /* synthetic */ e14(r34 r34Var, byte b) {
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
                j14 j14Var = r34Var.x.R.H0;
                if (!j14Var.G) {
                    j14Var.d(true);
                    Utilities.B(new e14(r34Var, (byte) 1), new q34(r34Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = r34Var.r;
                ArrayList arrayList2 = r34Var.h;
                s34 s34Var = r34Var.x;
                x34 x34Var = s34Var.R;
                if (s34Var.N == r34Var.b) {
                    arrayList2.remove(arrayList);
                    s34Var.F = r34Var.c;
                    s34Var.G = r34Var.d;
                    s34Var.H = r34Var.e;
                    s34Var.I = r34Var.f;
                    s34Var.J = arrayList2;
                    s34Var.K = r34Var.n;
                    s34Var.L = new ArrayList(arrayList);
                    x34Var.H0.d(false);
                    bc9 adapter = x34Var.E0.getAdapter();
                    s34 s34Var2 = x34Var.A0;
                    if (adapter != s34Var2) {
                        x34Var.E0.setAdapter(s34Var2);
                    }
                    s34Var.f();
                    break;
                }
                break;
        }
    }
}
