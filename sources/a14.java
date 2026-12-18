// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a14 implements DialogInterface.OnShowListener {
    public final /* synthetic */ f14 a;

    public a14(f14 f14Var) {
        this.a = f14Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        f14 f14Var = this.a;
        vjd vjdVar = f14Var.l1;
        if (f14Var.C0() && vjdVar.f()) {
            vjdVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
