// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
            cm7 a0 = cm7.a0(i);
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
