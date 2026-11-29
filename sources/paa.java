// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class paa extends t99 {
    public final /* synthetic */ wqb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ ye7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public paa(wqb wqbVar, List list, ye7 ye7Var, int i, TLRPC.Peer peer) {
        this.c = wqbVar;
        this.d = list;
        this.e = ye7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        return this.d.size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        taa taaVar = (taa) xa9Var.a;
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
        ye7 ye7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User Y1 = ye7Var.Y1(Long.valueOf(j2));
            if (Y1 != null) {
                taaVar.b.setText(nec.r(Y1));
                taaVar.c.setText(nd6.M0(2131742969, null));
                taaVar.a.setAvatar(Y1);
            }
            qoa qoaVar = taaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            qoaVar.a(z, false);
            return;
        }
        TLRPC.Chat N0 = ye7Var.N0(Long.valueOf(-j2));
        if (N0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = N0.title;
                TextView textView = taaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - hm.L(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                do2 do2Var = new do2(R.drawable.msg_mini_premiumlock, 0);
                do2Var.n = 1;
                do2Var.c(hm.L(14.0f));
                do2Var.a(brb.C6);
                spannableString.setSpan(do2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                taaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                taaVar.b.setText(N0.title);
            }
            taaVar.c.setText(nd6.G(N0.participants_count, (!de2.T(N0) || N0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            taaVar.a.setAvatar(N0);
        }
        qoa qoaVar2 = taaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        qoaVar2.a(z, false);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new e99(new taa(viewGroup.getContext(), this.c));
    }
}
