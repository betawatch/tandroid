// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nw3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ sw3 a;

    public nw3(sw3 sw3Var) {
        this.a = sw3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        sw3 sw3Var = this.a;
        z3d z3dVar = sw3Var.i1;
        if (sw3Var.C0() && z3dVar.f()) {
            z3dVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 2));
        }
    }
}
