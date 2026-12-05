// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class o93 extends xy2 {
    public ofa a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ofa c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o93(ofa ofaVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = ofaVar;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.i(this);
    }
}
