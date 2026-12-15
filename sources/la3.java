// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class la3 extends rz2 {
    public Object a;
    public Object b;
    public Object c;
    public lh9 d;
    public jb3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ ma3 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la3(ma3 ma3Var, rz2 rz2Var) {
        super(rz2Var);
        this.h = ma3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
