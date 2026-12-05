// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class im3 {
    public final int a;
    public final em3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public im3(int i, em3 em3Var) {
        this.a = i;
        this.b = em3Var;
    }

    public final void a() {
        if (this.c || this.e) {
            return;
        }
        this.c = true;
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            hm3 hm3Var = new hm3(this, (byte) 0);
            ak7 a0 = ak7.a0(i);
            a0.a.b(new dx2(this, a0, hm3Var, (byte) 6));
            return;
        }
        TL_bots.getPopularAppBots getpopularappbots = new TL_bots.getPopularAppBots();
        getpopularappbots.limit = 20;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        getpopularappbots.offset = str;
        ConnectionsManager.getInstance(i).sendRequest(getpopularappbots, new gf(this, (byte) 18));
    }
}
