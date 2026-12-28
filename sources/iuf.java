// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class iuf implements Runnable {
    public final /* synthetic */ gj7 a;
    public final /* synthetic */ qzc[] b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ConnectionsManager f;
    public final /* synthetic */ m62 h;
    public final /* synthetic */ String n;

    public /* synthetic */ iuf(gj7 gj7Var, qzc[] qzcVarArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, m62 m62Var, String str) {
        this.a = gj7Var;
        this.b = qzcVarArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = m62Var;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wyd wydVar = new wyd();
        wydVar.bot = this.a.u1(this.b[0]);
        wydVar.query = "";
        wydVar.offset = "";
        g4c g4cVar = new g4c((byte) 0);
        wydVar.geo_point = g4cVar;
        final double d = this.c;
        g4cVar.lat = d;
        final double d2 = this.d;
        g4cVar._long = d2;
        wydVar.peer = new x5c();
        final int[] iArr = this.e;
        final m62 m62Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(wydVar, new RequestDelegate() { // from class: huf
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final int[] iArr2 = iArr;
                final m62 m62Var2 = m62Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                nm.h3(new Runnable() { // from class: guf
                    @Override // java.lang.Runnable
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof kad;
                        m62 m62Var3 = m62Var2;
                        if (z) {
                            kad kadVar = (kad) tLObject2;
                            if (!kadVar.results.isEmpty()) {
                                frb frbVar = kadVar.results.get(0);
                                String str3 = frbVar.title;
                                try {
                                    float parseFloat = Float.parseFloat(frbVar.description);
                                    kuf kufVar = new kuf();
                                    kufVar.a = d3;
                                    kufVar.b = d4;
                                    kufVar.c = str3;
                                    kufVar.d = parseFloat;
                                    luf.a = str2;
                                    luf.b = kufVar;
                                    m62Var3.a(kufVar);
                                    return;
                                } catch (Exception unused) {
                                    m62Var3.a(null);
                                    return;
                                }
                            }
                        }
                        m62Var3.a(null);
                    }
                });
            }
        });
    }
}
