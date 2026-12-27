// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p87 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z87 b;

    public /* synthetic */ p87(z87 z87Var, byte b) {
        this.a = b;
        this.b = z87Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z87 z87Var = this.b;
        switch (b) {
            case 0:
                z87Var.dismiss();
                break;
            default:
                if (z87Var.r.g()) {
                    z87Var.f.getClass();
                    n97.j(2);
                }
                z87Var.dismiss();
                break;
        }
    }
}
