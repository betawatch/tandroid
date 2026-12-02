// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class mw3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ rw3 a;

    public mw3(rw3 rw3Var) {
        this.a = rw3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        rw3 rw3Var = this.a;
        a4d a4dVar = rw3Var.i1;
        if (rw3Var.C0() && a4dVar.f()) {
            a4dVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 2));
        }
    }
}
