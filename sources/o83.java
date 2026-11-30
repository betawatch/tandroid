// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class o83 extends lx2 {
    public Object a;
    public a93 b;
    public fq2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ a93 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o83(a93 a93Var, lx2 lx2Var) {
        super(lx2Var);
        this.e = a93Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
