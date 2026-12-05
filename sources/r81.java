// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r81 extends qla {
    public final /* synthetic */ m81 m0;
    public final /* synthetic */ s81 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r81(s81 s81Var, Context context, m81 m81Var) {
        super(0, null, context);
        this.n0 = s81Var;
        this.m0 = m81Var;
    }

    @Override // qla
    public final void a() {
        v81 v81Var = this.n0.n;
        m81 m81Var = this.m0;
        v81Var.b((b81) m81Var.getTag(), m81Var);
    }
}
