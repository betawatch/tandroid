// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd implements wm0, ud {
    public final /* synthetic */ ce a;

    public /* synthetic */ gd(ce ceVar) {
        this.a = ceVar;
    }

    @Override // wm0
    public final int m(ewb ewbVar, boolean z) {
        ce ceVar = this.a;
        be beVar = ceVar.g1;
        return vo2.k(jwb.r1(ceVar.B0, ceVar.S0), vo2.o(-16777216, (int) ((beVar != null ? beVar.h() : ceVar.O0) * 255.0f)));
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ce ceVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = ceVar2.K;
        if (onCancelListener != null) {
            onCancelListener.onCancel(ceVar2);
        }
        ceVar2.dismiss();
    }
}
