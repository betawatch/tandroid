// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;

    public /* synthetic */ sp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.finishPreviewFragment();
                break;
            default:
                gq7Var.V0();
                break;
        }
    }
}
