// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nfb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ cgb c;

    public nfb(cgb cgbVar, long j, zmc zmcVar) {
        this.c = cgbVar;
        this.a = j;
        this.b = zmcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ca9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
