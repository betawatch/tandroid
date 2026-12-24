// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ucd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xcd b;
    public final /* synthetic */ wcd c;

    public /* synthetic */ ucd(xcd xcdVar, wcd wcdVar, byte b) {
        this.a = b;
        this.b = xcdVar;
        this.c = wcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wcd wcdVar = this.c;
        xcd xcdVar = this.b;
        switch (b) {
            case 0:
                if (((wcd) xcdVar.b) == wcdVar) {
                    xcdVar.c = null;
                    xcdVar.f(wcdVar);
                    break;
                }
                break;
            case 1:
                if (((wcd) xcdVar.b) == wcdVar) {
                    ucd ucdVar = (ucd) xcdVar.c;
                    if (ucdVar != null) {
                        bm.r(ucdVar);
                        xcdVar.c = null;
                    }
                    int i = wcdVar.d;
                    if (i != 0) {
                        ucd ucdVar2 = new ucd(xcdVar, wcdVar, (byte) 2);
                        xcdVar.d = ucdVar2;
                        bm.h3(ucdVar2, 20000L);
                        uv2 uv2Var = wcdVar.a;
                        ((ConnectionsManager) uv2Var.b).checkWebProxyInternal(wcdVar.b, i, new vcd(xcdVar, wcdVar));
                        break;
                    } else {
                        xcdVar.f(wcdVar);
                        break;
                    }
                }
                break;
            default:
                if (((wcd) xcdVar.b) == wcdVar) {
                    xcdVar.d = null;
                    xcdVar.f(wcdVar);
                    break;
                }
                break;
        }
    }
}
