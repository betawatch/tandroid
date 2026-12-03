// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class skb implements ny2 {
    public final /* synthetic */ wkb a;

    public skb(wkb wkbVar) {
        this.a = wkbVar;
    }

    @Override // ny2
    public final boolean A() {
        return false;
    }

    @Override // ny2
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return ygc.h(ygc.t0).p();
    }

    @Override // ny2
    public final String D(boolean z) {
        return null;
    }

    @Override // ny2
    public final void G(TLRPC.Document document) {
        ukb ukbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(u87.U(document));
        valueOf.setSpan(new pm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!pl.g(valueOf) || (ukbVar = this.a.c) == null) {
            return;
        }
        c41.b0(ukbVar.getParentFragment()).i(qf6.M0(2131751141, null)).j();
    }

    @Override // ny2
    public final boolean H() {
        return false;
    }

    @Override // ny2
    public final dy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ny2
    public final boolean M() {
        return false;
    }

    @Override // ny2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.F || !ygc.h(ygc.t0).p() || (f = ygc.h(ygc.t0).f()) == null) {
            return null;
        }
        Long i = mhc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ny2
    public final boolean U() {
        return true;
    }

    @Override // ny2
    public final long a() {
        return 0L;
    }

    @Override // ny2
    public final boolean b() {
        return false;
    }

    @Override // ny2
    public final boolean c() {
        ukb ukbVar = this.a.c;
        if (ukbVar == null) {
            return false;
        }
        e parentFragment = ukbVar.getParentFragment();
        if (parentFragment instanceof cw1) {
            return ((cw1) parentFragment).W7();
        }
        return false;
    }

    @Override // ny2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ny2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final boolean f() {
        return false;
    }

    @Override // ny2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ny2
    public final boolean h() {
        return true;
    }

    @Override // ny2
    public final boolean i() {
        return false;
    }

    @Override // ny2
    public final boolean j(int i) {
        ukb ukbVar = this.a.c;
        if (ukbVar == null) {
            return false;
        }
        e parentFragment = ukbVar.getParentFragment();
        if (!(parentFragment instanceof cw1)) {
            return false;
        }
        cw1 cw1Var = (cw1) parentFragment;
        if (!cw1Var.N4()) {
            return false;
        }
        if (ygc.h(ygc.t0).p()) {
            return true;
        }
        return cw1Var.i() != null && mhc.D(cw1Var.i());
    }

    @Override // ny2
    public final boolean n() {
        return false;
    }

    @Override // ny2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        wkb wkbVar = this.a;
        stb stbVar = wkbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ygc.h(ygc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ah7.s1(wkbVar.a).w5(emojiStatus, null);
        ieb iebVar = new ieb((Object) this, tL_emojiStatusEmpty, (byte) 8);
        ukb ukbVar = wkbVar.c;
        e parentFragment = ukbVar == null ? null : ukbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                c41.b0(parentFragment).r(document, qf6.M0(2131745258, null), qf6.M0(2131743524, null), iebVar).j();
                return;
            }
            m31 m31Var = new m31(wkbVar.getContext(), stbVar);
            m31Var.b.setText(qf6.M0(2131746001, null));
            m31Var.a.setImageResource(R.drawable.msg_settings_premium);
            s31 s31Var = new s31(stbVar, wkbVar.getContext(), true);
            s31Var.b = iebVar;
            m31Var.setButton(s31Var);
            u31.g(parentFragment, m31Var, 1500).j();
        }
    }

    @Override // ny2
    public final boolean t() {
        return true;
    }

    @Override // ny2
    public final u87 x() {
        return null;
    }

    @Override // ny2
    public final boolean y() {
        return false;
    }

    @Override // ny2
    public final void z(TLRPC.Document document) {
        wkb wkbVar = this.a;
        ukb ukbVar = wkbVar.c;
        if (ukbVar != null) {
            e parentFragment = ukbVar.getParentFragment();
            if (parentFragment instanceof cw1) {
                ((cw1) parentFragment).yb(document);
                wkbVar.c.setFieldText("");
            }
        }
    }

    @Override // ny2
    public final void C(TLRPC.Document document) {
    }

    @Override // ny2
    public final void K(wca wcaVar) {
    }

    @Override // ny2
    public final void N() {
    }

    @Override // ny2
    public final void P() {
    }

    @Override // ny2
    public final void S(String str) {
    }

    @Override // ny2
    public final void l(String str) {
    }

    @Override // ny2
    public final void m(TLRPC.Document document) {
    }

    @Override // ny2
    public final void o(TLRPC.Document document) {
    }

    @Override // ny2
    public final void p() {
    }

    @Override // ny2
    public final void q() {
    }

    @Override // ny2
    public final void v(String str) {
    }

    @Override // ny2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ny2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ny2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ny2
    public final void E(CharSequence charSequence, String str, uy1 uy1Var) {
    }

    @Override // ny2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ny2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
