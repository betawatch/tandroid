// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny4 b;

    public /* synthetic */ ly4(ny4 ny4Var, byte b) {
        this.a = b;
        this.b = ny4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                ny4Var.c(null);
                break;
            default:
                ny4Var.d();
                break;
        }
    }
}
