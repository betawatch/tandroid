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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fr2 implements cq2 {
    public final Context a;
    public final iwb b;
    public final m41 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public er2 h;
    public dr2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public de q;
    public int r;
    public final wn6 g = new wn6();
    public final ArrayList j = new ArrayList();

    public fr2(Context context, iwb iwbVar, m41 m41Var, int i, long j) {
        this.a = context;
        this.b = iwbVar;
        this.c = m41Var;
        this.d = i;
        this.e = j;
        this.f = xi7.s1(i).M0(Long.valueOf(j));
        this.o = xi7.s1(i).a4.getLong(j07.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(gi3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(gic gicVar) {
        if (this.m || this.n || gicVar.g3.M0() + 10 <= gicVar.h3.E.size()) {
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
                long n = gi3.n(communityPeerRequest.peer);
                if (!this.g.d(n)) {
                    TLRPC.User X1 = xi7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                    boolean z = !communityPeerRequest.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = eq2.b;
                    sgc L = sgc.L(eq2.class);
                    L.H = new dq2(n, X1, z);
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
        arrayList.add(sgc.p(29));
    }

    public final void d() {
        if (this.m || this.n || !we2.y(27, this.f)) {
            return;
        }
        byte b = 1;
        this.m = true;
        xi7 s1 = xi7.s1(this.d);
        String str = this.k;
        cr2 cr2Var = new cr2(this, b);
        TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
        tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
        tL_communities_getPeerLinkRequests.offset = str;
        tL_communities_getPeerLinkRequests.limit = 100;
        s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new tc((byte) 0), new lg7(s1, cr2Var, b));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        xi7.s1(i).a4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                de M = dk.M(this.a, this.b, kh6.M0(z ? 2131751941 : 2131751893, null), bm.V2(kh6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), kh6.M0(z ? 2131754479 : 2131751562, null), new mjc((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.d(-1)) == null) {
                    return;
                }
                lxb.X(textView, nwb.q7, null);
                return;
            }
            dr2 dr2Var = this.i;
            if (dr2Var != null) {
                dr2Var.run();
            }
            this.i = null;
            de deVar = new de(3, this.b, this.a);
            this.q = deVar;
            deVar.setOnCancelListener(new lt0(this, (byte) 8));
            this.q.r(500L);
            xi7 s1 = xi7.s1(this.d);
            cr2 cr2Var = new cr2(this, b);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new tc((byte) 0), new kz4((Object) s1, j, (Object) cr2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        er2 er2Var = this.h;
        if (er2Var != null) {
            er2Var.b0();
        }
        int i2 = z ? 2131751838 : 2131751837;
        int i3 = this.d;
        SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, i2, gi3.r(i3, j)));
        dr2 dr2Var = this.i;
        if (dr2Var != null) {
            dr2Var.run();
        }
        this.i = new dr2((Object) this, j, z, (byte) 0);
        iwb iwbVar = this.b;
        Context context = this.a;
        d41 d41Var = new d41(iwbVar, context, false);
        TLObject b2 = xi7.s1(i3).b2(j);
        rd0 rd0Var = d41Var.a;
        if (b2 != null) {
            rd0Var.setCount(1);
            rd0Var.b(0, njc.t0, b2);
            i = 1;
        } else {
            i = 0;
        }
        rd0Var.setTranslationX(bm.M(7.0f));
        rd0Var.setScaleX(1.333f);
        rd0Var.setScaleY(1.333f);
        rd0Var.a(false);
        ic6 ic6Var = d41Var.b;
        ic6Var.setSingleLine(false);
        ic6Var.setMaxLines(2);
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setText(V2);
        if (ic6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = bm.M(74 - ((3 - i) * 12));
            if (kh6.a0) {
                ((ViewGroup.MarginLayoutParams) ic6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) ic6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (kh6.a0) {
            rd0Var.setTranslationX(bm.M(32 - ((i - 1) * 12)));
        }
        c41 c41Var = new c41(iwbVar, context, true, true);
        c41Var.e(kh6.M0(2131743473, null));
        c41Var.b = new gu(this, j, (byte) 11);
        c41Var.c = this.i;
        d41Var.setButton(c41Var);
        this.c.b(d41Var, 5000).j();
    }
}
