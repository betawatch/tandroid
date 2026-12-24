// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class kc7 implements wc7, xc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ kc7(cd7 cd7Var, int i, byte b) {
        this.a = b;
        this.b = cd7Var;
        this.c = i;
    }

    @Override // xc7
    public final void a(px8 px8Var, ha7 ha7Var, List list) {
        byte b = this.a;
        int i = this.c;
        cd7 cd7Var = this.b;
        switch (b) {
            case 1:
                px8Var.Z(cd7Var.f(ha7Var, px8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    px8Var.r0(list, cd7Var.f(ha7Var, px8Var, i), cd7Var.f(ha7Var, px8Var, i + 1));
                    break;
                } else {
                    px8Var.A0(cd7Var.f(ha7Var, px8Var, i), (s67) list.get(0));
                    break;
                }
            default:
                px8Var.Z(cd7Var.f(ha7Var, px8Var, i), list);
                break;
        }
    }

    @Override // wc7
    public final void g(px8 px8Var, ha7 ha7Var) {
        byte b = this.a;
        int i = this.c;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                px8Var.W(cd7Var.f(ha7Var, px8Var, i));
                break;
            default:
                px8Var.O(cd7Var.f(ha7Var, px8Var, i));
                break;
        }
    }
}
