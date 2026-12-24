// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_payments_getSuggestedStarRefBots;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class nu0 {
    public final int a;
    public final long b;
    public int c;
    public boolean d;
    public long f;
    public boolean h;
    public boolean i;
    public String j;
    public final ArrayList e = new ArrayList();
    public int g = 1;

    public nu0(int i, long j) {
        this.h = false;
        this.i = false;
        this.j = null;
        this.a = i;
        this.b = j;
        if (System.currentTimeMillis() - this.f > 900000) {
            this.c = 0;
            this.d = false;
            this.i = false;
            this.f = 0L;
            this.j = null;
            this.h = false;
            a();
        }
    }

    public final void a() {
        if (this.h || this.i || this.d) {
            return;
        }
        this.f = System.currentTimeMillis();
        this.h = true;
        TLMethod_payments_getSuggestedStarRefBots tLMethod_payments_getSuggestedStarRefBots = new TLMethod_payments_getSuggestedStarRefBots();
        int i = this.a;
        tLMethod_payments_getSuggestedStarRefBots.peer = pk7.u1(i).l1(this.b);
        tLMethod_payments_getSuggestedStarRefBots.limit = 20;
        int i2 = this.g;
        tLMethod_payments_getSuggestedStarRefBots.order_by_date = i2 == 3;
        tLMethod_payments_getSuggestedStarRefBots.order_by_revenue = i2 == 2;
        if (TextUtils.isEmpty(this.j)) {
            tLMethod_payments_getSuggestedStarRefBots.offset = "";
        } else {
            tLMethod_payments_getSuggestedStarRefBots.offset = this.j;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getSuggestedStarRefBots, new tf(this, (byte) 7));
    }
}
