// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class af9 implements f38 {
    public static final af9 c;
    public static final List d;
    public boolean a;
    public h99 b;

    static {
        af9 af9Var = new af9();
        af9Var.b = new h99(af9Var, (byte) 9);
        c = af9Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (yxa.W0) {
            ArrayList arrayList = new ArrayList(yxa.v1);
            Collections.sort(arrayList, new wv7((byte) 17));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xxa xxaVar = (xxa) obj;
                if (xxaVar != yxa.x1 && !xxaVar.c && xxaVar.d) {
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    xxaVar.a.i(edit);
                    edit.apply();
                    yxa.x1 = xxaVar;
                    j38.e().k(j38.J4, new Object[0]);
                    j38.e().k(j38.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, yxa.x1.a);
                    return;
                }
            }
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h99 h99Var = this.b;
        if (i == j38.K4) {
            boolean z = yxa.a;
            if (pq7.f1().getBoolean("proxy_enabled", false) && yxa.x1 != null && yxa.W0 && yxa.v1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == j38.J4) {
            cn.r(h99Var);
            return;
        }
        if (i == j38.V1 && i2 == hwc.w0) {
            boolean z2 = yxa.a;
            if (((!pq7.f1().getBoolean("proxy_enabled", false) || yxa.x1 == null) && !yxa.W0) || yxa.v1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                cn.r(h99Var);
            } else {
                if (this.a) {
                    return;
                }
                cn.h3(h99Var, ((Integer) d.get(yxa.X0)).intValue() * 1000);
            }
        }
    }
}
