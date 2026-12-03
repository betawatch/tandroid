// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hda extends kc9 {
    public final /* synthetic */ rtb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ yg7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public hda(rtb rtbVar, List list, yg7 yg7Var, int i, TLRPC.Peer peer) {
        this.c = rtbVar;
        this.d = list;
        this.e = yg7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        return this.d.size();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        lda ldaVar = (lda) od9Var.a;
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
        yg7 yg7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = yg7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                ldaVar.b.setText(lhc.r(X1));
                ldaVar.c.setText(of6.M0(2131742987, null));
                ldaVar.a.setAvatar(X1);
            }
            lra lraVar = ldaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            lraVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = yg7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = ldaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - ol.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                mo2 mo2Var = new mo2(R.drawable.msg_mini_premiumlock, 0);
                mo2Var.n = 1;
                mo2Var.c(ol.M(14.0f));
                mo2Var.a(wtb.C6);
                spannableString.setSpan(mo2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                ldaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                ldaVar.b.setText(M0.title);
            }
            ldaVar.c.setText(of6.G(M0.participants_count, (!ne2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            ldaVar.a.setAvatar(M0);
        }
        lra lraVar2 = ldaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        lraVar2.a(z, false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        return new vb9(new lda(viewGroup.getContext(), this.c));
    }
}
