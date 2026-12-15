// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class u0a extends rz2 {
    public zha a;
    public jq7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ zha d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0a(zha zhaVar, rz2 rz2Var) {
        super(rz2Var);
        this.d = zhaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.a0(this);
    }
}
