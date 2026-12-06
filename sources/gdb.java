// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class gdb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ vdb c;

    public gdb(vdb vdbVar, long j, mkc mkcVar) {
        this.c = vdbVar;
        this.a = j;
        this.b = mkcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new b89((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
