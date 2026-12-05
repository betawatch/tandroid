// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a49 implements nt7 {
    public static final a49 c;
    public static final List d;
    public boolean a;
    public vj8 b;

    static {
        a49 a49Var = new a49();
        a49Var.b = new vj8(a49Var, (byte) 28);
        c = a49Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (tla.V0) {
            ArrayList arrayList = new ArrayList(tla.u1);
            Collections.sort(arrayList, new cr7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sla slaVar = (sla) obj;
                if (slaVar != tla.w1 && !slaVar.c && slaVar.d) {
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    slaVar.a.i(edit);
                    edit.apply();
                    tla.w1 = slaVar;
                    rt7.e().k(rt7.F4, new Object[0]);
                    rt7.e().k(rt7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, tla.w1.a);
                    return;
                }
            }
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vj8 vj8Var = this.b;
        if (i == rt7.G4) {
            boolean z = tla.a;
            if (kh7.e1().getBoolean("proxy_enabled", false) && tla.w1 != null && tla.V0 && tla.u1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == rt7.F4) {
            pl.r(vj8Var);
            return;
        }
        if (i == rt7.V1 && i2 == nic.t0) {
            boolean z2 = tla.a;
            if (((!kh7.e1().getBoolean("proxy_enabled", false) || tla.w1 == null) && !tla.V0) || tla.u1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                pl.r(vj8Var);
            } else {
                if (this.a) {
                    return;
                }
                pl.f3(vj8Var, ((Integer) d.get(tla.W0)).intValue() * 1000);
            }
        }
    }
}
