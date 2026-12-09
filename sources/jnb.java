// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jnb implements wy2 {
    public final /* synthetic */ nnb a;

    public jnb(nnb nnbVar) {
        this.a = nnbVar;
    }

    @Override // wy2
    public final boolean A() {
        return false;
    }

    @Override // wy2
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return njc.h(njc.t0).p();
    }

    @Override // wy2
    public final String E(boolean z) {
        return null;
    }

    @Override // wy2
    public final void G(TLRPC.Document document) {
        lnb lnbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pa7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!bm.g(valueOf) || (lnbVar = this.a.c) == null) {
            return;
        }
        m41.b0(lnbVar.getParentFragment()).i(kh6.M0(2131751142, null)).j();
    }

    @Override // wy2
    public final boolean H() {
        return false;
    }

    @Override // wy2
    public final wz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // wy2
    public final boolean M() {
        return false;
    }

    @Override // wy2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.F || !njc.h(njc.t0).p() || (f = njc.h(njc.t0).f()) == null) {
            return null;
        }
        Long i = bkc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // wy2
    public final boolean U() {
        return true;
    }

    @Override // wy2
    public final long a() {
        return 0L;
    }

    @Override // wy2
    public final boolean b() {
        return false;
    }

    @Override // wy2
    public final boolean c() {
        lnb lnbVar = this.a.c;
        if (lnbVar == null) {
            return false;
        }
        e parentFragment = lnbVar.getParentFragment();
        if (parentFragment instanceof kw1) {
            return ((kw1) parentFragment).W7();
        }
        return false;
    }

    @Override // wy2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // wy2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final boolean f() {
        return false;
    }

    @Override // wy2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // wy2
    public final boolean h() {
        return true;
    }

    @Override // wy2
    public final boolean i() {
        return false;
    }

    @Override // wy2
    public final boolean j(int i) {
        lnb lnbVar = this.a.c;
        if (lnbVar == null) {
            return false;
        }
        e parentFragment = lnbVar.getParentFragment();
        if (!(parentFragment instanceof kw1)) {
            return false;
        }
        kw1 kw1Var = (kw1) parentFragment;
        if (!kw1Var.N4()) {
            return false;
        }
        if (njc.h(njc.t0).p()) {
            return true;
        }
        return kw1Var.i() != null && bkc.D(kw1Var.i());
    }

    @Override // wy2
    public final boolean n() {
        return false;
    }

    @Override // wy2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        nnb nnbVar = this.a;
        iwb iwbVar = nnbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = njc.h(njc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        xi7.s1(nnbVar.a).w5(emojiStatus, null);
        xdb xdbVar = new xdb(this, tL_emojiStatusEmpty, (byte) 29);
        lnb lnbVar = nnbVar.c;
        e parentFragment = lnbVar == null ? null : lnbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                m41.b0(parentFragment).r(document, kh6.M0(2131745209, null), kh6.M0(2131743473, null), xdbVar).j();
                return;
            }
            w31 w31Var = new w31(nnbVar.getContext(), iwbVar);
            w31Var.b.setText(kh6.M0(2131745953, null));
            w31Var.a.setImageResource(R.drawable.msg_settings_premium);
            c41 c41Var = new c41(iwbVar, nnbVar.getContext(), true);
            c41Var.b = xdbVar;
            w31Var.setButton(c41Var);
            e41.g(parentFragment, w31Var, 1500).j();
        }
    }

    @Override // wy2
    public final boolean t() {
        return true;
    }

    @Override // wy2
    public final pa7 x() {
        return null;
    }

    @Override // wy2
    public final boolean y() {
        return false;
    }

    @Override // wy2
    public final void z(TLRPC.Document document) {
        nnb nnbVar = this.a;
        lnb lnbVar = nnbVar.c;
        if (lnbVar != null) {
            e parentFragment = lnbVar.getParentFragment();
            if (parentFragment instanceof kw1) {
                ((kw1) parentFragment).yb(document);
                nnbVar.c.setFieldText("");
            }
        }
    }

    @Override // wy2
    public final void D(TLRPC.Document document) {
    }

    @Override // wy2
    public final void J(jfa jfaVar) {
    }

    @Override // wy2
    public final void N() {
    }

    @Override // wy2
    public final void O() {
    }

    @Override // wy2
    public final void S(String str) {
    }

    @Override // wy2
    public final void l(String str) {
    }

    @Override // wy2
    public final void m(TLRPC.Document document) {
    }

    @Override // wy2
    public final void o(TLRPC.Document document) {
    }

    @Override // wy2
    public final void p() {
    }

    @Override // wy2
    public final void q() {
    }

    @Override // wy2
    public final void v(String str) {
    }

    @Override // wy2
    public final void K(Object obj, Object obj2) {
    }

    @Override // wy2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // wy2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // wy2
    public final void w(CharSequence charSequence, String str, xx1 xx1Var) {
    }

    @Override // wy2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // wy2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
