// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ge4 extends gy2 {
    public he4 a;
    public Object b;
    public Object c;
    public se4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ he4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge4(he4 he4Var, gy2 gy2Var) {
        super(gy2Var);
        this.f = he4Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
