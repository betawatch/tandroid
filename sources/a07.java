// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a07 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k07 b;

    public /* synthetic */ a07(k07 k07Var, byte b) {
        this.a = b;
        this.b = k07Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        k07 k07Var = this.b;
        switch (b) {
            case 0:
                k07Var.dismiss();
                break;
            default:
                if (k07Var.r.g()) {
                    k07Var.f.getClass();
                    z07.j(2);
                }
                k07Var.dismiss();
                break;
        }
    }
}
