// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class la5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as7 b;

    public /* synthetic */ la5(as7 as7Var, byte b) {
        this.a = b;
        this.b = as7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        as7 as7Var = this.b;
        switch (b) {
            case 0:
                as7Var.dismiss();
                break;
            default:
                as7Var.dismiss();
                break;
        }
    }
}
