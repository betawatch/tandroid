// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class g2 extends ey2 {
    public ax9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ru8 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(ru8 ru8Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = ru8Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
