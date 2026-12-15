// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cy3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ hy3 a;

    public cy3(hy3 hy3Var) {
        this.a = hy3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        hy3 hy3Var = this.a;
        b9d b9dVar = hy3Var.i1;
        if (hy3Var.C0() && b9dVar.f()) {
            b9dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
