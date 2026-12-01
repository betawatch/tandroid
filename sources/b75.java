// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo7 b;

    public /* synthetic */ b75(wo7 wo7Var, byte b) {
        this.a = b;
        this.b = wo7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wo7 wo7Var = this.b;
        switch (b) {
            case 0:
                wo7Var.dismiss();
                break;
            default:
                wo7Var.dismiss();
                break;
        }
    }
}
