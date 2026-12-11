// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fnb implements ty2 {
    public final /* synthetic */ jnb a;

    public fnb(jnb jnbVar) {
        this.a = jnbVar;
    }

    @Override // ty2
    public final boolean B() {
        return false;
    }

    @Override // ty2
    public final boolean C(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return djc.h(djc.t0).p();
    }

    @Override // ty2
    public final String E(boolean z) {
        return null;
    }

    @Override // ty2
    public final void G(TLRPC.Document document) {
        hnb hnbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ca7.U(document));
        valueOf.setSpan(new an(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!am.g(valueOf) || (hnbVar = this.a.c) == null) {
            return;
        }
        m41.b0(hnbVar.getParentFragment()).i(jh6.M0(2131751143, null)).j();
    }

    @Override // ty2
    public final boolean H() {
        return false;
    }

    @Override // ty2
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ty2
    public final boolean M() {
        return false;
    }

    @Override // ty2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.F || !djc.h(djc.t0).p() || (f = djc.h(djc.t0).f()) == null) {
            return null;
        }
        Long i = rjc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ty2
    public final boolean U() {
        return true;
    }

    @Override // ty2
    public final long a() {
        return 0L;
    }

    @Override // ty2
    public final boolean b() {
        return false;
    }

    @Override // ty2
    public final boolean c() {
        hnb hnbVar = this.a.c;
        if (hnbVar == null) {
            return false;
        }
        e parentFragment = hnbVar.getParentFragment();
        if (parentFragment instanceof hw1) {
            return ((hw1) parentFragment).X7();
        }
        return false;
    }

    @Override // ty2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ty2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final boolean f() {
        return false;
    }

    @Override // ty2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ty2
    public final boolean h() {
        return true;
    }

    @Override // ty2
    public final boolean i() {
        return false;
    }

    @Override // ty2
    public final boolean j(int i) {
        hnb hnbVar = this.a.c;
        if (hnbVar == null) {
            return false;
        }
        e parentFragment = hnbVar.getParentFragment();
        if (!(parentFragment instanceof hw1)) {
            return false;
        }
        hw1 hw1Var = (hw1) parentFragment;
        if (!hw1Var.O4()) {
            return false;
        }
        if (djc.h(djc.t0).p()) {
            return true;
        }
        return hw1Var.i() != null && rjc.D(hw1Var.i());
    }

    @Override // ty2
    public final boolean n() {
        return false;
    }

    @Override // ty2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        jnb jnbVar = this.a;
        ewb ewbVar = jnbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = djc.h(djc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        li7.s1(jnbVar.a).w5(emojiStatus, null);
        sdb sdbVar = new sdb(this, tL_emojiStatusEmpty, (byte) 29);
        hnb hnbVar = jnbVar.c;
        e parentFragment = hnbVar == null ? null : hnbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                m41.b0(parentFragment).r(document, jh6.M0(2131745195, null), jh6.M0(2131743459, null), sdbVar).j();
                return;
            }
            w31 w31Var = new w31(jnbVar.getContext(), ewbVar);
            w31Var.b.setText(jh6.M0(2131745945, null));
            w31Var.a.setImageResource(R.drawable.msg_settings_premium);
            c41 c41Var = new c41(ewbVar, jnbVar.getContext(), true);
            c41Var.b = sdbVar;
            w31Var.setButton(c41Var);
            e41.g(parentFragment, w31Var, 1500).j();
        }
    }

    @Override // ty2
    public final boolean t() {
        return true;
    }

    @Override // ty2
    public final ca7 x() {
        return null;
    }

    @Override // ty2
    public final boolean y() {
        return false;
    }

    @Override // ty2
    public final void z(TLRPC.Document document) {
        jnb jnbVar = this.a;
        hnb hnbVar = jnbVar.c;
        if (hnbVar != null) {
            e parentFragment = hnbVar.getParentFragment();
            if (parentFragment instanceof hw1) {
                ((hw1) parentFragment).zb(document);
                jnbVar.c.setFieldText("");
            }
        }
    }

    @Override // ty2
    public final void D(TLRPC.Document document) {
    }

    @Override // ty2
    public final void J(bfa bfaVar) {
    }

    @Override // ty2
    public final void N() {
    }

    @Override // ty2
    public final void P() {
    }

    @Override // ty2
    public final void S(String str) {
    }

    @Override // ty2
    public final void l(String str) {
    }

    @Override // ty2
    public final void m(TLRPC.Document document) {
    }

    @Override // ty2
    public final void o(TLRPC.Document document) {
    }

    @Override // ty2
    public final void p() {
    }

    @Override // ty2
    public final void q() {
    }

    @Override // ty2
    public final void v(String str) {
    }

    @Override // ty2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ty2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ty2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ty2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override // ty2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ty2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
