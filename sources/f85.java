// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp7 b;

    public /* synthetic */ f85(xp7 xp7Var, byte b) {
        this.a = b;
        this.b = xp7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xp7 xp7Var = this.b;
        switch (b) {
            case 0:
                xp7Var.dismiss();
                break;
            default:
                xp7Var.dismiss();
                break;
        }
    }
}
