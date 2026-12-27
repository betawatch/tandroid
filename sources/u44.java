// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u44 implements f13 {
    public final /* synthetic */ i54 a;

    public u44(i54 i54Var) {
        this.a = i54Var;
    }

    @Override // f13
    public final vh7 D() {
        return null;
    }

    @Override // f13
    public final boolean E() {
        return false;
    }

    @Override // f13
    public final void F(TLRPC.Document document) {
        i54 i54Var = this.a;
        e eVar = i54Var.l1;
        if (eVar instanceof rx1) {
            ((rx1) eVar).Jb(document);
        }
        i54Var.C0();
        i54Var.dismiss();
    }

    @Override // f13
    public final boolean G() {
        return false;
    }

    @Override // f13
    public final boolean H(TLRPC.Document document) {
        return mfe.h(mfe.w0).p() && vh7.R2(document);
    }

    @Override // f13
    public final String J(boolean z) {
        return null;
    }

    @Override // f13
    public final void K(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(vh7.V(document));
        valueOf.setSpan(new ao(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (an.g(valueOf)) {
            i54 i54Var = this.a;
            new x51((FrameLayout) i54Var.b, i54Var.K0).i(qo6.M0(2131751107, null)).j();
        }
    }

    @Override // f13
    public final boolean L() {
        return false;
    }

    @Override // f13
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // f13
    public final boolean Q() {
        return false;
    }

    @Override // f13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        if (!mfe.h(mfe.w0).p() || !vh7.R2(document) || (f = mfe.h(mfe.w0).f()) == null) {
            return null;
        }
        Long i = zfe.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // f13
    public final boolean Z() {
        return true;
    }

    @Override // f13
    public final long a() {
        return 0L;
    }

    @Override // f13
    public final boolean b() {
        return false;
    }

    @Override // f13
    public final boolean d() {
        e eVar = this.a.l1;
        if (eVar instanceof rx1) {
            return ((rx1) eVar).f8();
        }
        return false;
    }

    @Override // f13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // f13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final boolean g() {
        return false;
    }

    @Override // f13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // f13
    public final boolean k() {
        return true;
    }

    @Override // f13
    public final boolean m() {
        return false;
    }

    @Override // f13
    public final boolean n(int i) {
        e eVar = this.a.l1;
        if (!(eVar instanceof rx1) || !((rx1) eVar).U4()) {
            return false;
        }
        if (mfe.h(mfe.w0).p()) {
            return true;
        }
        return ((rx1) eVar).j() != null && zfe.D(((rx1) eVar).j());
    }

    @Override // f13
    public final boolean s() {
        return false;
    }

    @Override // f13
    public final void x(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = mfe.h(mfe.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        i54 i54Var = this.a;
        kq7.w1(i54Var.a).C5(emojiStatus, null);
        e34 e34Var = new e34(this, tL_emojiStatusEmpty, (byte) 1);
        if (document != null) {
            new x51((FrameLayout) i54Var.b, i54Var.K0).r(document, qo6.M0(2131745101, null), qo6.M0(2131743334, null), e34Var).j();
            return;
        }
        i51 i51Var = new i51(i54Var.getContext(), i54Var.K0);
        i51Var.b.setText(qo6.M0(2131745851, null));
        i51Var.a.setImageResource(R.drawable.msg_settings_premium);
        o51 o51Var = new o51(i54Var.K0, i54Var.getContext(), true);
        o51Var.b = e34Var;
        i51Var.setButton(o51Var);
        q51.f((FrameLayout) i54Var.b, i51Var, 1500).j();
    }

    @Override // f13
    public final boolean z() {
        return true;
    }

    @Override // f13
    public final void R() {
    }

    @Override // f13
    public final void T() {
    }

    @Override // f13
    public final void v() {
    }

    @Override // f13
    public final void w() {
    }

    @Override // f13
    public final void B(String str) {
    }

    @Override // f13
    public final void I(TLRPC.Document document) {
    }

    @Override // f13
    public final void O(ppa ppaVar) {
    }

    @Override // f13
    public final void W(String str) {
    }

    @Override // f13
    public final void p(String str) {
    }

    @Override // f13
    public final void r(TLRPC.Document document) {
    }

    @Override // f13
    public final void u(TLRPC.Document document) {
    }

    @Override // f13
    public final void P(Object obj, Object obj2) {
    }

    @Override // f13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // f13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // f13
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override // f13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // f13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
