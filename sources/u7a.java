// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u7a extends aab {
    public final /* synthetic */ x6a H3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7a(x6a x6aVar, Context context, int i, hvb hvbVar) {
        super(i, hvbVar, context);
        this.H3 = x6aVar;
    }

    @Override // aab
    public final boolean H1() {
        return rc6.e(16388) || this.H3.G.a0 == 4;
    }

    @Override // aab
    public final void N1(int i) {
        super.N1(i);
        this.H3.d(false);
    }
}
