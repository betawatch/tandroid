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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rvc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rvc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vbd vbdVar;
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
                if (!zVar.A && (vbdVar = zVar.R) != null) {
                    if (i != 19) {
                        aff affVar = vbdVar.d;
                        if (affVar == null) {
                            vbdVar.b(3, null, j);
                            break;
                        } else {
                            affVar.getClass();
                            mbd g = pbd.g(vbdVar);
                            if (g != null && g.i && (!z || pbd.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                pbd.x(g, vbdVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                vbdVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (vbdVar.d == null) {
                        vbdVar.b(3, null, j);
                        break;
                    } else {
                        mbd g2 = pbd.g(vbdVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = mj7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !pbd.G(g2) || user == null || !user.bot) {
                                    vbdVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    ayb resourceProvider = S.getResourceProvider();
                                    lbd lbdVar = new lbd(g2, vbdVar, j, bytes);
                                    ArrayList arrayList = ub5.a;
                                    rb5 rb5Var = new rb5(new boolean[]{false}, lbdVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    pu puVar = new pu((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) rb5Var, (byte) 7);
                                    if (!D.P()) {
                                        ub5.a.add(puVar);
                                        D.E0(puVar);
                                        bm.g3(new pj4((Object) puVar, (Object) zArr, (Object) rb5Var, (byte) 17), 10000L);
                                        break;
                                    } else {
                                        puVar.run();
                                        break;
                                    }
                                } else {
                                    vbdVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        vbdVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ rvc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
