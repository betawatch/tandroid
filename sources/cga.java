// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cga implements View.OnClickListener {
    public final /* synthetic */ kga a;

    public cga(kga kgaVar) {
        this.a = kgaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g99 g99Var = this.a.j1;
        if (g99Var.b() || g99Var.getAnimatedDrawable() == null) {
            return;
        }
        g99Var.getAnimatedDrawable().I(40);
        g99Var.d();
    }
}
