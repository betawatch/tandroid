// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;

    public /* synthetic */ so7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.finishPreviewFragment();
                break;
            default:
                ep7Var.T0();
                break;
        }
    }
}
