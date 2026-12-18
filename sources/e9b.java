// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e9b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e9b(pcb pcbVar, long j, long j2, yvc yvcVar, long j3) {
        this.b = pcbVar;
        this.c = j;
        this.d = j2;
        this.f = yvcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                pcb pcbVar = this.b;
                pcbVar.getClass();
                cm.f3(new t9b(pcbVar, (ee) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                cm.f3(new t9b(this.b, tLObject, this.c, this.d, (yvc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ e9b(pcb pcbVar, ee eeVar, long j, long j2, long j3) {
        this.b = pcbVar;
        this.f = eeVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
