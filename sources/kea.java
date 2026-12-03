// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kea implements View.OnClickListener {
    public final /* synthetic */ sea a;

    public kea(sea seaVar) {
        this.a = seaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o79 o79Var = this.a.j1;
        if (o79Var.b() || o79Var.getAnimatedDrawable() == null) {
            return;
        }
        o79Var.getAnimatedDrawable().H(40);
        o79Var.d();
    }
}
