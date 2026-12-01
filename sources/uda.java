// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uda implements View.OnClickListener {
    public final /* synthetic */ cea a;

    public uda(cea ceaVar) {
        this.a = ceaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        u69 u69Var = this.a.j1;
        if (u69Var.b() || u69Var.getAnimatedDrawable() == null) {
            return;
        }
        u69Var.getAnimatedDrawable().H(40);
        u69Var.d();
    }
}
