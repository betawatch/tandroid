// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class ov4 extends p13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ ts4 c;
    public lv4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(ts4 ts4Var, o13 o13Var) {
        super(o13Var);
        this.c = ts4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
