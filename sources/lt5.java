// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class lt5 extends ey2 {
    public Object a;
    public /* synthetic */ Object b;
    public final /* synthetic */ kpf c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt5(kpf kpfVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = kpfVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.C(null, this);
    }
}
