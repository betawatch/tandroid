// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class en3 {
    public final int a;
    public final an3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public en3(int i, an3 an3Var) {
        this.a = i;
        this.b = an3Var;
    }

    public final void a() {
        if (this.c || this.e) {
            return;
        }
        this.c = true;
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            dn3 dn3Var = new dn3(this, (byte) 0);
            zl7 a0 = zl7.a0(i);
            a0.a.b(new g33(this, a0, dn3Var, (byte) 4));
            return;
        }
        TL_bots.getPopularAppBots getpopularappbots = new TL_bots.getPopularAppBots();
        getpopularappbots.limit = 20;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        getpopularappbots.offset = str;
        ConnectionsManager.getInstance(i).sendRequest(getpopularappbots, new tf(this, (byte) 18));
    }
}
