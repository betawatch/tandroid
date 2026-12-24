// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class rkd implements Runnable {
    public final /* synthetic */ pq7 a;
    public final /* synthetic */ TLRPC.User[] b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ConnectionsManager f;
    public final /* synthetic */ t82 h;
    public final /* synthetic */ String n;

    public /* synthetic */ rkd(pq7 pq7Var, TLRPC.User[] userArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, t82 t82Var, String str) {
        this.a = pq7Var;
        this.b = userArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = t82Var;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.bot = this.a.t1(this.b[0]);
        tLMethod_messages_getInlineBotResults.query = "";
        tLMethod_messages_getInlineBotResults.offset = "";
        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
        tLMethod_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
        final double d = this.c;
        tL_inputGeoPoint.lat = d;
        final double d2 = this.d;
        tL_inputGeoPoint._long = d2;
        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        final int[] iArr = this.e;
        final t82 t82Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(tLMethod_messages_getInlineBotResults, new RequestDelegate() { // from class: qkd
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final int[] iArr2 = iArr;
                final t82 t82Var2 = t82Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                cn.g3(new Runnable() { // from class: pkd
                    @Override // java.lang.Runnable
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.messages_BotResults;
                        t82 t82Var3 = t82Var2;
                        if (z) {
                            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                            if (!messages_botresults.results.isEmpty()) {
                                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(0);
                                String str3 = botInlineResult.title;
                                try {
                                    float parseFloat = Float.parseFloat(botInlineResult.description);
                                    tkd tkdVar = new tkd();
                                    tkdVar.a = d3;
                                    tkdVar.b = d4;
                                    tkdVar.c = str3;
                                    tkdVar.d = parseFloat;
                                    ukd.a = str2;
                                    ukd.b = tkdVar;
                                    t82Var3.a(tkdVar);
                                    return;
                                } catch (Exception unused) {
                                    t82Var3.a(null);
                                    return;
                                }
                            }
                        }
                        t82Var3.a(null);
                    }
                });
            }
        });
    }
}
