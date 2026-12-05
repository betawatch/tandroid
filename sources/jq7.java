// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;

    public /* synthetic */ jq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.c1();
                break;
            default:
                lr7Var.finishPreviewFragment();
                break;
        }
    }
}
