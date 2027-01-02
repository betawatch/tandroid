// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uk3 {
    public final int a;
    public final rk3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public uk3(int i, rk3 rk3Var) {
        this.a = i;
        this.b = rk3Var;
    }

    public final void a() {
        if (this.c || this.e) {
            return;
        }
        this.c = true;
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            tk3 tk3Var = new tk3(this, (byte) 0);
            hg7 c0 = hg7.c0(i);
            c0.a.b(new qu2(this, c0, tk3Var, (byte) 6));
            return;
        }
        o1e o1eVar = new o1e();
        o1eVar.limit = 20;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        o1eVar.offset = str;
        ConnectionsManager.getInstance(i).sendRequest(o1eVar, new jg(this, (byte) 18));
    }
}
