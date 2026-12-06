// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ qo1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        k97 k97Var;
        k97 k97Var2;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                return gw1Var.M9();
            case 1:
                gw1 gw1Var2 = this.b;
                byte b2 = gw1Var2.mc;
                if (b2 == 1 && (k97Var2 = gw1Var2.H5) != null) {
                    gw1Var2.k(k97Var2.f1(), 0, true, 0, true, 0);
                    return true;
                }
                if (gw1Var2.x5 == null || b2 != 2 || (k97Var = gw1Var2.F5) == null) {
                    return false;
                }
                gw1Var2.k(k97Var.f1(), 0, true, 0, true, 0);
                return true;
            default:
                k97 k97Var3 = gw1Var.v5;
                if (k97Var3 == null) {
                    return false;
                }
                if (!ul.g(k97Var3.T0)) {
                    return true;
                }
                new h41(s21.a(gw1Var.getParentActivity()), gw1Var.Da).k(false).j();
                return true;
        }
    }
}
