// default package

import android.content.Context;
import android.content.Intent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tvc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ tvc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xbd xbdVar;
        TLRPC.User user;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (TL_phone.PhoneCall) this.f, (Context) this.h, this.b, this.c, this.d);
                break;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (xbdVar = zVar.R) != null) {
                    if (i != 19) {
                        cff cffVar = xbdVar.d;
                        if (cffVar == null) {
                            xbdVar.b(3, null, j);
                            break;
                        } else {
                            cffVar.getClass();
                            obd g = rbd.g(xbdVar);
                            if (g != null && g.i && (!z || rbd.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                rbd.x(g, xbdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                xbdVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (xbdVar.d == null) {
                        xbdVar.b(3, null, j);
                        break;
                    } else {
                        obd g2 = rbd.g(xbdVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = oj7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !rbd.G(g2) || user == null || !user.bot) {
                                    xbdVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    cyb resourceProvider = S.getResourceProvider();
                                    nbd nbdVar = new nbd(g2, xbdVar, j, bytes);
                                    ArrayList arrayList = xb5.a;
                                    ub5 ub5Var = new ub5(new boolean[]{false}, nbdVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    pu puVar = new pu((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) ub5Var, (byte) 7);
                                    if (!D.P()) {
                                        xb5.a.add(puVar);
                                        D.E0(puVar);
                                        bm.g3(new pj4((Object) puVar, (Object) zArr, (Object) ub5Var, (byte) 17), 10000L);
                                        break;
                                    } else {
                                        puVar.run();
                                        break;
                                    }
                                } else {
                                    xbdVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        xbdVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ tvc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
