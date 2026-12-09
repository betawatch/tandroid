// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class s47 implements e57, f57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k57 b;
    public final /* synthetic */ int c;

    public /* synthetic */ s47(k57 k57Var, int i, byte b) {
        this.a = b;
        this.b = k57Var;
        this.c = i;
    }

    @Override // f57
    public final void b(po8 po8Var, p27 p27Var, List list) {
        byte b = this.a;
        int i = this.c;
        k57 k57Var = this.b;
        switch (b) {
            case 1:
                po8Var.Z(k57Var.f(p27Var, po8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    po8Var.r0(list, k57Var.f(p27Var, po8Var, i), k57Var.f(p27Var, po8Var, i + 1));
                    break;
                } else {
                    po8Var.A0(k57Var.f(p27Var, po8Var, i), (yy6) list.get(0));
                    break;
                }
            default:
                po8Var.Z(k57Var.f(p27Var, po8Var, i), list);
                break;
        }
    }

    @Override // e57
    public final void f(po8 po8Var, p27 p27Var) {
        byte b = this.a;
        int i = this.c;
        k57 k57Var = this.b;
        switch (b) {
            case 0:
                po8Var.W(k57Var.f(p27Var, po8Var, i));
                break;
            default:
                po8Var.O(k57Var.f(p27Var, po8Var, i));
                break;
        }
    }
}
