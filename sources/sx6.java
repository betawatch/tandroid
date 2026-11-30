// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sx6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy6 b;

    public /* synthetic */ sx6(cy6 cy6Var, byte b) {
        this.a = b;
        this.b = cy6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cy6 cy6Var = this.b;
        switch (b) {
            case 0:
                cy6Var.dismiss();
                break;
            default:
                if (cy6Var.r.g()) {
                    cy6Var.f.getClass();
                    qy6.j(2);
                }
                cy6Var.dismiss();
                break;
        }
    }
}
