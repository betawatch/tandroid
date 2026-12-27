// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt0 b;

    public /* synthetic */ qt0(yt0 yt0Var, byte b) {
        this.a = b;
        this.b = yt0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yt0 yt0Var = this.b;
        switch (b) {
            case 0:
                uxa uxaVar = yt0Var.J;
                aob aobVar = yt0Var.a;
                uxaVar.a(aobVar == null ? "" : aobVar.E);
                break;
            default:
                yt0Var.J.b(yt0Var.a.E);
                break;
        }
    }
}
