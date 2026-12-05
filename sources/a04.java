// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a04 implements my2 {
    public final /* synthetic */ p04 a;

    public a04(p04 p04Var) {
        this.a = p04Var;
    }

    @Override // my2
    public final boolean A() {
        return false;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        return nic.h(nic.t0).p() && e97.I2(document);
    }

    @Override // my2
    public final String E(boolean z) {
        return null;
    }

    @Override // my2
    public final void H(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(e97.U(document));
        valueOf.setSpan(new pm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pl.g(valueOf)) {
            p04 p04Var = this.a;
            new c41((FrameLayout) p04Var.b, p04Var.H0).i(ag6.M0(2131751141, null)).j();
        }
    }

    @Override // my2
    public final boolean I() {
        return false;
    }

    @Override // my2
    public final ny5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean M() {
        return false;
    }

    @Override // my2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!nic.h(nic.t0).p() || !e97.I2(document) || (f = nic.h(nic.t0).f()) == null) {
            return null;
        }
        Long i = bjc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // my2
    public final boolean U() {
        return true;
    }

    @Override // my2
    public final long a() {
        return 0L;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // my2
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof bw1) {
            return ((bw1) eVar).W7();
        }
        return false;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // my2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean f() {
        return false;
    }

    @Override // my2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // my2
    public final boolean h() {
        return true;
    }

    @Override // my2
    public final boolean i() {
        return false;
    }

    @Override // my2
    public final boolean j(int i) {
        e eVar = this.a.i1;
        if (!(eVar instanceof bw1) || !((bw1) eVar).N4()) {
            return false;
        }
        if (nic.h(nic.t0).p()) {
            return true;
        }
        return ((bw1) eVar).h() != null && bjc.D(((bw1) eVar).h());
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = nic.h(nic.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        p04 p04Var = this.a;
        kh7.s1(p04Var.a).w5(emojiStatus, null);
        ui3 ui3Var = new ui3(this, tL_emojiStatusEmpty, (byte) 29);
        if (document != null) {
            new c41((FrameLayout) p04Var.b, p04Var.H0).r(document, ag6.M0(2131745217, null), ag6.M0(2131743481, null), ui3Var).j();
            return;
        }
        m31 m31Var = new m31(p04Var.getContext(), p04Var.H0);
        m31Var.b.setText(ag6.M0(2131745961, null));
        m31Var.a.setImageResource(R.drawable.msg_settings_premium);
        s31 s31Var = new s31(p04Var.H0, p04Var.getContext(), true);
        s31Var.b = ui3Var;
        m31Var.setButton(s31Var);
        u31.f((FrameLayout) p04Var.b, m31Var, 1500).j();
    }

    @Override // my2
    public final boolean t() {
        return true;
    }

    @Override // my2
    public final e97 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
        p04 p04Var = this.a;
        e eVar = p04Var.i1;
        if (eVar instanceof bw1) {
            ((bw1) eVar).yb(document);
        }
        p04Var.B0();
        p04Var.dismiss();
    }

    @Override // my2
    public final void D(TLRPC.Document document) {
    }

    @Override // my2
    public final void K(dea deaVar) {
    }

    @Override // my2
    public final void N() {
    }

    @Override // my2
    public final void P() {
    }

    @Override // my2
    public final void S(String str) {
    }

    @Override // my2
    public final void l(String str) {
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
    }

    @Override // my2
    public final void o(TLRPC.Document document) {
    }

    @Override // my2
    public final void p() {
    }

    @Override // my2
    public final void q() {
    }

    @Override // my2
    public final void w(String str) {
    }

    @Override // my2
    public final void L(Object obj, Object obj2) {
    }

    @Override // my2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // my2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void F(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
