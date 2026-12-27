// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t44 implements e13 {
    public final /* synthetic */ h54 a;

    public t44(h54 h54Var) {
        this.a = h54Var;
    }

    @Override // e13
    public final hh7 D() {
        return null;
    }

    @Override // e13
    public final boolean E() {
        return false;
    }

    @Override // e13
    public final void F(TLRPC.Document document) {
        h54 h54Var = this.a;
        e eVar = h54Var.l1;
        if (eVar instanceof qx1) {
            ((qx1) eVar).Jb(document);
        }
        h54Var.C0();
        h54Var.dismiss();
    }

    @Override // e13
    public final boolean G() {
        return false;
    }

    @Override // e13
    public final boolean H(TLRPC.Document document) {
        return aee.h(aee.w0).p() && hh7.R2(document);
    }

    @Override // e13
    public final String J(boolean z) {
        return null;
    }

    @Override // e13
    public final void K(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(hh7.V(document));
        valueOf.setSpan(new ao(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (an.g(valueOf)) {
            h54 h54Var = this.a;
            new w51((FrameLayout) h54Var.b, h54Var.K0).i(oo6.M0(2131751107, null)).j();
        }
    }

    @Override // e13
    public final boolean L() {
        return false;
    }

    @Override // e13
    public final w66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // e13
    public final boolean Q() {
        return false;
    }

    @Override // e13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final Boolean Y(TLRPC.Document document) {
        TLRPC.User f;
        if (!aee.h(aee.w0).p() || !hh7.R2(document) || (f = aee.h(aee.w0).f()) == null) {
            return null;
        }
        Long i = nee.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // e13
    public final boolean Z() {
        return true;
    }

    @Override // e13
    public final long a() {
        return 0L;
    }

    @Override // e13
    public final boolean b() {
        return false;
    }

    @Override // e13
    public final boolean d() {
        e eVar = this.a.l1;
        if (eVar instanceof qx1) {
            return ((qx1) eVar).f8();
        }
        return false;
    }

    @Override // e13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // e13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final boolean g() {
        return false;
    }

    @Override // e13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // e13
    public final boolean k() {
        return true;
    }

    @Override // e13
    public final boolean m() {
        return false;
    }

    @Override // e13
    public final boolean n(int i) {
        e eVar = this.a.l1;
        if (!(eVar instanceof qx1) || !((qx1) eVar).U4()) {
            return false;
        }
        if (aee.h(aee.w0).p()) {
            return true;
        }
        return ((qx1) eVar).j() != null && nee.D(((qx1) eVar).j());
    }

    @Override // e13
    public final boolean s() {
        return false;
    }

    @Override // e13
    public final void x(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = aee.h(aee.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        h54 h54Var = this.a;
        wp7.w1(h54Var.a).C5(emojiStatus, null);
        d34 d34Var = new d34(this, tL_emojiStatusEmpty, (byte) 1);
        if (document != null) {
            new w51((FrameLayout) h54Var.b, h54Var.K0).r(document, oo6.M0(2131745101, null), oo6.M0(2131743334, null), d34Var).j();
            return;
        }
        h51 h51Var = new h51(h54Var.getContext(), h54Var.K0);
        h51Var.b.setText(oo6.M0(2131745851, null));
        h51Var.a.setImageResource(R.drawable.msg_settings_premium);
        n51 n51Var = new n51(h54Var.K0, h54Var.getContext(), true);
        n51Var.b = d34Var;
        h51Var.setButton(n51Var);
        p51.f((FrameLayout) h54Var.b, h51Var, 1500).j();
    }

    @Override // e13
    public final boolean z() {
        return true;
    }

    @Override // e13
    public final void R() {
    }

    @Override // e13
    public final void T() {
    }

    @Override // e13
    public final void v() {
    }

    @Override // e13
    public final void w() {
    }

    @Override // e13
    public final void B(String str) {
    }

    @Override // e13
    public final void I(TLRPC.Document document) {
    }

    @Override // e13
    public final void O(qoa qoaVar) {
    }

    @Override // e13
    public final void W(String str) {
    }

    @Override // e13
    public final void p(String str) {
    }

    @Override // e13
    public final void r(TLRPC.Document document) {
    }

    @Override // e13
    public final void u(TLRPC.Document document) {
    }

    @Override // e13
    public final void P(Object obj, Object obj2) {
    }

    @Override // e13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // e13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // e13
    public final void q(CharSequence charSequence, String str, ow1 ow1Var) {
    }

    @Override // e13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // e13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
