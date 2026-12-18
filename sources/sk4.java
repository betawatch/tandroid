// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sk4 extends w03 {
    public uk4 a;
    public ak4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ uk4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk4(uk4 uk4Var, w03 w03Var) {
        super(w03Var);
        this.e = uk4Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
