// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hab extends xy2 {
    public iab a;
    public gr4 b;
    public jab c;
    public i26 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ iab h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hab(iab iabVar, wy2 wy2Var) {
        super(wy2Var);
        this.h = iabVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.f(null, this);
        return sz2.a;
    }
}
