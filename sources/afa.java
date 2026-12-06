// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class afa extends be9 {
    public final /* synthetic */ nvb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ qh7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public afa(nvb nvbVar, List list, qh7 qh7Var, int i, TLRPC.Peer peer) {
        this.c = nvbVar;
        this.d = list;
        this.e = qh7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        return this.d.size();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        efa efaVar = (efa) ef9Var.a;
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
        qh7 qh7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = qh7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                efaVar.b.setText(ijc.r(X1));
                efaVar.c.setText(fg6.M0(2131742943, null));
                efaVar.a.setAvatar(X1);
            }
            lta ltaVar = efaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            ltaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = qh7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = efaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - ul.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                ro2 ro2Var = new ro2(R.drawable.msg_mini_premiumlock, 0);
                ro2Var.n = 1;
                ro2Var.c(ul.M(14.0f));
                ro2Var.a(svb.C6);
                spannableString.setSpan(ro2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                efaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                efaVar.b.setText(M0.title);
            }
            efaVar.c.setText(fg6.G(M0.participants_count, (!se2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            efaVar.a.setAvatar(M0);
        }
        lta ltaVar2 = efaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        ltaVar2.a(z, false);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new md9(new efa(viewGroup.getContext(), this.c));
    }
}
