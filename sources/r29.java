// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r29 implements zr7 {
    public static final r29 c;
    public static final List d;
    public boolean a;
    public qj8 b;

    static {
        r29 r29Var = new r29();
        r29Var.b = new qj8(r29Var, (byte) 23);
        c = r29Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (lka.V0) {
            ArrayList arrayList = new ArrayList(lka.u1);
            Collections.sort(arrayList, new oq7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                kka kkaVar = (kka) obj;
                if (kkaVar != lka.w1 && !kkaVar.c && kkaVar.d) {
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    kkaVar.a.i(edit);
                    edit.apply();
                    lka.w1 = kkaVar;
                    ds7.e().k(ds7.D4, new Object[0]);
                    ds7.e().k(ds7.F4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, lka.w1.a);
                    return;
                }
            }
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qj8 qj8Var = this.b;
        if (i == ds7.E4) {
            boolean z = lka.a;
            if (yg7.e1().getBoolean("proxy_enabled", false) && lka.w1 != null && lka.V0 && lka.u1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == ds7.D4) {
            ol.r(qj8Var);
            return;
        }
        if (i == ds7.T1 && i2 == xgc.t0) {
            boolean z2 = lka.a;
            if (((!yg7.e1().getBoolean("proxy_enabled", false) || lka.w1 == null) && !lka.V0) || lka.u1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                ol.r(qj8Var);
            } else {
                if (this.a) {
                    return;
                }
                ol.e3(qj8Var, ((Integer) d.get(lka.W0)).intValue() * 1000);
            }
        }
    }
}
