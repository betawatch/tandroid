// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p7b extends xy2 {
    public q7b a;
    public pp4 b;
    public r7b c;
    public mz5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ q7b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7b(q7b q7bVar, wy2 wy2Var) {
        super(wy2Var);
        this.h = q7bVar;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.k(null, this);
        return sz2.a;
    }
}
