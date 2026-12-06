// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j49 implements ut7 {
    public static final j49 c;
    public static final List d;
    public boolean a;
    public dk8 b;

    static {
        j49 j49Var = new j49();
        j49Var.b = new dk8(j49Var, (byte) 28);
        c = j49Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (fma.V0) {
            ArrayList arrayList = new ArrayList(fma.u1);
            Collections.sort(arrayList, new ir7((byte) 13));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ema emaVar = (ema) obj;
                if (emaVar != fma.w1 && !emaVar.c && emaVar.d) {
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    emaVar.a.i(edit);
                    edit.apply();
                    fma.w1 = emaVar;
                    yt7.e().k(yt7.F4, new Object[0]);
                    yt7.e().k(yt7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, fma.w1.a);
                    return;
                }
            }
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dk8 dk8Var = this.b;
        if (i == yt7.G4) {
            boolean z = fma.a;
            if (qh7.e1().getBoolean("proxy_enabled", false) && fma.w1 != null && fma.V0 && fma.u1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == yt7.F4) {
            ul.r(dk8Var);
            return;
        }
        if (i == yt7.V1 && i2 == uic.t0) {
            boolean z2 = fma.a;
            if (((!qh7.e1().getBoolean("proxy_enabled", false) || fma.w1 == null) && !fma.V0) || fma.u1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                ul.r(dk8Var);
            } else {
                if (this.a) {
                    return;
                }
                ul.f3(dk8Var, ((Integer) d.get(fma.W0)).intValue() * 1000);
            }
        }
    }
}
