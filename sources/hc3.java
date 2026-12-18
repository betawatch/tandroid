// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hc3 extends w03 {
    public pc3 a;
    public aib b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ pc3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc3(pc3 pc3Var, v03 v03Var) {
        super(v03Var);
        this.e = pc3Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
