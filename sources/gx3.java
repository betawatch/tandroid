// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
