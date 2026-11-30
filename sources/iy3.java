// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class iy3 implements ax2 {
    public final /* synthetic */ xy3 a;

    public iy3(xy3 xy3Var) {
        this.a = xy3Var;
    }

    @Override // ax2
    public final boolean A() {
        return false;
    }

    @Override // ax2
    public final boolean B(TLRPC.Document document) {
        return wec.h(wec.t0).p() && a77.H2(document);
    }

    @Override // ax2
    public final String E(boolean z) {
        return null;
    }

    @Override // ax2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a77.U(document));
        valueOf.setSpan(new hm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hl.g(valueOf)) {
            xy3 xy3Var = this.a;
            new e31((FrameLayout) xy3Var.b, xy3Var.J0).i(xd6.M0(2131751141, null)).j();
        }
    }

    @Override // ax2
    public final boolean H() {
        return false;
    }

    @Override // ax2
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ax2
    public final boolean M() {
        return false;
    }

    @Override // ax2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!wec.h(wec.t0).p() || !a77.H2(document) || (f = wec.h(wec.t0).f()) == null) {
            return null;
        }
        Long i = jfc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ax2
    public final boolean U() {
        return true;
    }

    @Override // ax2
    public final long a() {
        return 0L;
    }

    @Override // ax2
    public final boolean b() {
        return false;
    }

    @Override // ax2
    public final boolean c() {
        e eVar = this.a.m1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).V7();
        }
        return false;
    }

    @Override // ax2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ax2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final boolean f() {
        return false;
    }

    @Override // ax2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ax2
    public final boolean h() {
        return true;
    }

    @Override // ax2
    public final boolean i() {
        return false;
    }

    @Override // ax2
    public final boolean j(int i) {
        e eVar = this.a.m1;
        if (!(eVar instanceof cv1) || !((cv1) eVar).M4()) {
            return false;
        }
        if (wec.h(wec.t0).p()) {
            return true;
        }
        return ((cv1) eVar).i() != null && jfc.D(((cv1) eVar).i());
    }

    @Override // ax2
    public final boolean n() {
        return false;
    }

    @Override // ax2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = wec.h(wec.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        xy3 xy3Var = this.a;
        ef7.s1(xy3Var.a).v5(emojiStatus, null);
        hy3 hy3Var = new hy3(this, tL_emojiStatusEmpty, (byte) 0);
        if (document != null) {
            new e31((FrameLayout) xy3Var.b, xy3Var.J0).r(document, xd6.M0(2131745265, null), xd6.M0(2131743532, null), hy3Var).j();
            return;
        }
        o21 o21Var = new o21(xy3Var.getContext(), xy3Var.J0);
        o21Var.b.setText(xd6.M0(2131746006, null));
        o21Var.a.setImageResource(R.drawable.msg_settings_premium);
        u21 u21Var = new u21(xy3Var.J0, xy3Var.getContext(), true);
        u21Var.b = hy3Var;
        o21Var.setButton(u21Var);
        w21.f((FrameLayout) xy3Var.b, o21Var, 1500).j();
    }

    @Override // ax2
    public final boolean u() {
        return true;
    }

    @Override // ax2
    public final a77 x() {
        return null;
    }

    @Override // ax2
    public final boolean y() {
        return false;
    }

    @Override // ax2
    public final void z(TLRPC.Document document) {
        xy3 xy3Var = this.a;
        e eVar = xy3Var.m1;
        if (eVar instanceof cv1) {
            ((cv1) eVar).xb(document);
        }
        xy3Var.H0();
        xy3Var.dismiss();
    }

    @Override // ax2
    public final void D(TLRPC.Document document) {
    }

    @Override // ax2
    public final void K(dba dbaVar) {
    }

    @Override // ax2
    public final void N() {
    }

    @Override // ax2
    public final void O() {
    }

    @Override // ax2
    public final void S(String str) {
    }

    @Override // ax2
    public final void l(String str) {
    }

    @Override // ax2
    public final void m(TLRPC.Document document) {
    }

    @Override // ax2
    public final void o(TLRPC.Document document) {
    }

    @Override // ax2
    public final void p() {
    }

    @Override // ax2
    public final void q() {
    }

    @Override // ax2
    public final void w(String str) {
    }

    @Override // ax2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ax2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ax2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ax2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // ax2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ax2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
