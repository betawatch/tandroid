// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k8a extends w03 {
    public zpa a;
    public lw7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ zpa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8a(zpa zpaVar, w03 w03Var) {
        super(w03Var);
        this.d = zpaVar;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.a0(this);
    }
}
