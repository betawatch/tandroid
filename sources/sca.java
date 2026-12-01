// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sca extends sb9 {
    public final /* synthetic */ ysb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ fg7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public sca(ysb ysbVar, List list, fg7 fg7Var, int i, TLRPC.Peer peer) {
        this.c = ysbVar;
        this.d = list;
        this.e = fg7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        return this.d.size();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        wca wcaVar = (wca) yc9Var.a;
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
                wcaVar.b.setText(ogc.r(X1));
                wcaVar.c.setText(ve6.M0(2131742993, null));
                wcaVar.a.setAvatar(X1);
            }
            vqa vqaVar = wcaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            vqaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = wcaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - gl.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                zn2 zn2Var = new zn2(R.drawable.msg_mini_premiumlock, 0);
                zn2Var.n = 1;
                zn2Var.c(gl.M(14.0f));
                zn2Var.a(ctb.C6);
                spannableString.setSpan(zn2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                wcaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                wcaVar.b.setText(M0.title);
            }
            wcaVar.c.setText(ve6.G(M0.participants_count, (!ae2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            wcaVar.a.setAvatar(M0);
        }
        vqa vqaVar2 = wcaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        vqaVar2.a(z, false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new db9(new wca(viewGroup.getContext(), this.c));
    }
}
