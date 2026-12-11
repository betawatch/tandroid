// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class j59 implements nu7 {
    public static final j59 c;
    public static final List d;
    public boolean a;
    public b59 b;

    static {
        j59 j59Var = new j59();
        j59Var.b = new b59(j59Var, (byte) 1);
        c = j59Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (uma.V0) {
            ArrayList arrayList = new ArrayList(uma.u1);
            Collections.sort(arrayList, new or7((byte) 14));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tma tmaVar = (tma) obj;
                if (tmaVar != uma.w1 && !tmaVar.c && tmaVar.d) {
                    SharedPreferences.Editor edit = li7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    tmaVar.a.i(edit);
                    edit.apply();
                    uma.w1 = tmaVar;
                    ru7.e().k(ru7.F4, new Object[0]);
                    ru7.e().k(ru7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, uma.w1.a);
                    return;
                }
            }
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b59 b59Var = this.b;
        if (i == ru7.G4) {
            boolean z = uma.a;
            if (li7.e1().getBoolean("proxy_enabled", false) && uma.w1 != null && uma.V0 && uma.u1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == ru7.F4) {
            am.r(b59Var);
            return;
        }
        if (i == ru7.V1 && i2 == djc.t0) {
            boolean z2 = uma.a;
            if (((!li7.e1().getBoolean("proxy_enabled", false) || uma.w1 == null) && !uma.V0) || uma.u1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                am.r(b59Var);
            } else {
                if (this.a) {
                    return;
                }
                am.g3(b59Var, ((Integer) d.get(uma.W0)).intValue() * 1000);
            }
        }
    }
}
