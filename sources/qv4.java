// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class qv4 extends q13 {
    public mv4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ mv4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv4(mv4 mv4Var, p13 p13Var) {
        super(p13Var);
        this.d = mv4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
