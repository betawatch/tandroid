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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m8d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ m8d(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wod wodVar;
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
                if (!zVar.A && (wodVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        kod kodVar = wodVar.d;
                        if (kodVar == null) {
                            wodVar.b(3, null, j);
                            break;
                        } else {
                            kodVar.getClass();
                            lod g = ood.g(wodVar);
                            if (g != null && g.i && (!z || ood.F(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                ood.x(g, wodVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                wodVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (wodVar.d == null) {
                        wodVar.b(3, null, j);
                        break;
                    } else {
                        lod g2 = ood.g(wodVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = pq7.v1(g2.b).a2(Long.valueOf(j2));
                                e T = LaunchActivity.T();
                                if (g2 != null || !ood.F(g2) || user == null || !user.bot) {
                                    wodVar.b(5, null, j);
                                    break;
                                } else if (T != null && T.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = T.getContext();
                                    int i2 = g2.b;
                                    h8c resourceProvider = T.getResourceProvider();
                                    jod jodVar = new jod(g2, wodVar, j, bytes);
                                    ArrayList arrayList = th5.a;
                                    qh5 qh5Var = new qh5(new boolean[]{false}, jodVar);
                                    c F = c.F(i2);
                                    boolean[] zArr = {false};
                                    rv rvVar = new rv((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) qh5Var, (byte) 7);
                                    if (!F.R()) {
                                        th5.a.add(rvVar);
                                        F.H0(rvVar);
                                        cn.h3(new qn4(rvVar, zArr, qh5Var, b), 10000L);
                                        break;
                                    } else {
                                        rvVar.run();
                                        break;
                                    }
                                } else {
                                    wodVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e T2 = LaunchActivity.T();
                        if (g2 != null) {
                        }
                        wodVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ m8d(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
