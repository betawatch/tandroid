// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pq3 {
    public final int a;
    public final mq3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public pq3(int i, mq3 mq3Var) {
        this.a = i;
        this.b = mq3Var;
    }

    public final void a() {
        if (this.c || this.e) {
            return;
        }
        this.c = true;
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            oq3 oq3Var = new oq3(this, (byte) 0);
            ms7 b0 = ms7.b0(i);
            b0.a.b(new o33(this, b0, oq3Var, (byte) 5));
            return;
        }
        bwc bwcVar = new bwc();
        bwcVar.limit = 20;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        bwcVar.offset = str;
        ConnectionsManager.getInstance(i).sendRequest(bwcVar, new sg(this, (byte) 18));
    }
}
