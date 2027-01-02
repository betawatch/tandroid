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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class euf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ euf(Intent intent, xmc xmcVar, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = xmcVar;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r9g r9gVar;
        w8d w8dVar;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (xmc) this.f, (Context) this.h, this.b, this.c, this.d);
                break;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (r9gVar = zVar.R) != null) {
                    if (i != 19) {
                        qhf qhfVar = r9gVar.d;
                        if (qhfVar == null) {
                            r9gVar.b(3, null, j);
                            break;
                        } else {
                            qhfVar.getClass();
                            i9g g = l9g.g(r9gVar);
                            if (g != null && g.i && (!z || l9g.F(g))) {
                                tdd tddVar = new tdd();
                                tddVar.with_wallet = z;
                                l9g.x(g, r9gVar, j, tddVar, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                r9gVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (r9gVar.d == null) {
                        r9gVar.b(3, null, j);
                        break;
                    } else {
                        i9g g2 = l9g.g(r9gVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                w8dVar = rd7.w1(g2.b).b2(Long.valueOf(j2));
                                e T = LaunchActivity.T();
                                if (g2 != null || !l9g.F(g2) || w8dVar == null || !w8dVar.bot) {
                                    r9gVar.b(5, null, j);
                                    break;
                                } else if (T != null && T.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = T.getContext();
                                    int i2 = g2.b;
                                    ave resourceProvider = T.getResourceProvider();
                                    h9g h9gVar = new h9g(g2, r9gVar, j, bytes);
                                    ArrayList arrayList = s85.a;
                                    p85 p85Var = new p85(new boolean[]{false}, h9gVar);
                                    c F = c.F(i2);
                                    boolean[] zArr = {false};
                                    cv cvVar = new cv((Object) zArr, (Object) context, i2, (Object) w8dVar, (Object) jSONObject, (Object) resourceProvider, (Object) p85Var, (byte) 7);
                                    if (!F.R()) {
                                        s85.a.add(cvVar);
                                        F.H0(cvVar);
                                        pm.i3(new pf4((Object) cvVar, (Object) zArr, (Object) p85Var, (byte) 20), 10000L);
                                        break;
                                    } else {
                                        cvVar.run();
                                        break;
                                    }
                                } else {
                                    r9gVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        w8dVar = null;
                        e T2 = LaunchActivity.T();
                        if (g2 != null) {
                        }
                        r9gVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ euf(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
