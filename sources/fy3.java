// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fy3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ ky3 a;

    public fy3(ky3 ky3Var) {
        this.a = ky3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ky3 ky3Var = this.a;
        m9d m9dVar = ky3Var.i1;
        if (ky3Var.C0() && m9dVar.f()) {
            m9dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
