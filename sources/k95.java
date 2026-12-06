// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class k95 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u95 b;

    public /* synthetic */ k95(u95 u95Var, byte b) {
        this.a = b;
        this.b = u95Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        u95 u95Var = this.b;
        switch (b) {
            case 0:
                if (!u95Var.a() && !u95Var.d) {
                    u95Var.d = false;
                    if (!u95Var.f) {
                        u95Var.f = true;
                        u95Var.b.c();
                    }
                    if (!u95Var.e) {
                        u95Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!u95Var.a() && !u95Var.d) {
                    u95Var.d = false;
                    if (!u95Var.f) {
                        u95Var.f = true;
                        u95Var.b.c();
                    }
                    if (!u95Var.e) {
                        u95Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
