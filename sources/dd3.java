// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dd3 extends y13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ ed3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd3(ed3 ed3Var, x13 x13Var) {
        super(x13Var);
        this.c = ed3Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
