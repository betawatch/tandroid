// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd implements wm0, vd {
    public final /* synthetic */ de a;

    public /* synthetic */ hd(de deVar) {
        this.a = deVar;
    }

    @Override // wm0
    public final int m(yxb yxbVar, boolean z) {
        de deVar = this.a;
        ce ceVar = deVar.g1;
        return hp2.k(cyb.p1(deVar.B0, deVar.S0), hp2.o(-16777216, (int) ((ceVar != null ? ceVar.h() : deVar.O0) * 255.0f)));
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
