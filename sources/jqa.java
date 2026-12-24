// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jqa extends to9 {
    public final /* synthetic */ h8c c;
    public final /* synthetic */ List d;
    public final /* synthetic */ pq7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public jqa(h8c h8cVar, List list, pq7 pq7Var, int i, TLRPC.Peer peer) {
        this.c = h8cVar;
        this.d = list;
        this.e = pq7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.d.size();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        nqa nqaVar = (nqa) vp9Var.a;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) this.d.get(i);
        TLRPC.Peer peer = tL_sendAsPeer.peer;
        long j = peer.channel_id;
        long j2 = j != 0 ? -j : 0L;
        if (j2 == 0) {
            long j3 = peer.user_id;
            if (j3 != 0) {
                j2 = j3;
            }
        }
        TLRPC.Peer peer2 = this.h;
        boolean z = true;
        pq7 pq7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User a2 = pq7Var.a2(Long.valueOf(j2));
            if (a2 != null) {
                nqaVar.b.setText(uwc.r(a2));
                nqaVar.c.setText(xo6.M0(2131742791, null));
                nqaVar.a.setAvatar(a2);
            }
            g5b g5bVar = nqaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            g5bVar.a(z, false);
            return;
        }
        TLRPC.Chat N0 = pq7Var.N0(Long.valueOf(-j2));
        if (N0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = N0.title;
                TextView textView = nqaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - cn.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                pr2 pr2Var = new pr2(R.drawable.msg_mini_premiumlock, 0);
                pr2Var.n = 1;
                pr2Var.c(cn.M(14.0f));
                pr2Var.a(l8c.w6);
                spannableString.setSpan(pr2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                nqaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                nqaVar.b.setText(N0.title);
            }
            nqaVar.c.setText(xo6.G(N0.participants_count, (!hh2.T(N0) || N0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            nqaVar.a.setAvatar(N0);
        }
        g5b g5bVar2 = nqaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        g5bVar2.a(z, false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new eo9(new nqa(viewGroup.getContext(), this.c));
    }
}
