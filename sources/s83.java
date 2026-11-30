// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s83 extends lx2 {
    public a93 a;
    public c4b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ a93 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s83(a93 a93Var, kx2 kx2Var) {
        super(kx2Var);
        this.e = a93Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
