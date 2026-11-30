// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pv3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ uv3 a;

    public pv3(uv3 uv3Var) {
        this.a = uv3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        uv3 uv3Var = this.a;
        w2d w2dVar = uv3Var.m1;
        if (uv3Var.I0() && w2dVar.f()) {
            w2dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
