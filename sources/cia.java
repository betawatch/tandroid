// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cia implements View.OnClickListener {
    public final /* synthetic */ kia a;

    public cia(kia kiaVar) {
        this.a = kiaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gb9 gb9Var = this.a.j1;
        if (gb9Var.b() || gb9Var.getAnimatedDrawable() == null) {
            return;
        }
        gb9Var.getAnimatedDrawable().I(40);
        gb9Var.d();
    }
}
