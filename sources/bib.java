// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bib extends w03 {
    public cib a;
    public eu4 b;
    public dib c;
    public z66 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ cib h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bib(cib cibVar, v03 v03Var) {
        super(v03Var);
        this.h = cibVar;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.d(null, this);
        return r13.a;
    }
}
