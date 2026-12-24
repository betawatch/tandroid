// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class jhb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ yhb c;

    public jhb(yhb yhbVar, long j, cqc cqcVar) {
        this.c = yhbVar;
        this.a = j;
        this.b = cqcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new zb9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
