// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class a04 implements ny2 {
    public final /* synthetic */ p04 a;

    public a04(p04 p04Var) {
        this.a = p04Var;
    }

    @Override // ny2
    public final boolean A() {
        return false;
    }

    @Override // ny2
    public final boolean B(TLRPC.Document document) {
        return ygc.h(ygc.t0).p() && u87.I2(document);
    }

    @Override // ny2
    public final String D(boolean z) {
        return null;
    }

    @Override // ny2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(u87.U(document));
        valueOf.setSpan(new pm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pl.g(valueOf)) {
            p04 p04Var = this.a;
            new c41((FrameLayout) p04Var.b, p04Var.H0).i(qf6.M0(2131751141, null)).j();
        }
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
        if (!ygc.h(ygc.t0).p() || !u87.I2(document) || (f = ygc.h(ygc.t0).f()) == null) {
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
        e eVar = this.a.i1;
        if (eVar instanceof cw1) {
            return ((cw1) eVar).W7();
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
        e eVar = this.a.i1;
        if (!(eVar instanceof cw1) || !((cw1) eVar).N4()) {
            return false;
        }
        if (ygc.h(ygc.t0).p()) {
            return true;
        }
        return ((cw1) eVar).i() != null && mhc.D(((cw1) eVar).i());
    }

    @Override // ny2
    public final boolean n() {
        return false;
    }

    @Override // ny2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ygc.h(ygc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        p04 p04Var = this.a;
        ah7.s1(p04Var.a).w5(emojiStatus, null);
        vi3 vi3Var = new vi3(this, tL_emojiStatusEmpty, (byte) 29);
        if (document != null) {
            new c41((FrameLayout) p04Var.b, p04Var.H0).r(document, qf6.M0(2131745258, null), qf6.M0(2131743524, null), vi3Var).j();
            return;
        }
        m31 m31Var = new m31(p04Var.getContext(), p04Var.H0);
        m31Var.b.setText(qf6.M0(2131746001, null));
        m31Var.a.setImageResource(R.drawable.msg_settings_premium);
        s31 s31Var = new s31(p04Var.H0, p04Var.getContext(), true);
        s31Var.b = vi3Var;
        m31Var.setButton(s31Var);
        u31.f((FrameLayout) p04Var.b, m31Var, 1500).j();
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
        p04 p04Var = this.a;
        e eVar = p04Var.i1;
        if (eVar instanceof cw1) {
            ((cw1) eVar).yb(document);
        }
        p04Var.B0();
        p04Var.dismiss();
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
