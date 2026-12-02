// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class b6b extends xy2 {
    public c6b a;
    public gp4 b;
    public d6b c;
    public bz5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ c6b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6b(c6b c6bVar, wy2 wy2Var) {
        super(wy2Var);
        this.h = c6bVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.k(null, this);
        return sz2.a;
    }
}
