// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tqa implements View.OnClickListener {
    public final /* synthetic */ bra a;

    public tqa(bra braVar) {
        this.a = braVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yi9 yi9Var = this.a.m1;
        if (yi9Var.b() || yi9Var.getAnimatedDrawable() == null) {
            return;
        }
        yi9Var.getAnimatedDrawable().I(40);
        yi9Var.d();
    }
}
