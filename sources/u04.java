// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u04 implements gz2 {
    public final /* synthetic */ j14 a;

    public u04(j14 j14Var) {
        this.a = j14Var;
    }

    @Override // gz2
    public final boolean A() {
        return false;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        return wkc.h(wkc.t0).p() && xa7.J2(document);
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(xa7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            j14 j14Var = this.a;
            new m41((FrameLayout) j14Var.b, j14Var.H0).i(fi6.M0(2131751143, null)).j();
        }
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final q06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final boolean L() {
        return false;
    }

    @Override // gz2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        if (!wkc.h(wkc.t0).p() || !xa7.J2(document) || (f = wkc.h(wkc.t0).f()) == null) {
            return null;
        }
        Long i = klc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // gz2
    public final boolean T() {
        return true;
    }

    @Override // gz2
    public final long a() {
        return 0L;
    }

    @Override // gz2
    public final boolean b() {
        return false;
    }

    @Override // gz2
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).T7();
        }
        return false;
    }

    @Override // gz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // gz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final boolean f() {
        return false;
    }

    @Override // gz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // gz2
    public final boolean h() {
        return true;
    }

    @Override // gz2
    public final boolean i() {
        return false;
    }

    @Override // gz2
    public final boolean j(int i) {
        e eVar = this.a.i1;
        if (!(eVar instanceof gw1) || !((gw1) eVar).M4()) {
            return false;
        }
        if (wkc.h(wkc.t0).p()) {
            return true;
        }
        return ((gw1) eVar).h() != null && klc.D(((gw1) eVar).h());
    }

    @Override // gz2
    public final boolean n() {
        return false;
    }

    @Override // gz2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = wkc.h(wkc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        j14 j14Var = this.a;
        ij7.s1(j14Var.a).w5(emojiStatus, null);
        uj3 uj3Var = new uj3(this, tL_emojiStatusEmpty, (byte) 28);
        if (document != null) {
            new m41((FrameLayout) j14Var.b, j14Var.H0).r(document, fi6.M0(2131745179, null), fi6.M0(2131743443, null), uj3Var).j();
            return;
        }
        w31 w31Var = new w31(j14Var.getContext(), j14Var.H0);
        w31Var.b.setText(fi6.M0(2131745929, null));
        w31Var.a.setImageResource(R.drawable.msg_settings_premium);
        c41 c41Var = new c41(j14Var.H0, j14Var.getContext(), true);
        c41Var.b = uj3Var;
        w31Var.setButton(c41Var);
        e41.f((FrameLayout) j14Var.b, w31Var, 1500).j();
    }

    @Override // gz2
    public final boolean t() {
        return true;
    }

    @Override // gz2
    public final xa7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
        j14 j14Var = this.a;
        e eVar = j14Var.i1;
        if (eVar instanceof gw1) {
            ((gw1) eVar).vb(document);
        }
        j14Var.B0();
        j14Var.dismiss();
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(gga ggaVar) {
    }

    @Override // gz2
    public final void M() {
    }

    @Override // gz2
    public final void O() {
    }

    @Override // gz2
    public final void R(String str) {
    }

    @Override // gz2
    public final void l(String str) {
    }

    @Override // gz2
    public final void m(TLRPC.Document document) {
    }

    @Override // gz2
    public final void o(TLRPC.Document document) {
    }

    @Override // gz2
    public final void p() {
    }

    @Override // gz2
    public final void q() {
    }

    @Override // gz2
    public final void v(String str) {
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // gz2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override // gz2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // gz2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
