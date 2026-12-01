// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo7 b;

    public /* synthetic */ c75(wo7 wo7Var, byte b) {
        this.a = b;
        this.b = wo7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wo7 wo7Var = this.b;
        switch (b) {
            case 0:
                wo7Var.dismiss();
                break;
            default:
                wo7Var.dismiss();
                break;
        }
    }
}
