// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b24 implements DialogInterface.OnShowListener {
    public final /* synthetic */ h24 a;

    public b24(h24 h24Var) {
        this.a = h24Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        h24 h24Var = this.a;
        a4f a4fVar = h24Var.l1;
        if (h24Var.D0() && a4fVar.f()) {
            a4fVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
