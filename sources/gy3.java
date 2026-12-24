// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gy3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ ly3 a;

    public gy3(ly3 ly3Var) {
        this.a = ly3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ly3 ly3Var = this.a;
        tcd tcdVar = ly3Var.i1;
        if (ly3Var.D0() && tcdVar.f()) {
            tcdVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
