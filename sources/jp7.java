// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ jp7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.e1();
                break;
            default:
                hq7Var.finishPreviewFragment();
                break;
        }
    }
}
