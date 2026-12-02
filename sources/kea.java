// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
