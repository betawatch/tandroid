// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rv4 extends y13 {
    public sv4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ sv4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv4(sv4 sv4Var, x13 x13Var) {
        super(x13Var);
        this.c = sv4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
