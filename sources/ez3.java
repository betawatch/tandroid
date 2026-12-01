// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ez3 implements tx2 {
    public final /* synthetic */ tz3 a;

    public ez3(tz3 tz3Var) {
        this.a = tz3Var;
    }

    @Override // tx2
    public final boolean A() {
        return false;
    }

    @Override // tx2
    public final boolean B(TLRPC.Document document) {
        return dgc.h(dgc.t0).p() && z77.H2(document);
    }

    @Override // tx2
    public final String D(boolean z) {
        return null;
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf)) {
            tz3 tz3Var = this.a;
            new p31((FrameLayout) tz3Var.b, tz3Var.H0).i(ue6.M0(2131751141, null)).j();
        }
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // tx2
    public final hx5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // tx2
    public final boolean M() {
        return false;
    }

    @Override // tx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!dgc.h(dgc.t0).p() || !z77.H2(document) || (f = dgc.h(dgc.t0).f()) == null) {
            return null;
        }
        Long i = rgc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // tx2
    public final boolean U() {
        return true;
    }

    @Override // tx2
    public final long a() {
        return 0L;
    }

    @Override // tx2
    public final boolean b() {
        return false;
    }

    @Override // tx2
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof ov1) {
            return ((ov1) eVar).W7();
        }
        return false;
    }

    @Override // tx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // tx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final boolean f() {
        return false;
    }

    @Override // tx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // tx2
    public final boolean h() {
        return true;
    }

    @Override // tx2
    public final boolean i() {
        return false;
    }

    @Override // tx2
    public final boolean j(int i) {
        e eVar = this.a.i1;
        if (!(eVar instanceof ov1) || !((ov1) eVar).N4()) {
            return false;
        }
        if (dgc.h(dgc.t0).p()) {
            return true;
        }
        return ((ov1) eVar).i() != null && rgc.D(((ov1) eVar).i());
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dgc.h(dgc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        tz3 tz3Var = this.a;
        fg7.s1(tz3Var.a).v5(emojiStatus, null);
        bi3 bi3Var = new bi3(this, tL_emojiStatusEmpty, (byte) 29);
        if (document != null) {
            new p31((FrameLayout) tz3Var.b, tz3Var.H0).r(document, ue6.M0(2131745263, null), ue6.M0(2131743530, null), bi3Var).j();
            return;
        }
        z21 z21Var = new z21(tz3Var.getContext(), tz3Var.H0);
        z21Var.b.setText(ue6.M0(2131746004, null));
        z21Var.a.setImageResource(R.drawable.msg_settings_premium);
        f31 f31Var = new f31(tz3Var.H0, tz3Var.getContext(), true);
        f31Var.b = bi3Var;
        z21Var.setButton(f31Var);
        h31.f((FrameLayout) tz3Var.b, z21Var, 1500).j();
    }

    @Override // tx2
    public final boolean t() {
        return true;
    }

    @Override // tx2
    public final z77 x() {
        return null;
    }

    @Override // tx2
    public final boolean y() {
        return false;
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
        tz3 tz3Var = this.a;
        e eVar = tz3Var.i1;
        if (eVar instanceof ov1) {
            ((ov1) eVar).yb(document);
        }
        tz3Var.B0();
        tz3Var.dismiss();
    }

    @Override // tx2
    public final void N() {
    }

    @Override // tx2
    public final void P() {
    }

    @Override // tx2
    public final void p() {
    }

    @Override // tx2
    public final void q() {
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
    }

    @Override // tx2
    public final void K(hca hcaVar) {
    }

    @Override // tx2
    public final void S(String str) {
    }

    @Override // tx2
    public final void l(String str) {
    }

    @Override // tx2
    public final void m(TLRPC.Document document) {
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
    }

    @Override // tx2
    public final void w(String str) {
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // tx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // tx2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // tx2
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    @Override // tx2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // tx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
