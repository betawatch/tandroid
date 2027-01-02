// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class he implements dn0, te {
    public final /* synthetic */ bf a;

    public /* synthetic */ he(bf bfVar) {
        this.a = bfVar;
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        bf bfVar = this.a;
        af afVar = bfVar.j1;
        return im2.l(eve.q1(bfVar.E0, bfVar.V0), im2.p(-16777216, (int) ((afVar != null ? afVar.h() : bfVar.R0) * 255.0f)));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        bf bfVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = bfVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(bfVar2);
        }
        bfVar2.dismiss();
    }
}
