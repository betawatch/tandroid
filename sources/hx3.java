// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hx3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ mx3 a;

    public hx3(mx3 mx3Var) {
        this.a = mx3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        mx3 mx3Var = this.a;
        z4d z4dVar = mx3Var.i1;
        if (mx3Var.C0() && z4dVar.f()) {
            z4dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
