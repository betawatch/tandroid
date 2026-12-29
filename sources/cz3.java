// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cz3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ hz3 a;

    public cz3(hz3 hz3Var) {
        this.a = hz3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        hz3 hz3Var = this.a;
        vzf vzfVar = hz3Var.l1;
        if (hz3Var.D0() && vzfVar.f()) {
            vzfVar.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 2));
        }
    }
}
