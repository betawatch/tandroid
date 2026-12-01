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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class iq2 implements fp2 {
    public final Context a;
    public final atb b;
    public final p31 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public hq2 h;
    public gq2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public hd q;
    public int r;
    public final fl6 g = new fl6();
    public final ArrayList j = new ArrayList();

    public iq2(Context context, atb atbVar, p31 p31Var, int i, long j) {
        this.a = context;
        this.b = atbVar;
        this.c = p31Var;
        this.d = i;
        this.e = j;
        this.f = fg7.s1(i).M0(Long.valueOf(j));
        this.o = fg7.s1(i).Y3.getLong(rw6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(bh3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(vec vecVar) {
        if (this.m || this.n || vecVar.f3.M0() + 10 <= vecVar.g3.E.size()) {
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
                long n = bh3.n(communityPeerRequest.peer);
                if (!this.g.d(n)) {
                    TLRPC.User X1 = fg7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                    boolean z = !communityPeerRequest.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = hp2.b;
                    hdc L = hdc.L(hp2.class);
                    L.H = new gp2(n, X1, z);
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
        arrayList.add(hdc.p(29));
    }

    public final void d() {
        if (this.m || this.n || !ae2.y(27, this.f)) {
            return;
        }
        byte b = 1;
        this.m = true;
        fg7 s1 = fg7.s1(this.d);
        String str = this.k;
        fq2 fq2Var = new fq2(this, b);
        TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
        tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
        tL_communities_getPeerLinkRequests.offset = str;
        tL_communities_getPeerLinkRequests.limit = 100;
        s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new hc((byte) 0), new td7(s1, fq2Var, b));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        fg7.s1(i).Y3.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                hd M = ij.M(this.a, this.b, ue6.M0(z ? 2131751940 : 2131751892, null), gl.T2(ue6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), ue6.M0(z ? 2131754479 : 2131751561, null), new cgc((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.c(-1)) == null) {
                    return;
                }
                cub.X(textView, etb.q7, null);
                return;
            }
            gq2 gq2Var = this.i;
            if (gq2Var != null) {
                gq2Var.run();
            }
            this.i = null;
            hd hdVar = new hd(3, this.b, this.a);
            this.q = hdVar;
            hdVar.setOnCancelListener(new os0(this, (byte) 8));
            this.q.q(500L);
            fg7 s1 = fg7.s1(this.d);
            fq2 fq2Var = new fq2(this, b);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new hc((byte) 0), new wx4((Object) s1, j, (Object) fq2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        hq2 hq2Var = this.h;
        if (hq2Var != null) {
            hq2Var.e();
        }
        int i2 = z ? 2131751837 : 2131751836;
        int i3 = this.d;
        SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, i2, bh3.r(i3, j)));
        gq2 gq2Var = this.i;
        if (gq2Var != null) {
            gq2Var.run();
        }
        this.i = new gq2((Object) this, j, z, (byte) 0);
        atb atbVar = this.b;
        Context context = this.a;
        g31 g31Var = new g31(atbVar, context, false);
        TLObject b2 = fg7.s1(i3).b2(j);
        tc0 tc0Var = g31Var.a;
        if (b2 != null) {
            tc0Var.setCount(1);
            tc0Var.b(0, dgc.t0, b2);
            i = 1;
        } else {
            i = 0;
        }
        tc0Var.setTranslationX(gl.M(7.0f));
        tc0Var.setScaleX(1.333f);
        tc0Var.setScaleY(1.333f);
        tc0Var.a(false);
        t96 t96Var = g31Var.b;
        t96Var.setSingleLine(false);
        t96Var.setMaxLines(2);
        t96Var.setTextSize(1, 14.0f);
        t96Var.setText(T2);
        if (t96Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = gl.M(74 - ((3 - i) * 12));
            if (ue6.a0) {
                ((ViewGroup.MarginLayoutParams) t96Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) t96Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (ue6.a0) {
            tc0Var.setTranslationX(gl.M(32 - ((i - 1) * 12)));
        }
        f31 f31Var = new f31(atbVar, context, true, true);
        f31Var.e(ue6.M0(2131743530, null));
        f31Var.b = new ht((Object) this, j, (byte) 11);
        f31Var.c = this.i;
        g31Var.setButton(f31Var);
        this.c.b(g31Var, 5000).j();
    }
}
