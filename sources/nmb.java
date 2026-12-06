// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nmb implements ry2 {
    public final /* synthetic */ rmb a;

    public nmb(rmb rmbVar) {
        this.a = rmbVar;
    }

    @Override // ry2
    public final boolean A(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return uic.h(uic.t0).p();
    }

    @Override // ry2
    public final String D(boolean z) {
        return null;
    }

    @Override // ry2
    public final void G(TLRPC.Document document) {
        pmb pmbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(k97.U(document));
        valueOf.setSpan(new um(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!ul.g(valueOf) || (pmbVar = this.a.c) == null) {
            return;
        }
        h41.b0(pmbVar.getParentFragment()).i(fg6.M0(2131751142, null)).j();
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
        if (this.a.F || !uic.h(uic.t0).p() || (f = uic.h(uic.t0).f()) == null) {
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
        pmb pmbVar = this.a.c;
        if (pmbVar == null) {
            return false;
        }
        e parentFragment = pmbVar.getParentFragment();
        if (parentFragment instanceof gw1) {
            return ((gw1) parentFragment).W7();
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
        pmb pmbVar = this.a.c;
        if (pmbVar == null) {
            return false;
        }
        e parentFragment = pmbVar.getParentFragment();
        if (!(parentFragment instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) parentFragment;
        if (!gw1Var.N4()) {
            return false;
        }
        if (uic.h(uic.t0).p()) {
            return true;
        }
        return gw1Var.i() != null && ijc.D(gw1Var.i());
    }

    @Override // ry2
    public final boolean n() {
        return false;
    }

    @Override // ry2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        rmb rmbVar = this.a;
        nvb nvbVar = rmbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = uic.h(uic.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        qh7.s1(rmbVar.a).w5(emojiStatus, null);
        geb gebVar = new geb(this, tL_emojiStatusEmpty, (byte) 19);
        pmb pmbVar = rmbVar.c;
        e parentFragment = pmbVar == null ? null : pmbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                h41.b0(parentFragment).r(document, fg6.M0(2131745218, null), fg6.M0(2131743482, null), gebVar).j();
                return;
            }
            r31 r31Var = new r31(rmbVar.getContext(), nvbVar);
            r31Var.b.setText(fg6.M0(2131745962, null));
            r31Var.a.setImageResource(R.drawable.msg_settings_premium);
            x31 x31Var = new x31(nvbVar, rmbVar.getContext(), true);
            x31Var.b = gebVar;
            r31Var.setButton(x31Var);
            z31.g(parentFragment, r31Var, 1500).j();
        }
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
        rmb rmbVar = this.a;
        pmb pmbVar = rmbVar.c;
        if (pmbVar != null) {
            e parentFragment = pmbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                ((gw1) parentFragment).yb(document);
                rmbVar.c.setFieldText("");
            }
        }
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
