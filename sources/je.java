// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je implements io0, ve {
    public final /* synthetic */ df a;

    public /* synthetic */ je(df dfVar) {
        this.a = dfVar;
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        df dfVar = this.a;
        cf cfVar = dfVar.j1;
        return gr2.l(ord.q1(dfVar.E0, dfVar.V0), gr2.p(-16777216, (int) ((cfVar != null ? cfVar.h() : dfVar.R0) * 255.0f)));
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
