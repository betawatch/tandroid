// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ey3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ jy3 a;

    public ey3(jy3 jy3Var) {
        this.a = jy3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        jy3 jy3Var = this.a;
        k9d k9dVar = jy3Var.i1;
        if (jy3Var.C0() && k9dVar.f()) {
            k9dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
