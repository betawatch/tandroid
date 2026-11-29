// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class iw3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ nw3 a;

    public iw3(nw3 nw3Var) {
        this.a = nw3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        nw3 nw3Var = this.a;
        p1d p1dVar = nw3Var.m1;
        if (nw3Var.I0() && p1dVar.f()) {
            p1dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
