// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class fyf implements Runnable {
    public final /* synthetic */ mk7 a;
    public final /* synthetic */ k2d[] b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ConnectionsManager f;
    public final /* synthetic */ n62 h;
    public final /* synthetic */ String n;

    public /* synthetic */ fyf(mk7 mk7Var, k2d[] k2dVarArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, n62 n62Var, String str) {
        this.a = mk7Var;
        this.b = k2dVarArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = n62Var;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1e r1eVar = new r1e();
        r1eVar.bot = this.a.u1(this.b[0]);
        r1eVar.query = "";
        r1eVar.offset = "";
        x6c x6cVar = new x6c((byte) 0);
        r1eVar.geo_point = x6cVar;
        final double d = this.c;
        x6cVar.lat = d;
        final double d2 = this.d;
        x6cVar._long = d2;
        r1eVar.peer = new o8c();
        final int[] iArr = this.e;
        final n62 n62Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(r1eVar, new RequestDelegate() { // from class: eyf
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final int[] iArr2 = iArr;
                final n62 n62Var2 = n62Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                nm.h3(new Runnable() { // from class: dyf
                    @Override // java.lang.Runnable
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof edd;
                        n62 n62Var3 = n62Var2;
                        if (z) {
                            edd eddVar = (edd) tLObject2;
                            if (!eddVar.results.isEmpty()) {
                                ntb ntbVar = eddVar.results.get(0);
                                String str3 = ntbVar.title;
                                try {
                                    float parseFloat = Float.parseFloat(ntbVar.description);
                                    hyf hyfVar = new hyf();
                                    hyfVar.a = d3;
                                    hyfVar.b = d4;
                                    hyfVar.c = str3;
                                    hyfVar.d = parseFloat;
                                    iyf.a = str2;
                                    iyf.b = hyfVar;
                                    n62Var3.a(hyfVar);
                                    return;
                                } catch (Exception unused) {
                                    n62Var3.a(null);
                                    return;
                                }
                            }
                        }
                        n62Var3.a(null);
                    }
                });
            }
        });
    }
}
