// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kx3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ px3 a;

    public kx3(px3 px3Var) {
        this.a = px3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        px3 px3Var = this.a;
        n7g n7gVar = px3Var.l1;
        if (px3Var.C0() && n7gVar.f()) {
            n7gVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
