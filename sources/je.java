// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class je implements lo0, we {
    public final /* synthetic */ ef a;

    public /* synthetic */ je(ef efVar) {
        this.a = efVar;
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        ef efVar = this.a;
        df dfVar = efVar.j1;
        return mr2.l(d7c.q1(efVar.E0, efVar.V0), mr2.p(-16777216, (int) ((dfVar != null ? dfVar.h() : efVar.R0) * 255.0f)));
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
