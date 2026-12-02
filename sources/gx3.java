// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gx3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ lx3 a;

    public gx3(lx3 lx3Var) {
        this.a = lx3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        lx3 lx3Var = this.a;
        z4d z4dVar = lx3Var.i1;
        if (lx3Var.C0() && z4dVar.f()) {
            z4dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
