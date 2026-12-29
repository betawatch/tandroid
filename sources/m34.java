// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o54 b;

    public /* synthetic */ m34(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o54 o54Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                i34 i34Var = o54Var.x.U.K0;
                if (!i34Var.J) {
                    i34Var.d(true);
                    Utilities.C(new m34(o54Var, (byte) 1), new n54(o54Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = o54Var.r;
                ArrayList arrayList2 = o54Var.h;
                p54 p54Var = o54Var.x;
                u54 u54Var = p54Var.U;
                if (p54Var.Q == o54Var.b) {
                    arrayList2.remove(arrayList);
                    p54Var.I = o54Var.c;
                    p54Var.J = o54Var.d;
                    p54Var.K = o54Var.e;
                    p54Var.L = o54Var.f;
                    p54Var.M = arrayList2;
                    p54Var.N = o54Var.n;
                    p54Var.O = new ArrayList(arrayList);
                    u54Var.K0.d(false);
                    gh9 adapter = u54Var.H0.getAdapter();
                    p54 p54Var2 = u54Var.D0;
                    if (adapter != p54Var2) {
                        u54Var.H0.setAdapter(p54Var2);
                    }
                    p54Var.f();
                    break;
                }
                break;
        }
    }
}
