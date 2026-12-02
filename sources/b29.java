// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b29 implements kr7 {
    public static final b29 c;
    public static final List d;
    public boolean a;
    public bj8 b;

    static {
        b29 b29Var = new b29();
        b29Var.b = new bj8(b29Var, (byte) 24);
        c = b29Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (wja.W0) {
            ArrayList arrayList = new ArrayList(wja.v1);
            Collections.sort(arrayList, new zp7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vja vjaVar = (vja) obj;
                if (vjaVar != wja.x1 && !vjaVar.c && vjaVar.d) {
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    vjaVar.a.i(edit);
                    edit.apply();
                    wja.x1 = vjaVar;
                    or7.e().k(or7.D4, new Object[0]);
                    or7.e().k(or7.F4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, wja.x1.a);
                    return;
                }
            }
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bj8 bj8Var = this.b;
        if (i == or7.E4) {
            boolean z = wja.a;
            if (fg7.e1().getBoolean("proxy_enabled", false) && wja.x1 != null && wja.W0 && wja.v1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == or7.D4) {
            gl.r(bj8Var);
            return;
        }
        if (i == or7.T1 && i2 == dgc.t0) {
            boolean z2 = wja.a;
            if (((!fg7.e1().getBoolean("proxy_enabled", false) || wja.x1 == null) && !wja.W0) || wja.v1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                gl.r(bj8Var);
            } else {
                if (this.a) {
                    return;
                }
                gl.e3(bj8Var, ((Integer) d.get(wja.X0)).intValue() * 1000);
            }
        }
    }
}
