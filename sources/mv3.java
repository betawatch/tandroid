// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mv3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ rv3 a;

    public mv3(rv3 rv3Var) {
        this.a = rv3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        rv3 rv3Var = this.a;
        e1d e1dVar = rv3Var.m1;
        if (rv3Var.I0() && e1dVar.f()) {
            e1dVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 2));
        }
    }
}
