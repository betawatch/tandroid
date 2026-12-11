// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ox3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ tx3 a;

    public ox3(tx3 tx3Var) {
        this.a = tx3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        tx3 tx3Var = this.a;
        g7d g7dVar = tx3Var.i1;
        if (tx3Var.C0() && g7dVar.f()) {
            g7dVar.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 2));
        }
    }
}
