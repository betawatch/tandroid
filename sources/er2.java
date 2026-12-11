// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class er2 implements bq2 {
    public final Context a;
    public final ewb b;
    public final m41 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public dr2 h;
    public cr2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public ce q;
    public int r;
    public final vn6 g = new vn6();
    public final ArrayList j = new ArrayList();

    public er2(Context context, ewb ewbVar, m41 m41Var, int i, long j) {
        this.a = context;
        this.b = ewbVar;
        this.c = m41Var;
        this.d = i;
        this.e = j;
        this.f = li7.s1(i).M0(Long.valueOf(j));
        this.o = li7.s1(i).a4.getLong(xz6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(fi3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(whc whcVar) {
        if (this.m || this.n || whcVar.g3.M0() + 10 <= whcVar.h3.E.size()) {
            return;
        }
        d();
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.j;
        if (arrayList2.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TL_communities.CommunityPeerRequest communityPeerRequest = (TL_communities.CommunityPeerRequest) arrayList2.get(i);
                long n = fi3.n(communityPeerRequest.peer);
                if (!this.g.d(n)) {
                    TLRPC.User X1 = li7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                    boolean z = !communityPeerRequest.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = dq2.b;
                    ggc L = ggc.L(dq2.class);
                    L.H = new cq2(n, X1, z);
                    L.I = this;
                    L.j = !z2;
                    arrayList.add(L);
                }
                i++;
            }
        }
        if (this.n) {
            return;
        }
        arrayList.add(ggc.p(29));
    }

    public final void d() {
        if (this.m || this.n || !ve2.y(27, this.f)) {
            return;
        }
        byte b = 1;
        this.m = true;
        li7 s1 = li7.s1(this.d);
        String str = this.k;
        br2 br2Var = new br2(this, b);
        TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
        tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
        tL_communities_getPeerLinkRequests.offset = str;
        tL_communities_getPeerLinkRequests.limit = 100;
        s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new sc((byte) 0), new yf7(s1, br2Var, b));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        li7.s1(i).a4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                ce M = ck.M(this.a, this.b, jh6.M0(z ? 2131751942 : 2131751894, null), am.V2(jh6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), jh6.M0(z ? 2131754479 : 2131751563, null), new cjc((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.d(-1)) == null) {
                    return;
                }
                hxb.X(textView, jwb.q7, null);
                return;
            }
            cr2 cr2Var = this.i;
            if (cr2Var != null) {
                cr2Var.run();
            }
            this.i = null;
            ce ceVar = new ce(3, this.b, this.a);
            this.q = ceVar;
            ceVar.setOnCancelListener(new lt0(this, (byte) 8));
            this.q.r(500L);
            li7 s1 = li7.s1(this.d);
            br2 br2Var = new br2(this, b);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new sc(b), new iz4((Object) s1, j, (Object) br2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        dr2 dr2Var = this.h;
        if (dr2Var != null) {
            dr2Var.Z();
        }
        int i2 = z ? 2131751839 : 2131751838;
        int i3 = this.d;
        SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, i2, fi3.r(i3, j)));
        cr2 cr2Var = this.i;
        if (cr2Var != null) {
            cr2Var.run();
        }
        this.i = new cr2((Object) this, j, z, (byte) 0);
        ewb ewbVar = this.b;
        Context context = this.a;
        d41 d41Var = new d41(ewbVar, context, false);
        TLObject b2 = li7.s1(i3).b2(j);
        rd0 rd0Var = d41Var.a;
        if (b2 != null) {
            rd0Var.setCount(1);
            rd0Var.b(0, djc.t0, b2);
            i = 1;
        } else {
            i = 0;
        }
        rd0Var.setTranslationX(am.M(7.0f));
        rd0Var.setScaleX(1.333f);
        rd0Var.setScaleY(1.333f);
        rd0Var.a(false);
        hc6 hc6Var = d41Var.b;
        hc6Var.setSingleLine(false);
        hc6Var.setMaxLines(2);
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setText(V2);
        if (hc6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = am.M(74 - ((3 - i) * 12));
            if (jh6.a0) {
                ((ViewGroup.MarginLayoutParams) hc6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) hc6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (jh6.a0) {
            rd0Var.setTranslationX(am.M(32 - ((i - 1) * 12)));
        }
        c41 c41Var = new c41(ewbVar, context, true, true);
        c41Var.e(jh6.M0(2131743459, null));
        c41Var.b = new gu(this, j, (byte) 11);
        c41Var.c = this.i;
        d41Var.setButton(c41Var);
        this.c.b(d41Var, 5000).j();
    }
}
