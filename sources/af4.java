// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class af4 extends ey2 {
    public bf4 a;
    public Object b;
    public Object c;
    public mf4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ bf4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af4(bf4 bf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.f = bf4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
