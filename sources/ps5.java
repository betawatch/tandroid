// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ps5 extends lx2 {
    public Object a;
    public /* synthetic */ Object b;
    public final /* synthetic */ hof c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps5(hof hofVar, lx2 lx2Var) {
        super(lx2Var);
        this.c = hofVar;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.y(null, this);
    }
}
