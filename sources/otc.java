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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class otc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ otc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q9d q9dVar;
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
                if (!zVar.A && (q9dVar = zVar.R) != null) {
                    if (i != 19) {
                        wcf wcfVar = q9dVar.d;
                        if (wcfVar == null) {
                            q9dVar.b(3, null, j);
                            break;
                        } else {
                            wcfVar.getClass();
                            g9d g = j9d.g(q9dVar);
                            if (g != null && g.i && (!z || j9d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                j9d.x(g, q9dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                q9dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (q9dVar.d == null) {
                        q9dVar.b(3, null, j);
                        break;
                    } else {
                        g9d g2 = j9d.g(q9dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = li7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !j9d.G(g2) || user == null || !user.bot) {
                                    q9dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    ewb resourceProvider = S.getResourceProvider();
                                    f9d f9dVar = new f9d(g2, q9dVar, j, bytes);
                                    ArrayList arrayList = za5.a;
                                    wa5 wa5Var = new wa5(new boolean[]{false}, f9dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    ou ouVar = new ou((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) wa5Var, (byte) 7);
                                    if (!D.P()) {
                                        za5.a.add(ouVar);
                                        D.D0(ouVar);
                                        am.g3(new qi4((Object) ouVar, (Object) zArr, (Object) wa5Var, (byte) 17), 10000L);
                                        break;
                                    } else {
                                        ouVar.run();
                                        break;
                                    }
                                } else {
                                    q9dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        q9dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ otc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
