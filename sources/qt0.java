// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                tya tyaVar = yt0Var.J;
                zob zobVar = yt0Var.a;
                tyaVar.a(zobVar == null ? "" : zobVar.E);
                break;
            default:
                yt0Var.J.b(yt0Var.a.E);
                break;
        }
    }
}
