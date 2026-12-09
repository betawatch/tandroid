// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q95 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;

    public /* synthetic */ q95(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.dismiss();
                break;
            default:
                lr7Var.dismiss();
                break;
        }
    }
}
