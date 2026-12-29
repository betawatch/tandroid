// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements mn0, re {
    public final /* synthetic */ ze a;

    public /* synthetic */ fe(ze zeVar) {
        this.a = zeVar;
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        ze zeVar = this.a;
        ye yeVar = zeVar.j1;
        return so2.l(yle.q1(zeVar.E0, zeVar.V0), so2.p(-16777216, (int) ((yeVar != null ? yeVar.h() : zeVar.R0) * 255.0f)));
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
