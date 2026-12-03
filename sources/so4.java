// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class so4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp4 b;

    public /* synthetic */ so4(cp4 cp4Var, byte b) {
        this.a = b;
        this.b = cp4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cp4 cp4Var = this.b;
        switch (b) {
            case 0:
                cp4Var.f();
                break;
            case 1:
                cp4Var.f();
                break;
            default:
                cp4Var.f();
                break;
        }
    }
}
