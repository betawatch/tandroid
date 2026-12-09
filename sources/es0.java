// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class es0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os0 b;

    public /* synthetic */ es0(os0 os0Var, byte b) {
        this.a = b;
        this.b = os0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        os0 os0Var = this.b;
        switch (b) {
            case 0:
                foa foaVar = os0Var.a0;
                eeb eebVar = os0Var.a;
                foaVar.a(eebVar == null ? "" : eebVar.E);
                break;
            default:
                os0Var.a0.b(os0Var.a.E);
                break;
        }
    }
}
