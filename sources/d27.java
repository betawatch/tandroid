// default package

import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class d27 implements p27, q27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v27 b;
    public final /* synthetic */ int c;

    public /* synthetic */ d27(v27 v27Var, int i, byte b) {
        this.a = b;
        this.b = v27Var;
        this.c = i;
    }

    @Override // q27
    public final void c(el8 el8Var, a07 a07Var, List list) {
        byte b = this.a;
        int i = this.c;
        v27 v27Var = this.b;
        switch (b) {
            case 1:
                el8Var.Z(v27Var.f(a07Var, el8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    el8Var.r0(list, v27Var.f(a07Var, el8Var, i), v27Var.f(a07Var, el8Var, i + 1));
                    break;
                } else {
                    el8Var.A0(v27Var.f(a07Var, el8Var, i), (iw6) list.get(0));
                    break;
                }
            default:
                el8Var.Z(v27Var.f(a07Var, el8Var, i), list);
                break;
        }
    }

    @Override // p27
    public final void e(el8 el8Var, a07 a07Var) {
        byte b = this.a;
        int i = this.c;
        v27 v27Var = this.b;
        switch (b) {
            case 0:
                el8Var.W(v27Var.f(a07Var, el8Var, i));
                break;
            default:
                el8Var.O(v27Var.f(a07Var, el8Var, i));
                break;
        }
    }
}
