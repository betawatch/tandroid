// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je implements io0, ve {
    public final /* synthetic */ df a;

    public /* synthetic */ je(df dfVar) {
        this.a = dfVar;
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        df dfVar = this.a;
        cf cfVar = dfVar.j1;
        return fr2.l(fqd.q1(dfVar.E0, dfVar.V0), fr2.p(-16777216, (int) ((cfVar != null ? cfVar.h() : dfVar.R0) * 255.0f)));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        df dfVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = dfVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dfVar2);
        }
        dfVar2.dismiss();
    }
}
