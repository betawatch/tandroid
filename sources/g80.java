// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g80 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as8 b;

    public /* synthetic */ g80(as8 as8Var, byte b) {
        this.a = b;
        this.b = as8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        as8 as8Var = this.b;
        switch (b) {
            case 0:
                as8Var.b(true);
                break;
            case 1:
                as8Var.b(true);
                break;
            case 2:
                as8Var.b(true);
                break;
            default:
                as8Var.b(true);
                break;
        }
    }
}
