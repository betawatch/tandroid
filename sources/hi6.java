// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;

    public /* synthetic */ hi6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = pi6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                pi6Var.r.a();
                break;
            case 1:
                pi6Var.g();
                break;
            case 2:
                o8 o8Var2 = pi6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                pi6Var.d();
                break;
            default:
                pi6Var.r.e();
                break;
        }
    }
}
