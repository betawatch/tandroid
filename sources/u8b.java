// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class u8b extends hz2 {
    public v8b a;
    public xp4 b;
    public w8b c;
    public v06 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ v8b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8b(v8b v8bVar, gz2 gz2Var) {
        super(gz2Var);
        this.h = v8bVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.i(null, this);
        return c03.a;
    }
}
