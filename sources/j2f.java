// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j2f implements Runnable {
    public final /* synthetic */ wp7 a;
    public final /* synthetic */ TLRPC.User[] b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ConnectionsManager f;
    public final /* synthetic */ l82 h;
    public final /* synthetic */ String n;

    public /* synthetic */ j2f(wp7 wp7Var, TLRPC.User[] userArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, l82 l82Var, String str) {
        this.a = wp7Var;
        this.b = userArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = l82Var;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n5d n5dVar = new n5d();
        n5dVar.bot = this.a.u1(this.b[0]);
        n5dVar.query = "";
        n5dVar.offset = "";
        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
        n5dVar.geo_point = tL_inputGeoPoint;
        final double d = this.c;
        tL_inputGeoPoint.lat = d;
        final double d2 = this.d;
        tL_inputGeoPoint._long = d2;
        n5dVar.peer = new TLRPC.TL_inputPeerEmpty();
        final int[] iArr = this.e;
        final l82 l82Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(n5dVar, new RequestDelegate() { // from class: i2f
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final int[] iArr2 = iArr;
                final l82 l82Var2 = l82Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                an.h3(new Runnable() { // from class: h2f
                    @Override // java.lang.Runnable
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.messages_BotResults;
                        l82 l82Var3 = l82Var2;
                        if (z) {
                            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                            if (!messages_botresults.results.isEmpty()) {
                                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(0);
                                String str3 = botInlineResult.title;
                                try {
                                    float parseFloat = Float.parseFloat(botInlineResult.description);
                                    l2f l2fVar = new l2f();
                                    l2fVar.a = d3;
                                    l2fVar.b = d4;
                                    l2fVar.c = str3;
                                    l2fVar.d = parseFloat;
                                    m2f.a = str2;
                                    m2f.b = l2fVar;
                                    l82Var3.a(l2fVar);
                                    return;
                                } catch (Exception unused) {
                                    l82Var3.a(null);
                                    return;
                                }
                            }
                        }
                        l82Var3.a(null);
                    }
                });
            }
        });
    }
}
