// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rfa implements View.OnClickListener {
    public final /* synthetic */ zfa a;

    public rfa(zfa zfaVar) {
        this.a = zfaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        x89 x89Var = this.a.j1;
        if (x89Var.b() || x89Var.getAnimatedDrawable() == null) {
            return;
        }
        x89Var.getAnimatedDrawable().I(40);
        x89Var.d();
    }
}
