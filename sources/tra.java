// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tra implements View.OnClickListener {
    public final /* synthetic */ bsa a;

    public tra(bsa bsaVar) {
        this.a = bsaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yj9 yj9Var = this.a.m1;
        if (yj9Var.b() || yj9Var.getAnimatedDrawable() == null) {
            return;
        }
        yj9Var.getAnimatedDrawable().I(40);
        yj9Var.d();
    }
}
