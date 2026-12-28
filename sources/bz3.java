// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bz3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ gz3 a;

    public bz3(gz3 gz3Var) {
        this.a = gz3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        gz3 gz3Var = this.a;
        awf awfVar = gz3Var.l1;
        if (gz3Var.D0() && awfVar.f()) {
            awfVar.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 2));
        }
    }
}
