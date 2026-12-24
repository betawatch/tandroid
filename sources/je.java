// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je implements mo0, we {
    public final /* synthetic */ ef a;

    public /* synthetic */ je(ef efVar) {
        this.a = efVar;
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        ef efVar = this.a;
        df dfVar = efVar.j1;
        return or2.l(l8c.q1(efVar.E0, efVar.V0), or2.p(-16777216, (int) ((dfVar != null ? dfVar.h() : efVar.R0) * 255.0f)));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ef efVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = efVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(efVar2);
        }
        efVar2.dismiss();
    }
}
