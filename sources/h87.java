// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h87 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r87 b;

    public /* synthetic */ h87(r87 r87Var, byte b) {
        this.a = b;
        this.b = r87Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                r87Var.dismiss();
                break;
            default:
                if (r87Var.r.g()) {
                    r87Var.f.getClass();
                    g97.j(2);
                }
                r87Var.dismiss();
                break;
        }
    }
}
