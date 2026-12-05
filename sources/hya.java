// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hya extends ahc {
    public final /* synthetic */ mya Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hya(mya myaVar, td9 td9Var, Context context, int i, zo8 zo8Var, hvb hvbVar) {
        super(td9Var, context, i, 0, true, zo8Var, hvbVar);
        this.Q = myaVar;
    }

    @Override // ahc, yd9
    public final void t(ue9 ue9Var, int i) {
        super.t(ue9Var, i);
        View view = ue9Var.a;
        if (view instanceof kya) {
            kya kyaVar = (kya) view;
            iya iyaVar = kyaVar.w;
            boolean V0 = this.Q.V0(iyaVar);
            kyaVar.c.f(V0, false);
            kyaVar.r.a(V0, false);
            kyaVar.setOnClickListener(new o39(this, iyaVar, (byte) 18));
        }
    }
}
