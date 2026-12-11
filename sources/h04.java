// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h04 implements ty2 {
    public final /* synthetic */ w04 a;

    public h04(w04 w04Var) {
        this.a = w04Var;
    }

    @Override // ty2
    public final boolean B() {
        return false;
    }

    @Override // ty2
    public final boolean C(TLRPC.Document document) {
        return djc.h(djc.t0).p() && ca7.I2(document);
    }

    @Override // ty2
    public final String E(boolean z) {
        return null;
    }

    @Override // ty2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ca7.U(document));
        valueOf.setSpan(new an(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (am.g(valueOf)) {
            w04 w04Var = this.a;
            new m41((FrameLayout) w04Var.b, w04Var.H0).i(jh6.M0(2131751143, null)).j();
        }
    }

    @Override // ty2
    public final boolean H() {
        return false;
    }

    @Override // ty2
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ty2
    public final boolean M() {
        return false;
    }

    @Override // ty2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!djc.h(djc.t0).p() || !ca7.I2(document) || (f = djc.h(djc.t0).f()) == null) {
            return null;
        }
        Long i = rjc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ty2
    public final boolean U() {
        return true;
    }

    @Override // ty2
    public final long a() {
        return 0L;
    }

    @Override // ty2
    public final boolean b() {
        return false;
    }

    @Override // ty2
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof hw1) {
            return ((hw1) eVar).X7();
        }
        return false;
    }

    @Override // ty2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ty2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final boolean f() {
        return false;
    }

    @Override // ty2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ty2
    public final boolean h() {
        return true;
    }

    @Override // ty2
    public final boolean i() {
        return false;
    }

    @Override // ty2
    public final boolean j(int i) {
        e eVar = this.a.i1;
        if (!(eVar instanceof hw1) || !((hw1) eVar).O4()) {
            return false;
        }
        if (djc.h(djc.t0).p()) {
            return true;
        }
        return ((hw1) eVar).i() != null && rjc.D(((hw1) eVar).i());
    }

    @Override // ty2
    public final boolean n() {
        return false;
    }

    @Override // ty2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = djc.h(djc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        w04 w04Var = this.a;
        li7.s1(w04Var.a).w5(emojiStatus, null);
        g04 g04Var = new g04(this, tL_emojiStatusEmpty, (byte) 0);
        if (document != null) {
            new m41((FrameLayout) w04Var.b, w04Var.H0).r(document, jh6.M0(2131745195, null), jh6.M0(2131743459, null), g04Var).j();
            return;
        }
        w31 w31Var = new w31(w04Var.getContext(), w04Var.H0);
        w31Var.b.setText(jh6.M0(2131745945, null));
        w31Var.a.setImageResource(R.drawable.msg_settings_premium);
        c41 c41Var = new c41(w04Var.H0, w04Var.getContext(), true);
        c41Var.b = g04Var;
        w31Var.setButton(c41Var);
        e41.f((FrameLayout) w04Var.b, w31Var, 1500).j();
    }

    @Override // ty2
    public final boolean t() {
        return true;
    }

    @Override // ty2
    public final ca7 x() {
        return null;
    }

    @Override // ty2
    public final boolean y() {
        return false;
    }

    @Override // ty2
    public final void z(TLRPC.Document document) {
        w04 w04Var = this.a;
        e eVar = w04Var.i1;
        if (eVar instanceof hw1) {
            ((hw1) eVar).zb(document);
        }
        w04Var.B0();
        w04Var.dismiss();
    }

    @Override // ty2
    public final void D(TLRPC.Document document) {
    }

    @Override // ty2
    public final void J(bfa bfaVar) {
    }

    @Override // ty2
    public final void N() {
    }

    @Override // ty2
    public final void P() {
    }

    @Override // ty2
    public final void S(String str) {
    }

    @Override // ty2
    public final void l(String str) {
    }

    @Override // ty2
    public final void m(TLRPC.Document document) {
    }

    @Override // ty2
    public final void o(TLRPC.Document document) {
    }

    @Override // ty2
    public final void p() {
    }

    @Override // ty2
    public final void q() {
    }

    @Override // ty2
    public final void v(String str) {
    }

    @Override // ty2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ty2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ty2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ty2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override // ty2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ty2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
