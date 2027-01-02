// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l1a implements fq7 {
    public final int a;
    public final jlb b;
    public dlb c;
    public boolean f;
    public boolean h;
    public boolean r;
    public boolean s;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public int n = -1;

    public l1a(int i, long j, dlb dlbVar) {
        this.a = i;
        this.b = rd7.w1(i).O0(Long.valueOf(j));
        nlb P0 = rd7.w1(i).P0(j);
        this.c = dlbVar;
        if (P0 == null) {
            if (!this.s) {
                this.s = true;
                jq7.f(i).b(this, jq7.V);
            }
            rd7.w1(i).h3(0, j, false);
        }
    }

    public final void a() {
        if (this.s) {
            this.s = false;
            int i = this.a;
            jq7.f(i).n(this, jq7.V);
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
        dlb dlbVar = this.c;
        if ((dlbVar instanceof ilb) && TextUtils.isEmpty(dlbVar.q)) {
            return;
        }
        this.f = true;
        jlb jlbVar = this.b;
        if (lc2.T(jlbVar)) {
            b3e b3eVar = new b3e();
            b3eVar.channel = rd7.k1(jlbVar);
            b3eVar.filter = this.c;
            b3eVar.limit = 30;
            byte b = 0;
            b3eVar.offset = this.r ? 0 : this.d.size();
            ConnectionsManager.getInstance(this.a).sendRequestTyped(b3eVar, new mc(b), new uk8(this, (byte) 19));
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V) {
            long j = ((nlb) objArr[0]).id;
            jlb jlbVar = this.b;
            if (j == jlbVar.id && !lc2.T(jlbVar) && this.f) {
                this.f = false;
                b();
            }
        }
    }
}
