// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ee4 extends lx2 {
    public ge4 a;
    public nd4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ ge4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee4(ge4 ge4Var, lx2 lx2Var) {
        super(lx2Var);
        this.e = ge4Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
