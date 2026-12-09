// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qx3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ wx3 a;

    public qx3(wx3 wx3Var) {
        this.a = wx3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        wx3 wx3Var = this.a;
        p7d p7dVar = wx3Var.i1;
        if (wx3Var.C0() && p7dVar.f()) {
            p7dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
