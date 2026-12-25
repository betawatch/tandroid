// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu0 b;

    public /* synthetic */ ut0(cu0 cu0Var, byte b) {
        this.a = b;
        this.b = cu0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cu0 cu0Var = this.b;
        switch (b) {
            case 0:
                cya cyaVar = cu0Var.J;
                hob hobVar = cu0Var.a;
                cyaVar.a(hobVar == null ? "" : hobVar.E);
                break;
            default:
                cu0Var.J.b(cu0Var.a.E);
                break;
        }
    }
}
