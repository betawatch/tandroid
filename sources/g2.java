// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class g2 extends xy2 {
    public xy9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ct8 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(ct8 ct8Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = ct8Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
