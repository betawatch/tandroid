// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd implements wm0, vd {
    public final /* synthetic */ de a;

    public /* synthetic */ hd(de deVar) {
        this.a = deVar;
    }

    @Override // wm0
    public final int m(cyb cybVar, boolean z) {
        de deVar = this.a;
        ce ceVar = deVar.g1;
        return hp2.k(gyb.p1(deVar.B0, deVar.S0), hp2.o(-16777216, (int) ((ceVar != null ? ceVar.h() : deVar.O0) * 255.0f)));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        de deVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = deVar2.K;
        if (onCancelListener != null) {
            onCancelListener.onCancel(deVar2);
        }
        deVar2.dismiss();
    }
}
