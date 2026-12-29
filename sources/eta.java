// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class eta extends xy2 {
    public String a;
    public cta b;
    public /* synthetic */ Object c;
    public final /* synthetic */ fta d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eta(fta ftaVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = ftaVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
