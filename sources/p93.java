// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class p93 extends xy2 {
    public Object a;
    public Object b;
    public Object c;
    public zd9 d;
    public na3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ q93 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p93(q93 q93Var, xy2 xy2Var) {
        super(xy2Var);
        this.h = q93Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
