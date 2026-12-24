// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class k67 implements w67, x67 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c77 b;
    public final /* synthetic */ int c;

    public /* synthetic */ k67(c77 c77Var, int i, byte b) {
        this.a = b;
        this.b = c77Var;
        this.c = i;
    }

    @Override // x67
    public final void b(br8 br8Var, g47 g47Var, List list) {
        byte b = this.a;
        int i = this.c;
        c77 c77Var = this.b;
        switch (b) {
            case 1:
                br8Var.Z(c77Var.f(g47Var, br8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    br8Var.r0(list, c77Var.f(g47Var, br8Var, i), c77Var.f(g47Var, br8Var, i + 1));
                    break;
                } else {
                    br8Var.A0(c77Var.f(g47Var, br8Var, i), (p07) list.get(0));
                    break;
                }
            default:
                br8Var.Z(c77Var.f(g47Var, br8Var, i), list);
                break;
        }
    }

    @Override // w67
    public final void g(br8 br8Var, g47 g47Var) {
        byte b = this.a;
        int i = this.c;
        c77 c77Var = this.b;
        switch (b) {
            case 0:
                br8Var.W(c77Var.f(g47Var, br8Var, i));
                break;
            default:
                br8Var.O(c77Var.f(g47Var, br8Var, i));
                break;
        }
    }
}
