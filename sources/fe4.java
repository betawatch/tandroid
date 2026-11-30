// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fe4 extends lx2 {
    public ge4 a;
    public Object b;
    public Object c;
    public re4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ge4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe4(ge4 ge4Var, lx2 lx2Var) {
        super(lx2Var);
        this.f = ge4Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
