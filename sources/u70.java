// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u70 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo8 b;

    public /* synthetic */ u70(lo8 lo8Var, byte b) {
        this.a = b;
        this.b = lo8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lo8 lo8Var = this.b;
        switch (b) {
            case 0:
                lo8Var.b(true);
                break;
            case 1:
                lo8Var.b(true);
                break;
            case 2:
                lo8Var.b(true);
                break;
            default:
                lo8Var.b(true);
                break;
        }
    }
}
