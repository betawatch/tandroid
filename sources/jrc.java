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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jrc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jrc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j7d j7dVar;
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
                if (!zVar.A && (j7dVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        raf rafVar = j7dVar.d;
                        if (rafVar == null) {
                            j7dVar.b(3, null, j);
                            break;
                        } else {
                            rafVar.getClass();
                            y6d g = c7d.g(j7dVar);
                            if (g != null && g.i && (!z || c7d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                c7d.x(g, j7dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                j7dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (j7dVar.d == null) {
                        j7dVar.b(3, null, j);
                        break;
                    } else {
                        y6d g2 = c7d.g(j7dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = zg7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !c7d.G(g2) || user == null || !user.bot) {
                                    j7dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    stb resourceProvider = S.getResourceProvider();
                                    x6d x6dVar = new x6d(g2, j7dVar, j, bytes);
                                    ArrayList arrayList = g95.a;
                                    d95 d95Var = new d95(new boolean[]{false}, x6dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    du duVar = new du((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) d95Var, (byte) 7);
                                    if (!D.P()) {
                                        g95.a.add(duVar);
                                        D.D0(duVar);
                                        ol.e3(new ph4(duVar, zArr, d95Var, b), 10000L);
                                        break;
                                    } else {
                                        duVar.run();
                                        break;
                                    }
                                } else {
                                    j7dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        j7dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ jrc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
