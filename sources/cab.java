// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cab extends rz2 {
    public dab a;
    public iq4 b;
    public eab c;
    public p16 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ dab h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cab(dab dabVar, qz2 qz2Var) {
        super(qz2Var);
        this.h = dabVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.g(null, this);
        return m03.a;
    }
}
