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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c6d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ c6d(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hmd hmdVar;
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
                if (!zVar.A && (hmdVar = zVar.R) != null) {
                    if (i != 19) {
                        wld wldVar = hmdVar.d;
                        if (wldVar == null) {
                            hmdVar.b(3, null, j);
                            break;
                        } else {
                            wldVar.getClass();
                            xld g = amd.g(hmdVar);
                            if (g != null && g.i && (!z || amd.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                amd.x(g, hmdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                hmdVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (hmdVar.d == null) {
                        hmdVar.b(3, null, j);
                        break;
                    } else {
                        xld g2 = amd.g(hmdVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = ep7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !amd.G(g2) || user == null || !user.bot) {
                                    hmdVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    f6c resourceProvider = S.getResourceProvider();
                                    vld vldVar = new vld(g2, hmdVar, j, bytes);
                                    ArrayList arrayList = mg5.a;
                                    jg5 jg5Var = new jg5(new boolean[]{false}, vldVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    ru ruVar = new ru((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) jg5Var, (byte) 7);
                                    if (!D.P()) {
                                        mg5.a.add(ruVar);
                                        D.E0(ruVar);
                                        cm.g3(new dn4((Object) ruVar, (Object) zArr, (Object) jg5Var, (byte) 17), 10000L);
                                        break;
                                    } else {
                                        ruVar.run();
                                        break;
                                    }
                                } else {
                                    hmdVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        hmdVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ c6d(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
