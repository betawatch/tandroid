// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hia implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ iia b;

    public hia(iia iiaVar, Runnable runnable) {
        this.b = iiaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new za9(this, tLObject, this.a, (byte) 25));
    }
}
