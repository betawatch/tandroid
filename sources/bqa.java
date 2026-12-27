// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bqa extends no9 {
    public final /* synthetic */ krd c;
    public final /* synthetic */ List d;
    public final /* synthetic */ kq7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public bqa(krd krdVar, List list, kq7 kq7Var, int i, TLRPC.Peer peer) {
        this.c = krdVar;
        this.d = list;
        this.e = kq7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        return this.d.size();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        fqa fqaVar = (fqa) pp9Var.a;
        s8c s8cVar = (s8c) this.d.get(i);
        TLRPC.Peer peer = s8cVar.peer;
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
        kq7 kq7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User b2 = kq7Var.b2(Long.valueOf(j2));
            if (b2 != null) {
                fqaVar.b.setText(zfe.r(b2));
                fqaVar.c.setText(qo6.M0(2131742794, null));
                fqaVar.a.setAvatar(b2);
            }
            y4b y4bVar = fqaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            y4bVar.a(z, false);
            return;
        }
        TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(-j2));
        if (O0 != null) {
            if (s8cVar.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = O0.title;
                TextView textView = fqaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - an.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                hr2 hr2Var = new hr2(R.drawable.msg_mini_premiumlock, 0);
                hr2Var.n = 1;
                hr2Var.c(an.M(14.0f));
                hr2Var.a(ord.w6);
                spannableString.setSpan(hr2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                fqaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                fqaVar.b.setText(O0.title);
            }
            fqaVar.c.setText(qo6.G(O0.participants_count, (!yg2.T(O0) || O0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            fqaVar.a.setAvatar(O0);
        }
        y4b y4bVar2 = fqaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        y4bVar2.a(z, false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new yn9(new fqa(viewGroup.getContext(), this.c));
    }
}
