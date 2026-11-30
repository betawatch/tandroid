// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bo4 extends lx2 {
    public co4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ co4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo4(co4 co4Var, kx2 kx2Var) {
        super(kx2Var);
        this.d = co4Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
