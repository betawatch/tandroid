// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class v1a extends xy2 {
    public zzf a;
    public tr7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ zzf d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1a(zzf zzfVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = zzfVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.C(this);
    }
}
