// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp4 b;

    public /* synthetic */ ro4(bp4 bp4Var, byte b) {
        this.a = b;
        this.b = bp4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bp4 bp4Var = this.b;
        switch (b) {
            case 0:
                bp4Var.f();
                break;
            case 1:
                bp4Var.f();
                break;
            default:
                bp4Var.f();
                break;
        }
    }
}
