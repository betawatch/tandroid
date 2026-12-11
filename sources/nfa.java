// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nfa extends xe9 {
    public final /* synthetic */ ewb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ li7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public nfa(ewb ewbVar, List list, li7 li7Var, int i, TLRPC.Peer peer) {
        this.c = ewbVar;
        this.d = list;
        this.e = li7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        return this.d.size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        rfa rfaVar = (rfa) zf9Var.a;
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
        li7 li7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = li7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                rfaVar.b.setText(rjc.r(X1));
                rfaVar.c.setText(jh6.M0(2131742920, null));
                rfaVar.a.setAvatar(X1);
            }
            bua buaVar = rfaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            buaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = li7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = rfaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - am.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                wo2 wo2Var = new wo2(R.drawable.msg_mini_premiumlock, 0);
                wo2Var.n = 1;
                wo2Var.c(am.M(14.0f));
                wo2Var.a(jwb.C6);
                spannableString.setSpan(wo2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                rfaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                rfaVar.b.setText(M0.title);
            }
            rfaVar.c.setText(jh6.G(M0.participants_count, (!ve2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            rfaVar.a.setAvatar(M0);
        }
        bua buaVar2 = rfaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        buaVar2.a(z, false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new ie9(new rfa(viewGroup.getContext(), this.c));
    }
}
