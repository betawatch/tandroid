// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pu4 extends w03 {
    public qu4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ qu4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu4(qu4 qu4Var, v03 v03Var) {
        super(v03Var);
        this.d = qu4Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
