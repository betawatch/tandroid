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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qr2 implements nq2 {
    public final Context a;
    public final rxb b;
    public final m41 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public pr2 h;
    public or2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public de q;
    public int r;
    public final ro6 g = new ro6();
    public final ArrayList j = new ArrayList();

    public qr2(Context context, rxb rxbVar, m41 m41Var, int i, long j) {
        this.a = context;
        this.b = rxbVar;
        this.c = m41Var;
        this.d = i;
        this.e = j;
        this.f = ij7.s1(i).M0(Long.valueOf(j));
        this.o = ij7.s1(i).a4.getLong(a37.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(ri3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(pjc pjcVar) {
        if (this.m || this.n || pjcVar.g3.M0() + 10 <= pjcVar.h3.E.size()) {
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
                long n = ri3.n(communityPeerRequest.peer);
                if (!this.g.d(n)) {
                    TLRPC.User X1 = ij7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                    boolean z = !communityPeerRequest.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = pq2.b;
                    zhc M = zhc.M(pq2.class);
                    M.H = new oq2(n, X1, z);
                    M.I = this;
                    M.j = !z2;
                    arrayList.add(M);
                }
                i++;
            }
        }
        if (this.n) {
            return;
        }
        arrayList.add(zhc.p(29));
    }

    public final void d() {
        if (this.m || this.n || !bf2.y(27, this.f)) {
            return;
        }
        this.m = true;
        ij7 s1 = ij7.s1(this.d);
        String str = this.k;
        nr2 nr2Var = new nr2(this, (byte) 1);
        TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
        tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
        tL_communities_getPeerLinkRequests.offset = str;
        tL_communities_getPeerLinkRequests.limit = 100;
        s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new tc((byte) 0), new yg7(s1, nr2Var, (byte) 0));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        ij7.s1(i).a4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                de M = dk.M(this.a, this.b, fi6.M0(z ? 2131751942 : 2131751894, null), bm.V2(fi6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), fi6.M0(z ? 2131754479 : 2131751563, null), new vkc((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.d(-1)) == null) {
                    return;
                }
                xyb.X(textView, vxb.k7, null);
                return;
            }
            or2 or2Var = this.i;
            if (or2Var != null) {
                or2Var.run();
            }
            this.i = null;
            de deVar = new de(3, this.b, this.a);
            this.q = deVar;
            deVar.setOnCancelListener(new lt0(this, (byte) 8));
            this.q.r(500L);
            ij7 s1 = ij7.s1(this.d);
            nr2 nr2Var = new nr2(this, b);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new tc((byte) 0), new wz4((Object) s1, j, (Object) nr2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        pr2 pr2Var = this.h;
        if (pr2Var != null) {
            pr2Var.Y0();
        }
        int i2 = z ? 2131751839 : 2131751838;
        int i3 = this.d;
        SpannableStringBuilder V2 = bm.V2(fi6.a0(null, null, i2, ri3.r(i3, j)));
        or2 or2Var = this.i;
        if (or2Var != null) {
            or2Var.run();
        }
        this.i = new or2((Object) this, j, z, (byte) 0);
        rxb rxbVar = this.b;
        Context context = this.a;
        d41 d41Var = new d41(rxbVar, context, false);
        TLObject b2 = ij7.s1(i3).b2(j);
        sd0 sd0Var = d41Var.a;
        if (b2 != null) {
            sd0Var.setCount(1);
            sd0Var.b(0, wkc.t0, b2);
            i = 1;
        } else {
            i = 0;
        }
        sd0Var.setTranslationX(bm.M(7.0f));
        sd0Var.setScaleX(1.333f);
        sd0Var.setScaleY(1.333f);
        sd0Var.a(false);
        dd6 dd6Var = d41Var.b;
        dd6Var.setSingleLine(false);
        dd6Var.setMaxLines(2);
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setText(V2);
        if (dd6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = bm.M(74 - ((3 - i) * 12));
            if (fi6.a0) {
                ((ViewGroup.MarginLayoutParams) dd6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) dd6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (fi6.a0) {
            sd0Var.setTranslationX(bm.M(32 - ((i - 1) * 12)));
        }
        c41 c41Var = new c41(rxbVar, context, true, true);
        c41Var.e(fi6.M0(2131743443, null));
        c41Var.b = new hu(this, j, (byte) 11);
        c41Var.c = this.i;
        d41Var.setButton(c41Var);
        this.c.b(d41Var, 5000).j();
    }
}
