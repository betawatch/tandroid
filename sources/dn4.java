// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class dn4 extends jw2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ en4 c;
    public Object d;
    public an4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn4(en4 en4Var, iw2 iw2Var) {
        super(iw2Var);
        this.c = en4Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.q(null, this);
    }
}
