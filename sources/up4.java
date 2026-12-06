// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class up4 extends cz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ vp4 c;
    public Object d;
    public rp4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up4(vp4 vp4Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = vp4Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
