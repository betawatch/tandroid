// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class i37 implements u37, v37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a47 b;
    public final /* synthetic */ int c;

    public /* synthetic */ i37(a47 a47Var, int i, byte b) {
        this.a = b;
        this.b = a47Var;
        this.c = i;
    }

    @Override // v37
    public final void c(bn8 bn8Var, f17 f17Var, List list) {
        byte b = this.a;
        int i = this.c;
        a47 a47Var = this.b;
        switch (b) {
            case 1:
                bn8Var.Z(a47Var.f(f17Var, bn8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    bn8Var.r0(list, a47Var.f(f17Var, bn8Var, i), a47Var.f(f17Var, bn8Var, i + 1));
                    break;
                } else {
                    bn8Var.A0(a47Var.f(f17Var, bn8Var, i), (nx6) list.get(0));
                    break;
                }
            default:
                bn8Var.Z(a47Var.f(f17Var, bn8Var, i), list);
                break;
        }
    }

    @Override // u37
    public final void d(bn8 bn8Var, f17 f17Var) {
        byte b = this.a;
        int i = this.c;
        a47 a47Var = this.b;
        switch (b) {
            case 0:
                bn8Var.W(a47Var.f(f17Var, bn8Var, i));
                break;
            default:
                bn8Var.O(a47Var.f(f17Var, bn8Var, i));
                break;
        }
    }
}
