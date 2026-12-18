// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d1b extends w03 {
    public String a;
    public b1b b;
    public /* synthetic */ Object c;
    public final /* synthetic */ e1b d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1b(e1b e1bVar, v03 v03Var) {
        super(v03Var);
        this.d = e1bVar;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
