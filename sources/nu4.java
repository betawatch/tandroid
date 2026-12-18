// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nu4 extends w03 {
    public ou4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ou4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu4(ou4 ou4Var, v03 v03Var) {
        super(v03Var);
        this.c = ou4Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
