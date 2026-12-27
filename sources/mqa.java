// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mqa implements View.OnClickListener {
    public final /* synthetic */ uqa a;

    public mqa(uqa uqaVar) {
        this.a = uqaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ti9 ti9Var = this.a.m1;
        if (ti9Var.b() || ti9Var.getAnimatedDrawable() == null) {
            return;
        }
        ti9Var.getAnimatedDrawable().I(40);
        ti9Var.d();
    }
}
