// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bka implements View.OnClickListener {
    public final /* synthetic */ jka a;

    public bka(jka jkaVar) {
        this.a = jkaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fd9 fd9Var = this.a.j1;
        if (fd9Var.b() || fd9Var.getAnimatedDrawable() == null) {
            return;
        }
        fd9Var.getAnimatedDrawable().I(40);
        fd9Var.d();
    }
}
