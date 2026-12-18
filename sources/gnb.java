// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gnb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ vnb c;

    public gnb(vnb vnbVar, long j, yvc yvcVar) {
        this.c = vnbVar;
        this.a = j;
        this.b = yvcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new zg9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
