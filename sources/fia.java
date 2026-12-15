// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fia implements View.OnClickListener {
    public final /* synthetic */ nia a;

    public fia(nia niaVar) {
        this.a = niaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jb9 jb9Var = this.a.j1;
        if (jb9Var.b() || jb9Var.getAnimatedDrawable() == null) {
            return;
        }
        jb9Var.getAnimatedDrawable().I(40);
        jb9Var.d();
    }
}
