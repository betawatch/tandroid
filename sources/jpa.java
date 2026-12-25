// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jpa extends tn9 {
    public final /* synthetic */ z6c c;
    public final /* synthetic */ List d;
    public final /* synthetic */ cq7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public jpa(z6c z6cVar, List list, cq7 cq7Var, int i, TLRPC.Peer peer) {
        this.c = z6cVar;
        this.d = list;
        this.e = cq7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        return this.d.size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        npa npaVar = (npa) vo9Var.a;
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
        cq7 cq7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User b2 = cq7Var.b2(Long.valueOf(j2));
            if (b2 != null) {
                npaVar.b.setText(lvc.r(b2));
                npaVar.c.setText(uo6.M0(2131742794, null));
                npaVar.a.setAvatar(b2);
            }
            g4b g4bVar = npaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            g4bVar.a(z, false);
            return;
        }
        TLRPC.Chat O0 = cq7Var.O0(Long.valueOf(-j2));
        if (O0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = O0.title;
                TextView textView = npaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - cn.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                nr2 nr2Var = new nr2(R.drawable.msg_mini_premiumlock, 0);
                nr2Var.n = 1;
                nr2Var.c(cn.M(14.0f));
                nr2Var.a(d7c.w6);
                spannableString.setSpan(nr2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                npaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                npaVar.b.setText(O0.title);
            }
            npaVar.c.setText(uo6.G(O0.participants_count, (!fh2.T(O0) || O0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            npaVar.a.setAvatar(O0);
        }
        g4b g4bVar2 = npaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        g4bVar2.a(z, false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new en9(new npa(viewGroup.getContext(), this.c));
    }
}
