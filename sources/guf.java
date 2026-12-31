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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class guf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ guf(Intent intent, znc zncVar, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = zncVar;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9g w9gVar;
        s8d s8dVar;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (znc) this.f, (Context) this.h, this.b, this.c, this.d);
                break;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (w9gVar = zVar.R) != null) {
                    if (i != 19) {
                        rhf rhfVar = w9gVar.d;
                        if (rhfVar == null) {
                            w9gVar.b(3, null, j);
                            break;
                        } else {
                            rhfVar.getClass();
                            n9g g = q9g.g(w9gVar);
                            if (g != null && g.i && (!z || q9g.F(g))) {
                                qdd qddVar = new qdd();
                                qddVar.with_wallet = z;
                                q9g.x(g, w9gVar, j, qddVar, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                w9gVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (w9gVar.d == null) {
                        w9gVar.b(3, null, j);
                        break;
                    } else {
                        n9g g2 = q9g.g(w9gVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                s8dVar = gg7.w1(g2.b).b2(Long.valueOf(j2));
                                e T = LaunchActivity.T();
                                if (g2 != null || !q9g.F(g2) || s8dVar == null || !s8dVar.bot) {
                                    w9gVar.b(5, null, j);
                                    break;
                                } else if (T != null && T.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = T.getContext();
                                    int i2 = g2.b;
                                    wue resourceProvider = T.getResourceProvider();
                                    m9g m9gVar = new m9g(g2, w9gVar, j, bytes);
                                    ArrayList arrayList = oa5.a;
                                    la5 la5Var = new la5(new boolean[]{false}, m9gVar);
                                    c F = c.F(i2);
                                    boolean[] zArr = {false};
                                    cv cvVar = new cv((Object) zArr, (Object) context, i2, (Object) s8dVar, (Object) jSONObject, (Object) resourceProvider, (Object) la5Var, (byte) 7);
                                    if (!F.R()) {
                                        oa5.a.add(cvVar);
                                        F.H0(cvVar);
                                        pm.i3(new ih4((Object) cvVar, (Object) zArr, (Object) la5Var, (byte) 20), 10000L);
                                        break;
                                    } else {
                                        cvVar.run();
                                        break;
                                    }
                                } else {
                                    w9gVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        s8dVar = null;
                        e T2 = LaunchActivity.T();
                        if (g2 != null) {
                        }
                        w9gVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ guf(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
