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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fqe implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ fqe(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m6f m6fVar;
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
                if (!zVar.A && (m6fVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        b6f b6fVar = m6fVar.d;
                        if (b6fVar == null) {
                            m6fVar.b(3, null, j);
                            break;
                        } else {
                            b6fVar.getClass();
                            c6f g = g6f.g(m6fVar);
                            if (g != null && g.i && (!z || g6f.F(g))) {
                                jfc jfcVar = new jfc();
                                jfcVar.with_wallet = z;
                                g6f.x(g, m6fVar, j, jfcVar, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                m6fVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (m6fVar.d == null) {
                        m6fVar.b(3, null, j);
                        break;
                    } else {
                        c6f g2 = g6f.g(m6fVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = wp7.w1(g2.b).b2(Long.valueOf(j2));
                                e T = LaunchActivity.T();
                                if (g2 != null || !g6f.F(g2) || user == null || !user.bot) {
                                    m6fVar.b(5, null, j);
                                    break;
                                } else if (T != null && T.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = T.getContext();
                                    int i2 = g2.b;
                                    bqd resourceProvider = T.getResourceProvider();
                                    a6f a6fVar = new a6f(g2, m6fVar, j, bytes);
                                    ArrayList arrayList = ih5.a;
                                    fh5 fh5Var = new fh5(new boolean[]{false}, a6fVar);
                                    c F = c.F(i2);
                                    boolean[] zArr = {false};
                                    pv pvVar = new pv((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) fh5Var, (byte) 7);
                                    if (!F.R()) {
                                        ih5.a.add(pvVar);
                                        F.H0(pvVar);
                                        an.i3(new in4(pvVar, zArr, fh5Var, b), 10000L);
                                        break;
                                    } else {
                                        pvVar.run();
                                        break;
                                    }
                                } else {
                                    m6fVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e T2 = LaunchActivity.T();
                        if (g2 != null) {
                        }
                        m6fVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ fqe(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
