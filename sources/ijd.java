// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ijd implements Runnable {
    public final /* synthetic */ cq7 a;
    public final /* synthetic */ TLRPC.User[] b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ConnectionsManager f;
    public final /* synthetic */ r82 h;
    public final /* synthetic */ String n;

    public /* synthetic */ ijd(cq7 cq7Var, TLRPC.User[] userArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, r82 r82Var, String str) {
        this.a = cq7Var;
        this.b = userArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = r82Var;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.bot = this.a.u1(this.b[0]);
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
        final r82 r82Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(tLMethod_messages_getInlineBotResults, new RequestDelegate() { // from class: hjd
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final int[] iArr2 = iArr;
                final r82 r82Var2 = r82Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                cn.g3(new Runnable() { // from class: gjd
                    @Override // java.lang.Runnable
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.messages_BotResults;
                        r82 r82Var3 = r82Var2;
                        if (z) {
                            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                            if (!messages_botresults.results.isEmpty()) {
                                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(0);
                                String str3 = botInlineResult.title;
                                try {
                                    float parseFloat = Float.parseFloat(botInlineResult.description);
                                    kjd kjdVar = new kjd();
                                    kjdVar.a = d3;
                                    kjdVar.b = d4;
                                    kjdVar.c = str3;
                                    kjdVar.d = parseFloat;
                                    ljd.a = str2;
                                    ljd.b = kjdVar;
                                    r82Var3.a(kjdVar);
                                    return;
                                } catch (Exception unused) {
                                    r82Var3.a(null);
                                    return;
                                }
                            }
                        }
                        r82Var3.a(null);
                    }
                });
            }
        });
    }
}
