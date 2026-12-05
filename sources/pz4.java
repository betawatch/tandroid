// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;

    public /* synthetic */ pz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.c(null);
                break;
            default:
                rz4Var.d();
                break;
        }
    }
}
