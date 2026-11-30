// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fy3 implements yw2 {
    public final /* synthetic */ uy3 a;

    public fy3(uy3 uy3Var) {
        this.a = uy3Var;
    }

    @Override // yw2
    public final boolean A() {
        return false;
    }

    @Override // yw2
    public final boolean C(TLRPC.Document document) {
        return pdc.h(pdc.t0).p() && y57.H2(document);
    }

    @Override // yw2
    public final String E(boolean z) {
        return null;
    }

    @Override // yw2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(y57.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf)) {
            uy3 uy3Var = this.a;
            new e31((FrameLayout) uy3Var.b, uy3Var.J0).i(sc6.M0(2131751141, null)).j();
        }
    }

    @Override // yw2
    public final boolean H() {
        return false;
    }

    @Override // yw2
    public final gv5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // yw2
    public final boolean M() {
        return false;
    }

    @Override // yw2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        if (!pdc.h(pdc.t0).p() || !y57.H2(document) || (f = pdc.h(pdc.t0).f()) == null) {
            return null;
        }
        Long i = cec.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // yw2
    public final boolean T() {
        return true;
    }

    @Override // yw2
    public final long a() {
        return 0L;
    }

    @Override // yw2
    public final boolean b() {
        return false;
    }

    @Override // yw2
    public final boolean c() {
        e eVar = this.a.m1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).W7();
        }
        return false;
    }

    @Override // yw2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // yw2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final boolean f() {
        return false;
    }

    @Override // yw2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // yw2
    public final boolean h() {
        return true;
    }

    @Override // yw2
    public final boolean i() {
        return false;
    }

    @Override // yw2
    public final boolean j(int i) {
        e eVar = this.a.m1;
        if (!(eVar instanceof cv1) || !((cv1) eVar).M4()) {
            return false;
        }
        if (pdc.h(pdc.t0).p()) {
            return true;
        }
        return ((cv1) eVar).h() != null && cec.D(((cv1) eVar).h());
    }

    @Override // yw2
    public final boolean n() {
        return false;
    }

    @Override // yw2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = pdc.h(pdc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        uy3 uy3Var = this.a;
        ce7.s1(uy3Var.a).v5(emojiStatus, null);
        ey3 ey3Var = new ey3(this, tL_emojiStatusEmpty, (byte) 0);
        if (document != null) {
            new e31((FrameLayout) uy3Var.b, uy3Var.J0).r(document, sc6.M0(2131745265, null), sc6.M0(2131743532, null), ey3Var).j();
            return;
        }
        o21 o21Var = new o21(uy3Var.getContext(), uy3Var.J0);
        o21Var.b.setText(sc6.M0(2131746006, null));
        o21Var.a.setImageResource(R.drawable.msg_settings_premium);
        u21 u21Var = new u21(uy3Var.J0, uy3Var.getContext(), true);
        u21Var.b = ey3Var;
        o21Var.setButton(u21Var);
        w21.f((FrameLayout) uy3Var.b, o21Var, 1500).j();
    }

    @Override // yw2
    public final boolean u() {
        return true;
    }

    @Override // yw2
    public final y57 x() {
        return null;
    }

    @Override // yw2
    public final boolean y() {
        return false;
    }

    @Override // yw2
    public final void z(TLRPC.Document document) {
        uy3 uy3Var = this.a;
        e eVar = uy3Var.m1;
        if (eVar instanceof cv1) {
            ((cv1) eVar).xb(document);
        }
        uy3Var.H0();
        uy3Var.dismiss();
    }

    @Override // yw2
    public final void N() {
    }

    @Override // yw2
    public final void O() {
    }

    @Override // yw2
    public final void p() {
    }

    @Override // yw2
    public final void r() {
    }

    @Override // yw2
    public final void D(TLRPC.Document document) {
    }

    @Override // yw2
    public final void K(w9a w9aVar) {
    }

    @Override // yw2
    public final void R(String str) {
    }

    @Override // yw2
    public final void l(String str) {
    }

    @Override // yw2
    public final void m(TLRPC.Document document) {
    }

    @Override // yw2
    public final void o(TLRPC.Document document) {
    }

    @Override // yw2
    public final void w(String str) {
    }

    @Override // yw2
    public final void L(Object obj, Object obj2) {
    }

    @Override // yw2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // yw2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // yw2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // yw2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // yw2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
