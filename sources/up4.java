// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class up4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ nm4 c;
    public nm4 d;
    public pp4 e;
    public xy9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up4(nm4 nm4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = nm4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
