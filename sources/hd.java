// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd implements um0, vd {
    public final /* synthetic */ de a;

    public /* synthetic */ hd(de deVar) {
        this.a = deVar;
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        de deVar = this.a;
        ce ceVar = deVar.g1;
        return fp2.l(p0c.p1(deVar.B0, deVar.S0), fp2.p(-16777216, (int) ((ceVar != null ? ceVar.h() : deVar.O0) * 255.0f)));
    }

    @Override // vd
    public final void u(de deVar, int i) {
        de deVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = deVar2.K;
        if (onCancelListener != null) {
            onCancelListener.onCancel(deVar2);
        }
        deVar2.dismiss();
    }
}
