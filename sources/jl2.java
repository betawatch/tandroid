// default package

import android.content.Context;
import android.content.Intent;
import android.text.Spannable;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jl2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jl2(sl2 sl2Var, long j, pl2 pl2Var, int i, boolean z, do4 do4Var) {
        this.e = sl2Var;
        this.c = j;
        this.f = pl2Var;
        this.b = i;
        this.d = z;
        this.h = do4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x018a A[Catch: all -> 0x01aa, TryCatch #0 {, blocks: (B:62:0x0133, B:64:0x013d, B:66:0x0149, B:68:0x0151, B:71:0x0158, B:73:0x015e, B:75:0x0168, B:81:0x0172, B:82:0x0179, B:84:0x018a, B:86:0x0193, B:88:0x0199, B:89:0x01a4, B:93:0x01a6), top: B:61:0x0133 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0199 A[Catch: all -> 0x01aa, TryCatch #0 {, blocks: (B:62:0x0133, B:64:0x013d, B:66:0x0149, B:68:0x0151, B:71:0x0158, B:73:0x015e, B:75:0x0168, B:81:0x0172, B:82:0x0179, B:84:0x018a, B:86:0x0193, B:88:0x0199, B:89:0x01a4, B:93:0x01a6), top: B:61:0x0133 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        y3d y3dVar;
        TLRPC.User user;
        switch (this.a) {
            case 0:
                sl2 sl2Var = (sl2) this.e;
                long j = this.c;
                pl2 pl2Var = (pl2) this.f;
                int i = this.b;
                boolean z2 = this.d;
                do4 do4Var = (do4) this.h;
                synchronized (tl2.d) {
                    Spannable spannable = (Spannable) sl2Var.a.get();
                    if (spannable == null || sl2Var.b.get(Long.valueOf(j)) != pl2Var) {
                        return;
                    }
                    String str = pl2Var.a;
                    if (i <= spannable.length() && i == str.length()) {
                        for (int i2 = 0; i2 < str.length(); i2++) {
                            if (spannable.charAt(i2) == str.charAt(i2)) {
                            }
                        }
                        z = true;
                        if (z && !z2) {
                            tl2.a(spannable, i, (g46) do4Var.b);
                        }
                        sl2Var.b.remove(Long.valueOf(j));
                        if (sl2Var.b.isEmpty()) {
                            tl2.e.remove(sl2Var);
                            if (spannable instanceof nl2) {
                                ((nl2) spannable).a = true;
                            }
                        }
                        if (z) {
                            op7.e().k(op7.l4, new Object[0]);
                        }
                        return;
                    }
                    z = false;
                    if (z) {
                        tl2.a(spannable, i, (g46) do4Var.b);
                    }
                    sl2Var.b.remove(Long.valueOf(j));
                    if (sl2Var.b.isEmpty()) {
                    }
                    if (z) {
                    }
                    return;
                }
            case 1:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (TL_phone.PhoneCall) this.f, (Context) this.h, this.b, this.c, this.d);
                return;
            default:
                z zVar = (z) this.e;
                int i3 = this.b;
                long j2 = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str2 = (String) this.h;
                boolean z3 = this.d;
                if (zVar.A || (y3dVar = zVar.R) == null) {
                    return;
                }
                if (i3 != 19) {
                    i7f i7fVar = y3dVar.d;
                    if (i7fVar == null) {
                        y3dVar.b(3, null, j2);
                        return;
                    }
                    i7fVar.getClass();
                    o3d g = r3d.g(y3dVar);
                    if (g == null || !g.i || (z3 && !r3d.G(g))) {
                        y3dVar.b(3, null, j2);
                        return;
                    }
                    TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                    tL_widgetQueryTypeData.with_wallet = z3;
                    r3d.x(g, y3dVar, j2, tL_widgetQueryTypeData, str2.getBytes(StandardCharsets.UTF_8));
                    return;
                }
                if (y3dVar.d == null) {
                    y3dVar.b(3, null, j2);
                    return;
                }
                o3d g2 = r3d.g(y3dVar);
                if (g2 != null) {
                    long j3 = g2.n;
                    if (j3 != 0) {
                        user = ye7.t1(g2.b).Y1(Long.valueOf(j3));
                        e S = LaunchActivity.S();
                        if (g2 != null || !r3d.G(g2) || user == null || !user.bot) {
                            y3dVar.b(5, null, j2);
                            return;
                        }
                        if (S == null || S.getContext() == null) {
                            y3dVar.b(3, null, j2);
                            return;
                        }
                        byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                        Context context = S.getContext();
                        int i4 = g2.b;
                        wqb resourceProvider = S.getResourceProvider();
                        n3d n3dVar = new n3d(g2, y3dVar, j2, bytes);
                        ArrayList arrayList = g75.a;
                        d75 d75Var = new d75(new boolean[]{false}, n3dVar);
                        c C = c.C(i4);
                        boolean[] zArr = {false};
                        ru ruVar = new ru((Object) zArr, (Object) context, i4, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) d75Var, (byte) 7);
                        if (C.M()) {
                            ruVar.run();
                            return;
                        }
                        g75.a.add(ruVar);
                        C.A0(ruVar);
                        hm.d3(new wf4((Object) ruVar, (Object) zArr, (Object) d75Var, (byte) 20), 10000L);
                        return;
                    }
                }
                user = null;
                e S2 = LaunchActivity.S();
                if (g2 != null) {
                }
                y3dVar.b(5, null, j2);
                return;
        }
    }

    public /* synthetic */ jl2(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public /* synthetic */ jl2(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
