// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ida extends lc9 {
    public final /* synthetic */ stb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ ah7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public ida(stb stbVar, List list, ah7 ah7Var, int i, TLRPC.Peer peer) {
        this.c = stbVar;
        this.d = list;
        this.e = ah7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.d.size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        mda mdaVar = (mda) pd9Var.a;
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
        ah7 ah7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = ah7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                mdaVar.b.setText(mhc.r(X1));
                mdaVar.c.setText(qf6.M0(2131742985, null));
                mdaVar.a.setAvatar(X1);
            }
            mra mraVar = mdaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            mraVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = ah7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = mdaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - pl.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                no2 no2Var = new no2(R.drawable.msg_mini_premiumlock, 0);
                no2Var.n = 1;
                no2Var.c(pl.M(14.0f));
                no2Var.a(wtb.C6);
                spannableString.setSpan(no2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                mdaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                mdaVar.b.setText(M0.title);
            }
            mdaVar.c.setText(qf6.G(M0.participants_count, (!oe2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            mdaVar.a.setAvatar(M0);
        }
        mra mraVar2 = mdaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        mraVar2.a(z, false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new mda(viewGroup.getContext(), this.c));
    }
}
