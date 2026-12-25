// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g24 implements DialogInterface.OnShowListener {
    public final /* synthetic */ l24 a;

    public g24(l24 l24Var) {
        this.a = l24Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        l24 l24Var = this.a;
        bld bldVar = l24Var.l1;
        if (l24Var.D0() && bldVar.f()) {
            bldVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
