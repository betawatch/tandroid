// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s14 implements my2 {
    public final /* synthetic */ f24 a;

    public s14(f24 f24Var) {
        this.a = f24Var;
    }

    @Override // my2
    public final boolean A0() {
        return false;
    }

    @Override // my2
    public final boolean C1() {
        return false;
    }

    @Override // my2
    public final void E0(TLRPC.Document document) {
        f24 f24Var = this.a;
        e eVar = f24Var.l1;
        if (eVar instanceof yv1) {
            ((yv1) eVar).Jb(document);
        }
        f24Var.C0();
        f24Var.dismiss();
    }

    @Override // my2
    public final boolean F0() {
        return false;
    }

    @Override // my2
    public final boolean G() {
        return false;
    }

    @Override // my2
    public final boolean J0(TLRPC.Document document) {
        return t9f.h(t9f.w0).p() && dc7.T2(document);
    }

    @Override // my2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // my2
    public final long a() {
        return 0L;
    }

    @Override // my2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // my2
    public final boolean e() {
        e eVar = this.a.l1;
        if (eVar instanceof yv1) {
            return ((yv1) eVar).f8();
        }
        return false;
    }

    @Override // my2
    public final void f0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        k2d f = t9f.h(t9f.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        f24 f24Var = this.a;
        mk7.w1(f24Var.a).A5(emojiStatus, null);
        c04 c04Var = new c04(this, tL_emojiStatusEmpty, (byte) 1);
        if (document != null) {
            new v41((FrameLayout) f24Var.b, f24Var.K0).r(document, fj6.M0(2131745068, null), fj6.M0(2131743300, null), c04Var).j();
            return;
        }
        g41 g41Var = new g41(f24Var.getContext(), f24Var.K0);
        g41Var.b.setText(fj6.M0(2131745818, null));
        g41Var.a.setImageResource(R.drawable.msg_settings_premium);
        m41 m41Var = new m41(f24Var.K0, f24Var.getContext(), true);
        m41Var.b = c04Var;
        g41Var.setButton(m41Var);
        o41.f((FrameLayout) f24Var.b, g41Var, 1500).j();
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // my2
    public final void h1(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(dc7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (nm.g(valueOf)) {
            f24 f24Var = this.a;
            new v41((FrameLayout) f24Var.b, f24Var.K0).i(fj6.M0(2131751107, null)).j();
        }
    }

    @Override // my2
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean i1() {
        return false;
    }

    @Override // my2
    public final Boolean j2(TLRPC.Document document) {
        k2d f;
        if (!t9f.h(t9f.w0).p() || !dc7.T2(document) || (f = t9f.h(t9f.w0).f()) == null) {
            return null;
        }
        Long h = faf.h(f);
        return Boolean.valueOf(document != null && (h == null || h.longValue() != document.id));
    }

    @Override // my2
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean m() {
        return false;
    }

    @Override // my2
    public final boolean m0() {
        return true;
    }

    @Override // my2
    public final boolean m2() {
        return true;
    }

    @Override // my2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // my2
    public final boolean q() {
        return true;
    }

    @Override // my2
    public final boolean s() {
        return false;
    }

    @Override // my2
    public final boolean v(int i) {
        e eVar = this.a.l1;
        if (!(eVar instanceof yv1) || !((yv1) eVar).U4()) {
            return false;
        }
        if (t9f.h(t9f.w0).p()) {
            return true;
        }
        return ((yv1) eVar).i() != null && faf.D(((yv1) eVar).i());
    }

    @Override // my2
    public final dc7 z0() {
        return null;
    }

    @Override // my2
    public final void I1() {
    }

    @Override // my2
    public final void M() {
    }

    @Override // my2
    public final void U() {
    }

    @Override // my2
    public final void U1() {
    }

    @Override // my2
    public final void B(String str) {
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void I(TLRPC.Document document) {
    }

    @Override // my2
    public final void X0(TLRPC.Document document) {
    }

    @Override // my2
    public final void c2(String str) {
    }

    @Override // my2
    public final void q1(hha hhaVar) {
    }

    @Override // my2
    public final void t0(String str) {
    }

    @Override // my2
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // my2
    public final void y(oac oacVar, boolean z) {
    }

    @Override // my2
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override // my2
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
