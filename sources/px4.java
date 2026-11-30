// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class px4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx4 b;

    public /* synthetic */ px4(rx4 rx4Var, byte b) {
        this.a = b;
        this.b = rx4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                rx4Var.c(null);
                break;
            default:
                rx4Var.d();
                break;
        }
    }
}
