// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn4 b;

    public /* synthetic */ cn4(mn4 mn4Var, byte b) {
        this.a = b;
        this.b = mn4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mn4 mn4Var = this.b;
        switch (b) {
            case 0:
                mn4Var.f();
                break;
            case 1:
                mn4Var.f();
                break;
            default:
                mn4Var.f();
                break;
        }
    }
}
