// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mhb implements yw2 {
    public final /* synthetic */ qhb a;

    public mhb(qhb qhbVar) {
        this.a = qhbVar;
    }

    @Override // yw2
    public final boolean A() {
        return false;
    }

    @Override // yw2
    public final boolean C(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return pdc.h(pdc.t0).p();
    }

    @Override // yw2
    public final String E(boolean z) {
        return null;
    }

    @Override // yw2
    public final void G(TLRPC.Document document) {
        ohb ohbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(y57.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!gl.g(valueOf) || (ohbVar = this.a.c) == null) {
            return;
        }
        e31.b0(ohbVar.getParentFragment()).i(sc6.M0(2131751141, null)).j();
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
        if (this.a.F || !pdc.h(pdc.t0).p() || (f = pdc.h(pdc.t0).f()) == null) {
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
        ohb ohbVar = this.a.c;
        if (ohbVar == null) {
            return false;
        }
        e parentFragment = ohbVar.getParentFragment();
        if (parentFragment instanceof cv1) {
            return ((cv1) parentFragment).W7();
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
        ohb ohbVar = this.a.c;
        if (ohbVar == null) {
            return false;
        }
        e parentFragment = ohbVar.getParentFragment();
        if (!(parentFragment instanceof cv1)) {
            return false;
        }
        cv1 cv1Var = (cv1) parentFragment;
        if (!cv1Var.M4()) {
            return false;
        }
        if (pdc.h(pdc.t0).p()) {
            return true;
        }
        return cv1Var.h() != null && cec.D(cv1Var.h());
    }

    @Override // yw2
    public final boolean n() {
        return false;
    }

    @Override // yw2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        qhb qhbVar = this.a;
        kqb kqbVar = qhbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = pdc.h(pdc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ce7.s1(qhbVar.a).v5(emojiStatus, null);
        pbb pbbVar = new pbb((Object) this, tL_emojiStatusEmpty, (byte) 6);
        ohb ohbVar = qhbVar.c;
        e parentFragment = ohbVar == null ? null : ohbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                e31.b0(parentFragment).r(document, sc6.M0(2131745265, null), sc6.M0(2131743532, null), pbbVar).j();
                return;
            }
            o21 o21Var = new o21(qhbVar.getContext(), kqbVar);
            o21Var.b.setText(sc6.M0(2131746006, null));
            o21Var.a.setImageResource(R.drawable.msg_settings_premium);
            u21 u21Var = new u21(kqbVar, qhbVar.getContext(), true);
            u21Var.b = pbbVar;
            o21Var.setButton(u21Var);
            w21.g(parentFragment, o21Var, 1500).j();
        }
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
        qhb qhbVar = this.a;
        ohb ohbVar = qhbVar.c;
        if (ohbVar != null) {
            e parentFragment = ohbVar.getParentFragment();
            if (parentFragment instanceof cv1) {
                ((cv1) parentFragment).xb(document);
                qhbVar.c.setFieldText("");
            }
        }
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
