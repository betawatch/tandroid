// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c24 implements DialogInterface.OnShowListener {
    public final /* synthetic */ i24 a;

    public c24(i24 i24Var) {
        this.a = i24Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        i24 i24Var = this.a;
        p5f p5fVar = i24Var.l1;
        if (i24Var.D0() && p5fVar.f()) {
            p5fVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
