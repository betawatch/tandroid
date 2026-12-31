// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class he implements gn0, te {
    public final /* synthetic */ bf a;

    public /* synthetic */ he(bf bfVar) {
        this.a = bfVar;
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        bf bfVar = this.a;
        af afVar = bfVar.j1;
        return en2.l(ave.q1(bfVar.E0, bfVar.V0), en2.p(-16777216, (int) ((afVar != null ? afVar.h() : bfVar.R0) * 255.0f)));
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        bf bfVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = bfVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(bfVar2);
        }
        bfVar2.dismiss();
    }
}
