// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fnb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ md6 b;
    public final /* synthetic */ vnb c;

    public fnb(vnb vnbVar, long j, md6 md6Var) {
        this.c = vnbVar;
        this.a = j;
        this.b = md6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new zg9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
