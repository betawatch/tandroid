// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o93 extends gy2 {
    public w93 a;
    public c3b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ w93 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o93(w93 w93Var, fy2 fy2Var) {
        super(fy2Var);
        this.e = w93Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
