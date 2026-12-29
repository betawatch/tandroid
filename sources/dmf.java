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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class dmf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ dmf(Intent intent, olc olcVar, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = olcVar;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f2g f2gVar;
        k2d k2dVar;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (olc) this.f, (Context) this.h, this.b, this.c, this.d);
                break;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (f2gVar = zVar.R) != null) {
                    if (i != 19) {
                        v1g v1gVar = f2gVar.d;
                        if (v1gVar == null) {
                            f2gVar.b(3, null, j);
                            break;
                        } else {
                            v1gVar.getClass();
                            w1g g = z1g.g(f2gVar);
                            if (g != null && g.i && (!z || z1g.F(g))) {
                                o5d o5dVar = new o5d();
                                o5dVar.with_wallet = z;
                                z1g.x(g, f2gVar, j, o5dVar, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                f2gVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (f2gVar.d == null) {
                        f2gVar.b(3, null, j);
                        break;
                    } else {
                        w1g g2 = z1g.g(f2gVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                k2dVar = mk7.w1(g2.b).b2(Long.valueOf(j2));
                                e T = LaunchActivity.T();
                                if (g2 != null || !z1g.F(g2) || k2dVar == null || !k2dVar.bot) {
                                    f2gVar.b(5, null, j);
                                    break;
                                } else if (T != null && T.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = T.getContext();
                                    int i2 = g2.b;
                                    ule resourceProvider = T.getResourceProvider();
                                    u1g u1gVar = new u1g(g2, f2gVar, j, bytes);
                                    ArrayList arrayList = id5.a;
                                    fd5 fd5Var = new fd5(new boolean[]{false}, u1gVar);
                                    c F = c.F(i2);
                                    boolean[] zArr = {false};
                                    bv bvVar = new bv((Object) zArr, (Object) context, i2, (Object) k2dVar, (Object) jSONObject, (Object) resourceProvider, (Object) fd5Var, (byte) 7);
                                    if (!F.R()) {
                                        id5.a.add(bvVar);
                                        F.H0(bvVar);
                                        nm.i3(new oj4((Object) bvVar, (Object) zArr, (Object) fd5Var, (byte) 20), 10000L);
                                        break;
                                    } else {
                                        bvVar.run();
                                        break;
                                    }
                                } else {
                                    f2gVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        k2dVar = null;
                        e T2 = LaunchActivity.T();
                        if (g2 != null) {
                        }
                        f2gVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ dmf(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
