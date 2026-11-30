// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pba extends qa9 {
    public final /* synthetic */ trb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ ef7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public pba(trb trbVar, List list, ef7 ef7Var, int i, TLRPC.Peer peer) {
        this.c = trbVar;
        this.d = list;
        this.e = ef7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        return this.d.size();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        tba tbaVar = (tba) ub9Var.a;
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
        ef7 ef7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = ef7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                tbaVar.b.setText(jfc.r(X1));
                tbaVar.c.setText(xd6.M0(2131742993, null));
                tbaVar.a.setAvatar(X1);
            }
            ppa ppaVar = tbaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            ppaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = ef7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = tbaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - hl.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                gn2 gn2Var = new gn2(R.drawable.msg_mini_premiumlock, 0);
                gn2Var.n = 1;
                gn2Var.c(hl.M(14.0f));
                gn2Var.a(xrb.C6);
                spannableString.setSpan(gn2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                tbaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                tbaVar.b.setText(M0.title);
            }
            tbaVar.c.setText(xd6.G(M0.participants_count, (!gd2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            tbaVar.a.setAvatar(M0);
        }
        ppa ppaVar2 = tbaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        ppaVar2.a(z, false);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ba9(new tba(viewGroup.getContext(), this.c));
    }
}
