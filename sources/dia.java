// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dia implements View.OnClickListener {
    public final /* synthetic */ lia a;

    public dia(lia liaVar) {
        this.a = liaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        hb9 hb9Var = this.a.j1;
        if (hb9Var.b() || hb9Var.getAnimatedDrawable() == null) {
            return;
        }
        hb9Var.getAnimatedDrawable().I(40);
        hb9Var.d();
    }
}
