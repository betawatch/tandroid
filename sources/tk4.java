// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tk4 extends w03 {
    public uk4 a;
    public Object b;
    public Object c;
    public fl4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ uk4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk4(uk4 uk4Var, w03 w03Var) {
        super(w03Var);
        this.f = uk4Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
