// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class lu0 {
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

    public lu0(int i, long j) {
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
        uie uieVar = new uie();
        int i = this.a;
        uieVar.peer = rd7.w1(i).n1(this.b);
        uieVar.limit = 20;
        int i2 = this.g;
        uieVar.order_by_date = i2 == 3;
        uieVar.order_by_revenue = i2 == 2;
        if (TextUtils.isEmpty(this.j)) {
            uieVar.offset = "";
        } else {
            uieVar.offset = this.j;
        }
        ConnectionsManager.getInstance(i).sendRequest(uieVar, new jg(this, (byte) 7));
    }
}
