// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class fdb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ i46 b;
    public final /* synthetic */ vdb c;

    public fdb(vdb vdbVar, long j, i46 i46Var) {
        this.c = vdbVar;
        this.a = j;
        this.b = i46Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new b89(this, tLObject, this.a, this.b, (byte) 11));
    }
}
