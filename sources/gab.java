// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gab extends rz2 {
    public hab a;
    public lq4 b;
    public iab c;
    public s16 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ hab h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gab(hab habVar, qz2 qz2Var) {
        super(qz2Var);
        this.h = habVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.g(null, this);
        return m03.a;
    }
}
