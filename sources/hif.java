// default package

import android.content.Context;
import android.content.Intent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hif implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hif(Intent intent, wic wicVar, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = wicVar;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lyf lyfVar;
        qzc qzcVar;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (wic) this.f, (Context) this.h, this.b, this.c, this.d);
                break;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (lyfVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        byf byfVar = lyfVar.d;
                        if (byfVar == null) {
                            lyfVar.b(3, null, j);
                            break;
                        } else {
                            byfVar.getClass();
                            cyf g = fyf.g(lyfVar);
                            if (g != null && g.i && (!z || fyf.F(g))) {
                                u2d u2dVar = new u2d();
                                u2dVar.with_wallet = z;
                                fyf.x(g, lyfVar, j, u2dVar, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                lyfVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (lyfVar.d == null) {
                        lyfVar.b(3, null, j);
                        break;
                    } else {
                        cyf g2 = fyf.g(lyfVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                qzcVar = gj7.w1(g2.b).b2(Long.valueOf(j2));
                                e T = LaunchActivity.T();
                                if (g2 != null || !fyf.F(g2) || qzcVar == null || !qzcVar.bot) {
                                    lyfVar.b(5, null, j);
                                    break;
                                } else if (T != null && T.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = T.getContext();
                                    int i2 = g2.b;
                                    wie resourceProvider = T.getResourceProvider();
                                    ayf ayfVar = new ayf(g2, lyfVar, j, bytes);
                                    ArrayList arrayList = gd5.a;
                                    dd5 dd5Var = new dd5(new boolean[]{false}, ayfVar);
                                    c F = c.F(i2);
                                    boolean[] zArr = {false};
                                    bv bvVar = new bv((Object) zArr, (Object) context, i2, (Object) qzcVar, (Object) jSONObject, (Object) resourceProvider, (Object) dd5Var, (byte) 7);
                                    if (!F.R()) {
                                        gd5.a.add(bvVar);
                                        F.H0(bvVar);
                                        nm.i3(new rj4(bvVar, zArr, dd5Var, b), 10000L);
                                        break;
                                    } else {
                                        bvVar.run();
                                        break;
                                    }
                                } else {
                                    lyfVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        qzcVar = null;
                        e T2 = LaunchActivity.T();
                        if (g2 != null) {
                        }
                        lyfVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ hif(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
