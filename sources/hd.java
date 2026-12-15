// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd implements wm0, vd {
    public final /* synthetic */ de a;

    public /* synthetic */ hd(de deVar) {
        this.a = deVar;
    }

    @Override // wm0
    public final int m(rxb rxbVar, boolean z) {
        de deVar = this.a;
        ce ceVar = deVar.g1;
        return hp2.k(vxb.p1(deVar.B0, deVar.S0), hp2.o(-16777216, (int) ((ceVar != null ? ceVar.h() : deVar.O0) * 255.0f)));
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
