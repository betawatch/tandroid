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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hpc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hpc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f5d f5dVar;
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
                if (!zVar.A && (f5dVar = zVar.R) != null) {
                    if (i != 19) {
                        o8f o8fVar = f5dVar.d;
                        if (o8fVar == null) {
                            f5dVar.b(3, null, j);
                            break;
                        } else {
                            o8fVar.getClass();
                            w4d g = z4d.g(f5dVar);
                            if (g != null && g.i && (!z || z4d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                z4d.x(g, f5dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                f5dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (f5dVar.d == null) {
                        f5dVar.b(3, null, j);
                        break;
                    } else {
                        w4d g2 = z4d.g(f5dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = ef7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !z4d.G(g2) || user == null || !user.bot) {
                                    f5dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    trb resourceProvider = S.getResourceProvider();
                                    v4d v4dVar = new v4d(g2, f5dVar, j, bytes);
                                    ArrayList arrayList = o75.a;
                                    l75 l75Var = new l75(new boolean[]{false}, v4dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    rt rtVar = new rt((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) l75Var, (byte) 7);
                                    if (!D.P()) {
                                        o75.a.add(rtVar);
                                        D.D0(rtVar);
                                        hl.e3(new uf4((Object) rtVar, (Object) zArr, (Object) l75Var, (byte) 20), 10000L);
                                        break;
                                    } else {
                                        rtVar.run();
                                        break;
                                    }
                                } else {
                                    f5dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        f5dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ hpc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
