// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tv4 extends y13 {
    public uv4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ uv4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv4(uv4 uv4Var, x13 x13Var) {
        super(x13Var);
        this.d = uv4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
