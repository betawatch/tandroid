// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lza extends bic {
    public final /* synthetic */ qza Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lza(qza qzaVar, hf9 hf9Var, Context context, int i, mq8 mq8Var, iwb iwbVar) {
        super(hf9Var, context, i, 0, true, mq8Var, iwbVar);
        this.Q = qzaVar;
    }

    @Override // bic, mf9
    public final void t(ig9 ig9Var, int i) {
        super.t(ig9Var, i);
        View view = ig9Var.a;
        if (view instanceof oza) {
            oza ozaVar = (oza) view;
            mza mzaVar = ozaVar.w;
            boolean V0 = this.Q.V0(mzaVar);
            ozaVar.c.g(V0, false);
            ozaVar.r.a(V0, false);
            ozaVar.setOnClickListener(new px8(this, mzaVar, (byte) 20));
        }
    }
}
