// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t0b extends w03 {
    public u0b a;
    public /* synthetic */ Object b;
    public final /* synthetic */ u0b c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0b(u0b u0bVar, w03 w03Var) {
        super(w03Var);
        this.c = u0bVar;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(null, this);
    }
}
