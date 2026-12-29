// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rn3 {
    public final int a;
    public final on3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public rn3(int i, on3 on3Var) {
        this.a = i;
        this.b = on3Var;
    }

    public final void a() {
        if (this.c || this.e) {
            return;
        }
        this.c = true;
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            qn3 qn3Var = new qn3(this, (byte) 0);
            cn7 c0 = cn7.c0(i);
            c0.a.b(new ex2(this, c0, qn3Var, (byte) 6));
            return;
        }
        hsd hsdVar = new hsd();
        hsdVar.limit = 20;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        hsdVar.offset = str;
        ConnectionsManager.getInstance(i).sendRequest(hsdVar, new fg(this, (byte) 18));
    }
}
