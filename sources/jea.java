// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jea implements View.OnClickListener {
    public final /* synthetic */ rea a;

    public jea(rea reaVar) {
        this.a = reaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n79 n79Var = this.a.j1;
        if (n79Var.b() || n79Var.getAnimatedDrawable() == null) {
            return;
        }
        n79Var.getAnimatedDrawable().I(40);
        n79Var.d();
    }
}
