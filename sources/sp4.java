// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class sp4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ tp4 c;
    public Object d;
    public pp4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp4(tp4 tp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = tp4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
