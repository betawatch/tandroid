// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dv4 b;

    public /* synthetic */ tu4(dv4 dv4Var, byte b) {
        this.a = b;
        this.b = dv4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dv4 dv4Var = this.b;
        switch (b) {
            case 0:
                dv4Var.f();
                break;
            case 1:
                dv4Var.f();
                break;
            default:
                dv4Var.f();
                break;
        }
    }
}
