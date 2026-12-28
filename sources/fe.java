// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements mn0, re {
    public final /* synthetic */ ze a;

    public /* synthetic */ fe(ze zeVar) {
        this.a = zeVar;
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        ze zeVar = this.a;
        ye yeVar = zeVar.j1;
        return ro2.l(aje.q1(zeVar.E0, zeVar.V0), ro2.p(-16777216, (int) ((yeVar != null ? yeVar.h() : zeVar.R0) * 255.0f)));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ze zeVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = zeVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(zeVar2);
        }
        zeVar2.dismiss();
    }
}
