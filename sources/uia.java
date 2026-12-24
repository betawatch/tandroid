// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uia extends ai9 {
    public final /* synthetic */ k0c c;
    public final /* synthetic */ List d;
    public final /* synthetic */ pk7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public uia(k0c k0cVar, List list, pk7 pk7Var, int i, TLRPC.Peer peer) {
        this.c = k0cVar;
        this.d = list;
        this.e = pk7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        return this.d.size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        yia yiaVar = (yia) cj9Var.a;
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
        pk7 pk7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User Z1 = pk7Var.Z1(Long.valueOf(j2));
            if (Z1 != null) {
                yiaVar.b.setText(moc.r(Z1));
                yiaVar.c.setText(wi6.M0(2131742822, null));
                yiaVar.a.setAvatar(Z1);
            }
            oxa oxaVar = yiaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            oxaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = pk7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = yiaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - bm.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                gp2 gp2Var = new gp2(R.drawable.msg_mini_premiumlock, 0);
                gp2Var.n = 1;
                gp2Var.c(bm.M(14.0f));
                gp2Var.a(p0c.w6);
                spannableString.setSpan(gp2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                yiaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                yiaVar.b.setText(M0.title);
            }
            yiaVar.c.setText(wi6.G(M0.participants_count, (!bf2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            yiaVar.a.setAvatar(M0);
        }
        oxa oxaVar2 = yiaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        oxaVar2.a(z, false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new lh9(new yia(viewGroup.getContext(), this.c));
    }
}
