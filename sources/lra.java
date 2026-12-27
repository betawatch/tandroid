// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lra implements View.OnClickListener {
    public final /* synthetic */ tra a;

    public lra(tra traVar) {
        this.a = traVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tj9 tj9Var = this.a.m1;
        if (tj9Var.b() || tj9Var.getAnimatedDrawable() == null) {
            return;
        }
        tj9Var.getAnimatedDrawable().I(40);
        tj9Var.d();
    }
}
