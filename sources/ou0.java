// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ou0 {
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

    public ou0(int i, long j) {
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
        mie mieVar = new mie();
        int i = this.a;
        mieVar.peer = gg7.w1(i).n1(this.b);
        mieVar.limit = 20;
        int i2 = this.g;
        mieVar.order_by_date = i2 == 3;
        mieVar.order_by_revenue = i2 == 2;
        if (TextUtils.isEmpty(this.j)) {
            mieVar.offset = "";
        } else {
            mieVar.offset = this.j;
        }
        ConnectionsManager.getInstance(i).sendRequest(mieVar, new hg(this, (byte) 7));
    }
}
