// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fe4 extends gy2 {
    public he4 a;
    public od4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ he4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe4(he4 he4Var, gy2 gy2Var) {
        super(gy2Var);
        this.e = he4Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
