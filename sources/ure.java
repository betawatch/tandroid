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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ure implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ure(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8f b8fVar;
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
                if (!zVar.A && (b8fVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        q7f q7fVar = b8fVar.d;
                        if (q7fVar == null) {
                            b8fVar.b(3, null, j);
                            break;
                        } else {
                            q7fVar.getClass();
                            r7f g = v7f.g(b8fVar);
                            if (g != null && g.i && (!z || v7f.F(g))) {
                                rgc rgcVar = new rgc();
                                rgcVar.with_wallet = z;
                                v7f.x(g, b8fVar, j, rgcVar, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                b8fVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (b8fVar.d == null) {
                        b8fVar.b(3, null, j);
                        break;
                    } else {
                        r7f g2 = v7f.g(b8fVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = kq7.w1(g2.b).b2(Long.valueOf(j2));
                                e T = LaunchActivity.T();
                                if (g2 != null || !v7f.F(g2) || user == null || !user.bot) {
                                    b8fVar.b(5, null, j);
                                    break;
                                } else if (T != null && T.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = T.getContext();
                                    int i2 = g2.b;
                                    krd resourceProvider = T.getResourceProvider();
                                    p7f p7fVar = new p7f(g2, b8fVar, j, bytes);
                                    ArrayList arrayList = kh5.a;
                                    hh5 hh5Var = new hh5(new boolean[]{false}, p7fVar);
                                    c F = c.F(i2);
                                    boolean[] zArr = {false};
                                    pv pvVar = new pv((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) hh5Var, (byte) 7);
                                    if (!F.R()) {
                                        kh5.a.add(pvVar);
                                        F.H0(pvVar);
                                        an.i3(new jn4(pvVar, zArr, hh5Var, b), 10000L);
                                        break;
                                    } else {
                                        pvVar.run();
                                        break;
                                    }
                                } else {
                                    b8fVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e T2 = LaunchActivity.T();
                        if (g2 != null) {
                        }
                        b8fVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ ure(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
