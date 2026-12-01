// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h70 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn8 b;

    public /* synthetic */ h70(wn8 wn8Var, byte b) {
        this.a = b;
        this.b = wn8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wn8 wn8Var = this.b;
        switch (b) {
            case 0:
                wn8Var.b(true);
                break;
            case 1:
                wn8Var.b(true);
                break;
            case 2:
                wn8Var.b(true);
                break;
            default:
                wn8Var.b(true);
                break;
        }
    }
}
