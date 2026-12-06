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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ftc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ftc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f9d f9dVar;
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
                if (!zVar.A && (f9dVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        lcf lcfVar = f9dVar.d;
                        if (lcfVar == null) {
                            f9dVar.b(3, null, j);
                            break;
                        } else {
                            lcfVar.getClass();
                            w8d g = z8d.g(f9dVar);
                            if (g != null && g.i && (!z || z8d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                z8d.x(g, f9dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                f9dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (f9dVar.d == null) {
                        f9dVar.b(3, null, j);
                        break;
                    } else {
                        w8d g2 = z8d.g(f9dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = qh7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !z8d.G(g2) || user == null || !user.bot) {
                                    f9dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    nvb resourceProvider = S.getResourceProvider();
                                    v8d v8dVar = new v8d(g2, f9dVar, j, bytes);
                                    ArrayList arrayList = v95.a;
                                    s95 s95Var = new s95(new boolean[]{false}, v8dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    ju juVar = new ju((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) s95Var, (byte) 7);
                                    if (!D.P()) {
                                        v95.a.add(juVar);
                                        D.D0(juVar);
                                        ul.f3(new ei4(juVar, zArr, s95Var, b), 10000L);
                                        break;
                                    } else {
                                        juVar.run();
                                        break;
                                    }
                                } else {
                                    f9dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        f9dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ ftc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
