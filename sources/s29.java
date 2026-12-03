// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s29 implements as7 {
    public static final s29 c;
    public static final List d;
    public boolean a;
    public rj8 b;

    static {
        s29 s29Var = new s29();
        s29Var.b = new rj8(s29Var, (byte) 23);
        c = s29Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (mka.V0) {
            ArrayList arrayList = new ArrayList(mka.u1);
            Collections.sort(arrayList, new pq7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                lka lkaVar = (lka) obj;
                if (lkaVar != mka.w1 && !lkaVar.c && lkaVar.d) {
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    lkaVar.a.i(edit);
                    edit.apply();
                    mka.w1 = lkaVar;
                    es7.e().k(es7.D4, new Object[0]);
                    es7.e().k(es7.F4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, mka.w1.a);
                    return;
                }
            }
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rj8 rj8Var = this.b;
        if (i == es7.E4) {
            boolean z = mka.a;
            if (zg7.e1().getBoolean("proxy_enabled", false) && mka.w1 != null && mka.V0 && mka.u1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == es7.D4) {
            ol.r(rj8Var);
            return;
        }
        if (i == es7.T1 && i2 == ygc.t0) {
            boolean z2 = mka.a;
            if (((!zg7.e1().getBoolean("proxy_enabled", false) || mka.w1 == null) && !mka.V0) || mka.u1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                ol.r(rj8Var);
            } else {
                if (this.a) {
                    return;
                }
                ol.e3(rj8Var, ((Integer) d.get(mka.W0)).intValue() * 1000);
            }
        }
    }
}
