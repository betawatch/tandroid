// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pv9 extends lx2 {
    public nca a;
    public jm7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ nca d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv9(nca ncaVar, lx2 lx2Var) {
        super(lx2Var);
        this.d = ncaVar;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.F(this);
    }
}
