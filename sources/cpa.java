// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cpa extends on9 {
    public final /* synthetic */ bqd c;
    public final /* synthetic */ List d;
    public final /* synthetic */ wp7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public cpa(bqd bqdVar, List list, wp7 wp7Var, int i, TLRPC.Peer peer) {
        this.c = bqdVar;
        this.d = list;
        this.e = wp7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        return this.d.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        gpa gpaVar = (gpa) qo9Var.a;
        k7c k7cVar = (k7c) this.d.get(i);
        TLRPC.Peer peer = k7cVar.peer;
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
        wp7 wp7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User b2 = wp7Var.b2(Long.valueOf(j2));
            if (b2 != null) {
                gpaVar.b.setText(nee.r(b2));
                gpaVar.c.setText(oo6.M0(2131742794, null));
                gpaVar.a.setAvatar(b2);
            }
            z3b z3bVar = gpaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            z3bVar.a(z, false);
            return;
        }
        TLRPC.Chat O0 = wp7Var.O0(Long.valueOf(-j2));
        if (O0 != null) {
            if (k7cVar.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = O0.title;
                TextView textView = gpaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - an.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                gr2 gr2Var = new gr2(R.drawable.msg_mini_premiumlock, 0);
                gr2Var.n = 1;
                gr2Var.c(an.M(14.0f));
                gr2Var.a(fqd.w6);
                spannableString.setSpan(gr2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                gpaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                gpaVar.b.setText(O0.title);
            }
            gpaVar.c.setText(oo6.G(O0.participants_count, (!xg2.T(O0) || O0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            gpaVar.a.setAvatar(O0);
        }
        z3b z3bVar2 = gpaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        z3bVar2.a(z, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return new zm9(new gpa(viewGroup.getContext(), this.c));
    }
}
