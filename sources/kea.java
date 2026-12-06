// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kea implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ mea b;

    public kea(mea meaVar, String str) {
        this.b = meaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new b4a((Object) this, (Object) this.a, (byte) 11));
    }
}
