// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o15 b;

    public /* synthetic */ m15(o15 o15Var, byte b) {
        this.a = b;
        this.b = o15Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                o15Var.c(null);
                break;
            default:
                o15Var.d();
                break;
        }
    }
}
