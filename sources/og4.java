// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class og4 extends hz2 {
    public pg4 a;
    public Object b;
    public Object c;
    public ah4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ pg4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og4(pg4 pg4Var, hz2 hz2Var) {
        super(hz2Var);
        this.f = pg4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
