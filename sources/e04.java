// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e04 implements ry2 {
    public final /* synthetic */ t04 a;

    public e04(t04 t04Var) {
        this.a = t04Var;
    }

    @Override // ry2
    public final boolean A(TLRPC.Document document) {
        return uic.h(uic.t0).p() && k97.I2(document);
    }

    @Override // ry2
    public final String D(boolean z) {
        return null;
    }

    @Override // ry2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(k97.U(document));
        valueOf.setSpan(new um(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (ul.g(valueOf)) {
            t04 t04Var = this.a;
            new h41((FrameLayout) t04Var.b, t04Var.H0).i(fg6.M0(2131751142, null)).j();
        }
    }

    @Override // ry2
    public final boolean H() {
        return false;
    }

    @Override // ry2
    public final sy5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ry2
    public final boolean M() {
        return false;
    }

    @Override // ry2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!uic.h(uic.t0).p() || !k97.I2(document) || (f = uic.h(uic.t0).f()) == null) {
            return null;
        }
        Long i = ijc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ry2
    public final boolean U() {
        return true;
    }

    @Override // ry2
    public final long a() {
        return 0L;
    }

    @Override // ry2
    public final boolean b() {
        return false;
    }

    @Override // ry2
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).W7();
        }
        return false;
    }

    @Override // ry2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ry2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final boolean f() {
        return false;
    }

    @Override // ry2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ry2
    public final boolean h() {
        return true;
    }

    @Override // ry2
    public final boolean i() {
        return false;
    }

    @Override // ry2
    public final boolean j(int i) {
        e eVar = this.a.i1;
        if (!(eVar instanceof gw1) || !((gw1) eVar).N4()) {
            return false;
        }
        if (uic.h(uic.t0).p()) {
            return true;
        }
        return ((gw1) eVar).i() != null && ijc.D(((gw1) eVar).i());
    }

    @Override // ry2
    public final boolean n() {
        return false;
    }

    @Override // ry2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = uic.h(uic.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        t04 t04Var = this.a;
        qh7.s1(t04Var.a).w5(emojiStatus, null);
        aj3 aj3Var = new aj3(this, tL_emojiStatusEmpty, (byte) 29);
        if (document != null) {
            new h41((FrameLayout) t04Var.b, t04Var.H0).r(document, fg6.M0(2131745218, null), fg6.M0(2131743482, null), aj3Var).j();
            return;
        }
        r31 r31Var = new r31(t04Var.getContext(), t04Var.H0);
        r31Var.b.setText(fg6.M0(2131745962, null));
        r31Var.a.setImageResource(R.drawable.msg_settings_premium);
        x31 x31Var = new x31(t04Var.H0, t04Var.getContext(), true);
        x31Var.b = aj3Var;
        r31Var.setButton(x31Var);
        z31.f((FrameLayout) t04Var.b, r31Var, 1500).j();
    }

    @Override // ry2
    public final boolean t() {
        return true;
    }

    @Override // ry2
    public final k97 w() {
        return null;
    }

    @Override // ry2
    public final boolean x() {
        return false;
    }

    @Override // ry2
    public final void y(TLRPC.Document document) {
        t04 t04Var = this.a;
        e eVar = t04Var.i1;
        if (eVar instanceof gw1) {
            ((gw1) eVar).yb(document);
        }
        t04Var.B0();
        t04Var.dismiss();
    }

    @Override // ry2
    public final boolean z() {
        return false;
    }

    @Override // ry2
    public final void B(TLRPC.Document document) {
    }

    @Override // ry2
    public final void J(oea oeaVar) {
    }

    @Override // ry2
    public final void N() {
    }

    @Override // ry2
    public final void P() {
    }

    @Override // ry2
    public final void S(String str) {
    }

    @Override // ry2
    public final void l(String str) {
    }

    @Override // ry2
    public final void m(TLRPC.Document document) {
    }

    @Override // ry2
    public final void o(TLRPC.Document document) {
    }

    @Override // ry2
    public final void p() {
    }

    @Override // ry2
    public final void q() {
    }

    @Override // ry2
    public final void v(String str) {
    }

    @Override // ry2
    public final void K(Object obj, Object obj2) {
    }

    @Override // ry2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ry2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ry2
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }

    @Override // ry2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ry2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
