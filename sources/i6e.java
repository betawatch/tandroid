// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i6e extends b43 {
    public final al7 b;

    public i6e(al7 al7Var) {
        super((byte) 4);
        this.b = al7Var;
    }

    @Override // b43
    public final Object a(Object obj) {
        nq5 nq5Var = (nq5) obj;
        Context b = this.b.b();
        c45.b.getClass();
        return new gpe(nq5Var, v45.a(b) >= 204700000 ? new jwc(b, nq5Var) : new p41(b, nq5Var), iif.c());
    }
}
