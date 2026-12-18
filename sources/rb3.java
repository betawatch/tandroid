// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rb3 extends w03 {
    public Object a;
    public Object b;
    public Object c;
    public mo9 d;
    public pc3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ sb3 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb3(sb3 sb3Var, w03 w03Var) {
        super(w03Var);
        this.h = sb3Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
