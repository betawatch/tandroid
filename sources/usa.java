// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class usa extends xy2 {
    public vsa a;
    public /* synthetic */ Object b;
    public final /* synthetic */ vsa c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public usa(vsa vsaVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = vsaVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(null, this);
    }
}
