// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pea extends sd9 {
    public final /* synthetic */ hvb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ kh7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public pea(hvb hvbVar, List list, kh7 kh7Var, int i, TLRPC.Peer peer) {
        this.c = hvbVar;
        this.d = list;
        this.e = kh7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        return this.d.size();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        tea teaVar = (tea) ue9Var.a;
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
        kh7 kh7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = kh7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                teaVar.b.setText(bjc.r(X1));
                teaVar.c.setText(ag6.M0(2131742942, null));
                teaVar.a.setAvatar(X1);
            }
            ysa ysaVar = teaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            ysaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = kh7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = teaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - pl.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                no2 no2Var = new no2(R.drawable.msg_mini_premiumlock, 0);
                no2Var.n = 1;
                no2Var.c(pl.M(14.0f));
                no2Var.a(lvb.C6);
                spannableString.setSpan(no2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                teaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                teaVar.b.setText(M0.title);
            }
            teaVar.c.setText(ag6.G(M0.participants_count, (!ne2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            teaVar.a.setAvatar(M0);
        }
        ysa ysaVar2 = teaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        ysaVar2.a(z, false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new dd9(new tea(viewGroup.getContext(), this.c));
    }
}
