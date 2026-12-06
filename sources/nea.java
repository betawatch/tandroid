// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nea implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ oea b;

    public nea(oea oeaVar, Runnable runnable) {
        this.b = oeaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new et9(this, tLObject, this.a, (byte) 16));
    }
}
