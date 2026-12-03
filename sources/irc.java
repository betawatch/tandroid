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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class irc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ irc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i7d i7dVar;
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
                if (!zVar.A && (i7dVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        qaf qafVar = i7dVar.d;
                        if (qafVar == null) {
                            i7dVar.b(3, null, j);
                            break;
                        } else {
                            qafVar.getClass();
                            x6d g = b7d.g(i7dVar);
                            if (g != null && g.i && (!z || b7d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                b7d.x(g, i7dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                i7dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (i7dVar.d == null) {
                        i7dVar.b(3, null, j);
                        break;
                    } else {
                        x6d g2 = b7d.g(i7dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = yg7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !b7d.G(g2) || user == null || !user.bot) {
                                    i7dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    rtb resourceProvider = S.getResourceProvider();
                                    w6d w6dVar = new w6d(g2, i7dVar, j, bytes);
                                    ArrayList arrayList = f95.a;
                                    c95 c95Var = new c95(new boolean[]{false}, w6dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    du duVar = new du((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) c95Var, (byte) 7);
                                    if (!D.P()) {
                                        f95.a.add(duVar);
                                        D.D0(duVar);
                                        ol.e3(new oh4(duVar, zArr, c95Var, b), 10000L);
                                        break;
                                    } else {
                                        duVar.run();
                                        break;
                                    }
                                } else {
                                    i7dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        i7dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ irc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
