// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h24 implements DialogInterface.OnShowListener {
    public final /* synthetic */ n24 a;

    public h24(n24 n24Var) {
        this.a = n24Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        n24 n24Var = this.a;
        kmd kmdVar = n24Var.l1;
        if (n24Var.D0() && kmdVar.f()) {
            kmdVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
