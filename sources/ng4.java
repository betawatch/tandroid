// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ng4 extends hz2 {
    public pg4 a;
    public wf4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ pg4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng4(pg4 pg4Var, hz2 hz2Var) {
        super(hz2Var);
        this.e = pg4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
