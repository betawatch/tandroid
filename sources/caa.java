// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class caa implements uv7 {
    public final int a;
    public final tub b;
    public nub c;
    public boolean f;
    public boolean h;
    public boolean r;
    public boolean s;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public int n = -1;

    public caa(int i, long j, nub nubVar) {
        this.a = i;
        this.b = gj7.w1(i).O0(Long.valueOf(j));
        vub P0 = gj7.w1(i).P0(j);
        this.c = nubVar;
        if (P0 == null) {
            if (!this.s) {
                this.s = true;
                yv7.f(i).b(this, yv7.V);
            }
            gj7.w1(i).j3(0, j, false);
        }
    }

    public final void a() {
        if (this.s) {
            this.s = false;
            int i = this.a;
            yv7.f(i).n(this, yv7.V);
            if (this.n >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
                this.n = -1;
            }
            this.f = false;
        }
    }

    public final void b() {
        if (this.f || this.h) {
            return;
        }
        nub nubVar = this.c;
        if ((nubVar instanceof sub) && TextUtils.isEmpty(nubVar.q)) {
            return;
        }
        this.f = true;
        tub tubVar = this.b;
        if (pe2.T(tubVar)) {
            zqd zqdVar = new zqd();
            zqdVar.channel = gj7.k1(tubVar);
            zqdVar.filter = this.c;
            zqdVar.limit = 30;
            byte b = 0;
            zqdVar.offset = this.r ? 0 : this.d.size();
            ConnectionsManager.getInstance(this.a).sendRequestTyped(zqdVar, new lc(b), new xq8(this, (byte) 19));
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V) {
            long j = ((vub) objArr[0]).id;
            tub tubVar = this.b;
            if (j == tubVar.id && !pe2.T(tubVar) && this.f) {
                this.f = false;
                b();
            }
        }
    }
}
