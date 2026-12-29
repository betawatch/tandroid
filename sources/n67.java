// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class n67 implements z67, a77 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f77 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n67(f77 f77Var, int i, byte b) {
        this.a = b;
        this.b = f77Var;
        this.c = i;
    }

    @Override // a77
    public final void a(sq8 sq8Var, j47 j47Var, List list) {
        byte b = this.a;
        int i = this.c;
        f77 f77Var = this.b;
        switch (b) {
            case 1:
                sq8Var.Z(f77Var.f(j47Var, sq8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    sq8Var.r0(list, f77Var.f(j47Var, sq8Var, i), f77Var.f(j47Var, sq8Var, i + 1));
                    break;
                } else {
                    sq8Var.A0(f77Var.f(j47Var, sq8Var, i), (u07) list.get(0));
                    break;
                }
            default:
                sq8Var.Z(f77Var.f(j47Var, sq8Var, i), list);
                break;
        }
    }

    @Override // z67
    public final void d(sq8 sq8Var, j47 j47Var) {
        byte b = this.a;
        int i = this.c;
        f77 f77Var = this.b;
        switch (b) {
            case 0:
                sq8Var.W(f77Var.f(j47Var, sq8Var, i));
                break;
            default:
                sq8Var.O(f77Var.f(j47Var, sq8Var, i));
                break;
        }
    }
}
