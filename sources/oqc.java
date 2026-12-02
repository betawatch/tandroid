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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oqc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ oqc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k6d k6dVar;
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
                if (!zVar.A && (k6dVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        r9f r9fVar = k6dVar.d;
                        if (r9fVar == null) {
                            k6dVar.b(3, null, j);
                            break;
                        } else {
                            r9fVar.getClass();
                            b6d g = e6d.g(k6dVar);
                            if (g != null && g.i && (!z || e6d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                e6d.x(g, k6dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                k6dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (k6dVar.d == null) {
                        k6dVar.b(3, null, j);
                        break;
                    } else {
                        b6d g2 = e6d.g(k6dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = fg7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !e6d.G(g2) || user == null || !user.bot) {
                                    k6dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    atb resourceProvider = S.getResourceProvider();
                                    a6d a6dVar = new a6d(g2, k6dVar, j, bytes);
                                    ArrayList arrayList = l85.a;
                                    i85 i85Var = new i85(new boolean[]{false}, a6dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    qt qtVar = new qt((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) i85Var, (byte) 7);
                                    if (!D.P()) {
                                        l85.a.add(qtVar);
                                        D.D0(qtVar);
                                        gl.e3(new tg4(qtVar, zArr, i85Var, b), 10000L);
                                        break;
                                    } else {
                                        qtVar.run();
                                        break;
                                    }
                                } else {
                                    k6dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        k6dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ oqc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
