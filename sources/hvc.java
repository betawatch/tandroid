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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hvc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hvc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kbd kbdVar;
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
                if (!zVar.A && (kbdVar = zVar.R) != null) {
                    if (i != 19) {
                        oef oefVar = kbdVar.d;
                        if (oefVar == null) {
                            kbdVar.b(3, null, j);
                            break;
                        } else {
                            oefVar.getClass();
                            bbd g = ebd.g(kbdVar);
                            if (g != null && g.i && (!z || ebd.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                ebd.x(g, kbdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                kbdVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (kbdVar.d == null) {
                        kbdVar.b(3, null, j);
                        break;
                    } else {
                        bbd g2 = ebd.g(kbdVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = ij7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !ebd.G(g2) || user == null || !user.bot) {
                                    kbdVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    rxb resourceProvider = S.getResourceProvider();
                                    abd abdVar = new abd(g2, kbdVar, j, bytes);
                                    ArrayList arrayList = rb5.a;
                                    ob5 ob5Var = new ob5(new boolean[]{false}, abdVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    pu puVar = new pu((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) ob5Var, (byte) 7);
                                    if (!D.P()) {
                                        rb5.a.add(puVar);
                                        D.E0(puVar);
                                        bm.g3(new mj4((Object) puVar, (Object) zArr, (Object) ob5Var, (byte) 17), 10000L);
                                        break;
                                    } else {
                                        puVar.run();
                                        break;
                                    }
                                } else {
                                    kbdVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        kbdVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ hvc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
