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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pp2 implements mo2 {
    public final Context a;
    public final trb b;
    public final e31 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public op2 h;
    public np2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public id q;
    public int r;
    public final ik6 g = new ik6();
    public final ArrayList j = new ArrayList();

    public pp2(Context context, trb trbVar, e31 e31Var, int i, long j) {
        this.a = context;
        this.b = trbVar;
        this.c = e31Var;
        this.d = i;
        this.e = j;
        this.f = ef7.s1(i).M0(Long.valueOf(j));
        this.o = ef7.s1(i).Y3.getLong(uv6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(ig3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(odc odcVar) {
        if (this.m || this.n || odcVar.f3.M0() + 10 <= odcVar.g3.E.size()) {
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
                long n = ig3.n(communityPeerRequest.peer);
                if (!this.g.d(n)) {
                    TLRPC.User X1 = ef7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                    boolean z = !communityPeerRequest.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = oo2.b;
                    acc K = acc.K(oo2.class);
                    K.H = new no2(n, X1, z);
                    K.I = this;
                    K.j = !z2;
                    arrayList.add(K);
                }
                i++;
            }
        }
        if (this.n) {
            return;
        }
        arrayList.add(acc.p(29));
    }

    public final void d() {
        if (this.m || this.n || !gd2.y(27, this.f)) {
            return;
        }
        byte b = 1;
        this.m = true;
        ef7 s1 = ef7.s1(this.d);
        String str = this.k;
        mp2 mp2Var = new mp2(this, b);
        TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
        tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
        tL_communities_getPeerLinkRequests.offset = str;
        tL_communities_getPeerLinkRequests.limit = 100;
        s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new ic((byte) 0), new sc7(s1, mp2Var, b));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        ef7.s1(i).Y3.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                id M = jj.M(this.a, this.b, xd6.M0(z ? 2131751940 : 2131751892, null), hl.T2(xd6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), xd6.M0(z ? 2131754479 : 2131751561, null), new vec((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.c(-1)) == null) {
                    return;
                }
                vsb.X(textView, xrb.q7, null);
                return;
            }
            np2 np2Var = this.i;
            if (np2Var != null) {
                np2Var.run();
            }
            this.i = null;
            id idVar = new id(3, this.b, this.a);
            this.q = idVar;
            idVar.setOnCancelListener(new cs0(this, (byte) 7));
            this.q.q(500L);
            ef7 s1 = ef7.s1(this.d);
            mp2 mp2Var = new mp2(this, b);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new ic(b), new ax4((Object) s1, j, (Object) mp2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        op2 op2Var = this.h;
        if (op2Var != null) {
            op2Var.V();
        }
        int i2 = z ? 2131751837 : 2131751836;
        int i3 = this.d;
        SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, i2, ig3.r(i3, j)));
        np2 np2Var = this.i;
        if (np2Var != null) {
            np2Var.run();
        }
        this.i = new np2((Object) this, j, z, (byte) 0);
        trb trbVar = this.b;
        Context context = this.a;
        v21 v21Var = new v21(trbVar, context, false);
        TLObject b2 = ef7.s1(i3).b2(j);
        jc0 jc0Var = v21Var.a;
        if (b2 != null) {
            jc0Var.setCount(1);
            jc0Var.b(0, wec.t0, b2);
            i = 1;
        } else {
            i = 0;
        }
        jc0Var.setTranslationX(hl.M(7.0f));
        jc0Var.setScaleX(1.333f);
        jc0Var.setScaleY(1.333f);
        jc0Var.a(false);
        v86 v86Var = v21Var.b;
        v86Var.setSingleLine(false);
        v86Var.setMaxLines(2);
        v86Var.setTextSize(1, 14.0f);
        v86Var.setText(T2);
        if (v86Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = hl.M(74 - ((3 - i) * 12));
            if (xd6.a0) {
                ((ViewGroup.MarginLayoutParams) v86Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) v86Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (xd6.a0) {
            jc0Var.setTranslationX(hl.M(32 - ((i - 1) * 12)));
        }
        u21 u21Var = new u21(trbVar, context, true, true);
        u21Var.e(xd6.M0(2131743532, null));
        u21Var.b = new jt((Object) this, j, (byte) 11);
        u21Var.c = this.i;
        v21Var.setButton(u21Var);
        this.c.b(v21Var, 5000).j();
    }
}
