// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class qq4 extends oz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ a57 c;
    public a57 d;
    public kq4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq4(a57 a57Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = a57Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.e(null, this);
    }
}
