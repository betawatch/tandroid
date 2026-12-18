// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qb3 extends w03 {
    public zpa a;
    public /* synthetic */ Object b;
    public final /* synthetic */ zpa c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb3(zpa zpaVar, w03 w03Var) {
        super(w03Var);
        this.c = zpaVar;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.n(this);
    }
}
