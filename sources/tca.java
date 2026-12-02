// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tca extends tb9 {
    public final /* synthetic */ atb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ fg7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public tca(atb atbVar, List list, fg7 fg7Var, int i, TLRPC.Peer peer) {
        this.c = atbVar;
        this.d = list;
        this.e = fg7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        return this.d.size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        xca xcaVar = (xca) zc9Var.a;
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
        fg7 fg7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = fg7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                xcaVar.b.setText(rgc.r(X1));
                xcaVar.c.setText(ue6.M0(2131742988, null));
                xcaVar.a.setAvatar(X1);
            }
            wqa wqaVar = xcaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            wqaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = xcaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - gl.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                zn2 zn2Var = new zn2(R.drawable.msg_mini_premiumlock, 0);
                zn2Var.n = 1;
                zn2Var.c(gl.M(14.0f));
                zn2Var.a(etb.C6);
                spannableString.setSpan(zn2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                xcaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                xcaVar.b.setText(M0.title);
            }
            xcaVar.c.setText(ue6.G(M0.participants_count, (!ae2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            xcaVar.a.setAvatar(M0);
        }
        wqa wqaVar2 = xcaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        wqaVar2.a(z, false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new eb9(new xca(viewGroup.getContext(), this.c));
    }
}
