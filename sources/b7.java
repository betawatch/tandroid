// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c8 b;

    public /* synthetic */ b7(c8 c8Var, byte b) {
        this.a = b;
        this.b = c8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        c8 c8Var = this.b;
        switch (b) {
            case 0:
                c8Var.b();
                break;
            default:
                c8Var.b();
                break;
        }
    }
}
