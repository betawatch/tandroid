// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mw3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ rw3 a;

    public mw3(rw3 rw3Var) {
        this.a = rw3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        rw3 rw3Var = this.a;
        a4d a4dVar = rw3Var.i1;
        if (rw3Var.C0() && a4dVar.f()) {
            a4dVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 2));
        }
    }
}
