// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class k69 implements kv7 {
    public static final k69 c;
    public static final List d;
    public boolean a;
    public f49 b;

    static {
        k69 k69Var = new k69();
        k69Var.b = new f49(k69Var, (byte) 3);
        c = k69Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (doa.W0) {
            ArrayList arrayList = new ArrayList(doa.v1);
            Collections.sort(arrayList, new ks7((byte) 14));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                coa coaVar = (coa) obj;
                if (coaVar != doa.x1 && !coaVar.c && coaVar.d) {
                    SharedPreferences.Editor edit = ij7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    coaVar.a.i(edit);
                    edit.apply();
                    doa.x1 = coaVar;
                    ov7.e().k(ov7.F4, new Object[0]);
                    ov7.e().k(ov7.H4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, doa.x1.a);
                    return;
                }
            }
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f49 f49Var = this.b;
        if (i == ov7.G4) {
            boolean z = doa.a;
            if (ij7.e1().getBoolean("proxy_enabled", false) && doa.x1 != null && doa.W0 && doa.v1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == ov7.F4) {
            bm.r(f49Var);
            return;
        }
        if (i == ov7.V1 && i2 == wkc.t0) {
            boolean z2 = doa.a;
            if (((!ij7.e1().getBoolean("proxy_enabled", false) || doa.x1 == null) && !doa.W0) || doa.v1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                bm.r(f49Var);
            } else {
                if (this.a) {
                    return;
                }
                bm.g3(f49Var, ((Integer) d.get(doa.X0)).intValue() * 1000);
            }
        }
    }
}
