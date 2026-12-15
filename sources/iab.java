// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class iab extends rz2 {
    public jab a;
    public lq4 b;
    public kab c;
    public u16 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ jab h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iab(jab jabVar, qz2 qz2Var) {
        super(qz2Var);
        this.h = jabVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.g(null, this);
        return m03.a;
    }
}
