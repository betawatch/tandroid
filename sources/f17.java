// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class f17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p17 b;

    public /* synthetic */ f17(p17 p17Var, byte b) {
        this.a = b;
        this.b = p17Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p17 p17Var = this.b;
        switch (b) {
            case 0:
                p17Var.dismiss();
                break;
            default:
                if (p17Var.r.g()) {
                    p17Var.f.getClass();
                    d27.j(2);
                }
                p17Var.dismiss();
                break;
        }
    }
}
