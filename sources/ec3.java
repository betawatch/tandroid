// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ec3 extends w03 {
    public pc3 a;
    public lw7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ pc3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec3(pc3 pc3Var, w03 w03Var) {
        super(w03Var);
        this.d = pc3Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(this);
    }
}
