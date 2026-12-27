// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class pv4 extends p13 {
    public lv4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ lv4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv4(lv4 lv4Var, o13 o13Var) {
        super(o13Var);
        this.d = lv4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
