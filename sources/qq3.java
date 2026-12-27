// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qq3 {
    public final int a;
    public final nq3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public qq3(int i, nq3 nq3Var) {
        this.a = i;
        this.b = nq3Var;
    }

    public final void a() {
        if (this.c || this.e) {
            return;
        }
        this.c = true;
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            pq3 pq3Var = new pq3(this, (byte) 0);
            at7 b0 = at7.b0(i);
            b0.a.b(new p33(this, b0, pq3Var, (byte) 5));
            return;
        }
        jxc jxcVar = new jxc();
        jxcVar.limit = 20;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        jxcVar.offset = str;
        ConnectionsManager.getInstance(i).sendRequest(jxcVar, new sg(this, (byte) 18));
    }
}
