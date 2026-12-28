// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class sr4 extends vy2 {
    public or4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ or4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr4(or4 or4Var, uy2 uy2Var) {
        super(uy2Var);
        this.d = or4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
