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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class azc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ azc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ffd ffdVar;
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
                if (!zVar.A && (ffdVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        lif lifVar = ffdVar.d;
                        if (lifVar == null) {
                            ffdVar.b(3, null, j);
                            break;
                        } else {
                            lifVar.getClass();
                            wed g = zed.g(ffdVar);
                            if (g != null && g.i && (!z || zed.F(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                zed.x(g, ffdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                ffdVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (ffdVar.d == null) {
                        ffdVar.b(3, null, j);
                        break;
                    } else {
                        wed g2 = zed.g(ffdVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = pk7.u1(g2.b).Z1(Long.valueOf(j2));
                                e T = LaunchActivity.T();
                                if (g2 != null || !zed.F(g2) || user == null || !user.bot) {
                                    ffdVar.b(5, null, j);
                                    break;
                                } else if (T != null && T.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = T.getContext();
                                    int i2 = g2.b;
                                    k0c resourceProvider = T.getResourceProvider();
                                    ved vedVar = new ved(g2, ffdVar, j, bytes);
                                    ArrayList arrayList = dc5.a;
                                    ac5 ac5Var = new ac5(new boolean[]{false}, vedVar);
                                    c F = c.F(i2);
                                    boolean[] zArr = {false};
                                    pu puVar = new pu((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) ac5Var, (byte) 7);
                                    if (!F.R()) {
                                        dc5.a.add(puVar);
                                        F.H0(puVar);
                                        bm.h3(new ui4(puVar, zArr, ac5Var, b), 10000L);
                                        break;
                                    } else {
                                        puVar.run();
                                        break;
                                    }
                                } else {
                                    ffdVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e T2 = LaunchActivity.T();
                        if (g2 != null) {
                        }
                        ffdVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ azc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
