// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class k83 extends lx2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ l83 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k83(l83 l83Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = l83Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
