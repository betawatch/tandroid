// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class soa extends an9 {
    public final /* synthetic */ f6c c;
    public final /* synthetic */ List d;
    public final /* synthetic */ ep7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public soa(f6c f6cVar, List list, ep7 ep7Var, int i, TLRPC.Peer peer) {
        this.c = f6cVar;
        this.d = list;
        this.e = ep7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // gn9
    public final int b() {
        return this.d.size();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        woa woaVar = (woa) co9Var.a;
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
        ep7 ep7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = ep7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                woaVar.b.setText(muc.r(X1));
                woaVar.c.setText(on6.M0(2131742867, null));
                woaVar.a.setAvatar(X1);
            }
            k3b k3bVar = woaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            k3bVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = ep7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = woaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - cm.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                mq2 mq2Var = new mq2(R.drawable.msg_mini_premiumlock, 0);
                mq2Var.n = 1;
                mq2Var.c(cm.M(14.0f));
                mq2Var.a(j6c.w6);
                spannableString.setSpan(mq2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                woaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                woaVar.b.setText(M0.title);
            }
            woaVar.c.setText(on6.G(M0.participants_count, (!dg2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            woaVar.a.setAvatar(M0);
        }
        k3b k3bVar2 = woaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        k3bVar2.a(z, false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        return new lm9(new woa(viewGroup.getContext(), this.c));
    }
}
