// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d4b extends lx2 {
    public e4b a;
    public pn4 b;
    public f4b c;
    public ix5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ e4b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4b(e4b e4bVar, kx2 kx2Var) {
        super(kx2Var);
        this.h = e4bVar;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.j(null, this);
        return gy2.a;
    }
}
