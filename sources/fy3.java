// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fy3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ ky3 a;

    public fy3(ky3 ky3Var) {
        this.a = ky3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ky3 ky3Var = this.a;
        o9d o9dVar = ky3Var.i1;
        if (ky3Var.C0() && o9dVar.f()) {
            o9dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
