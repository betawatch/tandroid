// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gx3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ lx3 a;

    public gx3(lx3 lx3Var) {
        this.a = lx3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        lx3 lx3Var = this.a;
        y4d y4dVar = lx3Var.i1;
        if (lx3Var.C0() && y4dVar.f()) {
            y4dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
