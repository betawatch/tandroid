// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gg4 extends xy2 {
    public hg4 a;
    public Object b;
    public Object c;
    public sg4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ hg4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg4(hg4 hg4Var, xy2 xy2Var) {
        super(xy2Var);
        this.f = hg4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
