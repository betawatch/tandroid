// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bz3 implements vx2 {
    public final /* synthetic */ qz3 a;

    public bz3(qz3 qz3Var) {
        this.a = qz3Var;
    }

    @Override // vx2
    public final void A(TLRPC.Document document) {
        qz3 qz3Var = this.a;
        e eVar = qz3Var.m1;
        if (eVar instanceof zv1) {
            ((zv1) eVar).yb(document);
        }
        qz3Var.H0();
        qz3Var.dismiss();
    }

    @Override // vx2
    public final boolean B() {
        return false;
    }

    @Override // vx2
    public final boolean D(TLRPC.Document document) {
        return aec.h(aec.t0).p() && s67.H2(document);
    }

    @Override // vx2
    public final String F(boolean z) {
        return null;
    }

    @Override // vx2
    public final void H(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s67.U(document));
        valueOf.setSpan(new hn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hm.g(valueOf)) {
            qz3 qz3Var = this.a;
            new d41((FrameLayout) qz3Var.b, qz3Var.J0).i(nd6.M0(2131751117, null)).j();
        }
    }

    @Override // vx2
    public final boolean I() {
        return false;
    }

    @Override // vx2
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // vx2
    public final boolean M() {
        return false;
    }

    @Override // vx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!aec.h(aec.t0).p() || !s67.H2(document) || (f = aec.h(aec.t0).f()) == null) {
            return null;
        }
        Long i = nec.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // vx2
    public final boolean U() {
        return true;
    }

    @Override // vx2
    public final long a() {
        return 0L;
    }

    @Override // vx2
    public final boolean b() {
        return false;
    }

    @Override // vx2
    public final boolean c() {
        e eVar = this.a.m1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).X7();
        }
        return false;
    }

    @Override // vx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // vx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final boolean f() {
        return false;
    }

    @Override // vx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // vx2
    public final boolean h() {
        return true;
    }

    @Override // vx2
    public final boolean i() {
        return false;
    }

    @Override // vx2
    public final boolean j(int i) {
        e eVar = this.a.m1;
        if (!(eVar instanceof zv1) || !((zv1) eVar).N4()) {
            return false;
        }
        if (aec.h(aec.t0).p()) {
            return true;
        }
        return ((zv1) eVar).i() != null && nec.D(((zv1) eVar).i());
    }

    @Override // vx2
    public final boolean o() {
        return false;
    }

    @Override // vx2
    public final void t(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = aec.h(aec.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        qz3 qz3Var = this.a;
        ye7.t1(qz3Var.a).w5(emojiStatus, null);
        lx3 lx3Var = new lx3(this, tL_emojiStatusEmpty, (byte) 1);
        if (document != null) {
            new d41((FrameLayout) qz3Var.b, qz3Var.J0).r(document, nd6.M0(2131745241, null), nd6.M0(2131743508, null), lx3Var).j();
            return;
        }
        n31 n31Var = new n31(qz3Var.getContext(), qz3Var.J0);
        n31Var.b.setText(nd6.M0(2131745982, null));
        n31Var.a.setImageResource(R.drawable.msg_settings_premium);
        t31 t31Var = new t31(qz3Var.J0, qz3Var.getContext(), true);
        t31Var.b = lx3Var;
        n31Var.setButton(t31Var);
        v31.f((FrameLayout) qz3Var.b, n31Var, 1500).j();
    }

    @Override // vx2
    public final boolean v() {
        return true;
    }

    @Override // vx2
    public final s67 y() {
        return null;
    }

    @Override // vx2
    public final boolean z() {
        return false;
    }

    @Override // vx2
    public final void N() {
    }

    @Override // vx2
    public final void P() {
    }

    @Override // vx2
    public final void q() {
    }

    @Override // vx2
    public final void r() {
    }

    @Override // vx2
    public final void E(TLRPC.Document document) {
    }

    @Override // vx2
    public final void K(caa caaVar) {
    }

    @Override // vx2
    public final void S(String str) {
    }

    @Override // vx2
    public final void l(String str) {
    }

    @Override // vx2
    public final void n(TLRPC.Document document) {
    }

    @Override // vx2
    public final void p(TLRPC.Document document) {
    }

    @Override // vx2
    public final void x(String str) {
    }

    @Override // vx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // vx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // vx2
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // vx2
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override // vx2
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // vx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
