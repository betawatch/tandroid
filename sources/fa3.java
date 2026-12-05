// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fa3 extends xy2 {
    public na3 a;
    public o7b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ na3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa3(na3 na3Var, wy2 wy2Var) {
        super(wy2Var);
        this.e = na3Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
