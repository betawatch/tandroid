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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lqc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ lqc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j6d j6dVar;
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
                if (!zVar.A && (j6dVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        q9f q9fVar = j6dVar.d;
                        if (q9fVar == null) {
                            j6dVar.b(3, null, j);
                            break;
                        } else {
                            q9fVar.getClass();
                            z5d g = d6d.g(j6dVar);
                            if (g != null && g.i && (!z || d6d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                d6d.x(g, j6dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                j6dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (j6dVar.d == null) {
                        j6dVar.b(3, null, j);
                        break;
                    } else {
                        z5d g2 = d6d.g(j6dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = fg7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !d6d.G(g2) || user == null || !user.bot) {
                                    j6dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    ysb resourceProvider = S.getResourceProvider();
                                    y5d y5dVar = new y5d(g2, j6dVar, j, bytes);
                                    ArrayList arrayList = m85.a;
                                    j85 j85Var = new j85(new boolean[]{false}, y5dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    qt qtVar = new qt((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) j85Var, (byte) 7);
                                    if (!D.P()) {
                                        m85.a.add(qtVar);
                                        D.D0(qtVar);
                                        gl.e3(new ug4(qtVar, zArr, j85Var, b), 10000L);
                                        break;
                                    } else {
                                        qtVar.run();
                                        break;
                                    }
                                } else {
                                    j6dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        j6dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ lqc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
