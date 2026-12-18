// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cqa implements View.OnClickListener {
    public final /* synthetic */ kqa a;

    public cqa(kqa kqaVar) {
        this.a = kqaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ei9 ei9Var = this.a.m1;
        if (ei9Var.b() || ei9Var.getAnimatedDrawable() == null) {
            return;
        }
        ei9Var.getAnimatedDrawable().I(40);
        ei9Var.d();
    }
}
