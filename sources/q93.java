// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class q93 extends xy2 {
    public zzf a;
    public /* synthetic */ Object b;
    public final /* synthetic */ zzf c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(zzf zzfVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = zzfVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.f(this);
    }
}
