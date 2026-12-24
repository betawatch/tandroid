// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h2b extends y13 {
    public i2b a;
    public /* synthetic */ Object b;
    public final /* synthetic */ i2b c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2b(i2b i2bVar, y13 y13Var) {
        super(y13Var);
        this.c = i2bVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(null, this);
    }
}
