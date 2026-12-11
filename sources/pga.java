// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pga implements View.OnClickListener {
    public final /* synthetic */ xga a;

    public pga(xga xgaVar) {
        this.a = xgaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ca9 ca9Var = this.a.j1;
        if (ca9Var.b() || ca9Var.getAnimatedDrawable() == null) {
            return;
        }
        ca9Var.getAnimatedDrawable().I(40);
        ca9Var.d();
    }
}
