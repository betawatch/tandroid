// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class e07 implements q07, r07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w07 b;
    public final /* synthetic */ int c;

    public /* synthetic */ e07(w07 w07Var, int i, byte b) {
        this.a = b;
        this.b = w07Var;
        this.c = i;
    }

    @Override // r07
    public final void b(qi8 qi8Var, by6 by6Var, List list) {
        byte b = this.a;
        int i = this.c;
        w07 w07Var = this.b;
        switch (b) {
            case 1:
                qi8Var.Z(w07Var.f(by6Var, qi8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    qi8Var.r0(list, w07Var.f(by6Var, qi8Var, i), w07Var.f(by6Var, qi8Var, i + 1));
                    break;
                } else {
                    qi8Var.A0(w07Var.f(by6Var, qi8Var, i), (ju6) list.get(0));
                    break;
                }
            default:
                qi8Var.Z(w07Var.f(by6Var, qi8Var, i), list);
                break;
        }
    }

    @Override // q07
    public final void d(qi8 qi8Var, by6 by6Var) {
        byte b = this.a;
        int i = this.c;
        w07 w07Var = this.b;
        switch (b) {
            case 0:
                qi8Var.W(w07Var.f(by6Var, qi8Var, i));
                break;
            default:
                qi8Var.O(w07Var.f(by6Var, qi8Var, i));
                break;
        }
    }
}
