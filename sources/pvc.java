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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pvc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pvc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tbd tbdVar;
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
                if (!zVar.A && (tbdVar = zVar.R) != null) {
                    if (i != 19) {
                        yef yefVar = tbdVar.d;
                        if (yefVar == null) {
                            tbdVar.b(3, null, j);
                            break;
                        } else {
                            yefVar.getClass();
                            kbd g = nbd.g(tbdVar);
                            if (g != null && g.i && (!z || nbd.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                nbd.x(g, tbdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                tbdVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (tbdVar.d == null) {
                        tbdVar.b(3, null, j);
                        break;
                    } else {
                        kbd g2 = nbd.g(tbdVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = lj7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !nbd.G(g2) || user == null || !user.bot) {
                                    tbdVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    yxb resourceProvider = S.getResourceProvider();
                                    jbd jbdVar = new jbd(g2, tbdVar, j, bytes);
                                    ArrayList arrayList = tb5.a;
                                    qb5 qb5Var = new qb5(new boolean[]{false}, jbdVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    pu puVar = new pu((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) qb5Var, (byte) 7);
                                    if (!D.P()) {
                                        tb5.a.add(puVar);
                                        D.E0(puVar);
                                        bm.g3(new oj4((Object) puVar, (Object) zArr, (Object) qb5Var, (byte) 17), 10000L);
                                        break;
                                    } else {
                                        puVar.run();
                                        break;
                                    }
                                } else {
                                    tbdVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        tbdVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ pvc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
