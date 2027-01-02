// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i07 implements u07, v07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a17 b;
    public final /* synthetic */ int c;

    public /* synthetic */ i07(a17 a17Var, int i, byte b) {
        this.a = b;
        this.b = a17Var;
        this.c = i;
    }

    @Override // v07
    public final void a(ej8 ej8Var, ey6 ey6Var, List list) {
        byte b = this.a;
        int i = this.c;
        a17 a17Var = this.b;
        switch (b) {
            case 1:
                ej8Var.Z(a17Var.f(ey6Var, ej8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    ej8Var.r0(list, a17Var.f(ey6Var, ej8Var, i), a17Var.f(ey6Var, ej8Var, i + 1));
                    break;
                } else {
                    ej8Var.A0(a17Var.f(ey6Var, ej8Var, i), (pu6) list.get(0));
                    break;
                }
            default:
                ej8Var.Z(a17Var.f(ey6Var, ej8Var, i), list);
                break;
        }
    }

    @Override // u07
    public final void d(ej8 ej8Var, ey6 ey6Var) {
        byte b = this.a;
        int i = this.c;
        a17 a17Var = this.b;
        switch (b) {
            case 0:
                ej8Var.W(a17Var.f(ey6Var, ej8Var, i));
                break;
            default:
                ej8Var.O(a17Var.f(ey6Var, ej8Var, i));
                break;
        }
    }
}
