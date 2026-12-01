// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class m93 extends ey2 {
    public u93 a;
    public h5b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ u93 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m93(u93 u93Var, dy2 dy2Var) {
        super(dy2Var);
        this.e = u93Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
