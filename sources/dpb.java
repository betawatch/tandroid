// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dpb implements gz2 {
    public final /* synthetic */ hpb a;

    public dpb(hpb hpbVar) {
        this.a = hpbVar;
    }

    @Override // gz2
    public final boolean A() {
        return false;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return ilc.h(ilc.t0).p();
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        fpb fpbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(db7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!bm.g(valueOf) || (fpbVar = this.a.c) == null) {
            return;
        }
        m41.b0(fpbVar.getParentFragment()).i(ki6.M0(2131751143, null)).j();
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final v06 G(ViewGroup viewGroup) {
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
        if (this.a.F || !ilc.h(ilc.t0).p() || (f = ilc.h(ilc.t0).f()) == null) {
            return null;
        }
        Long i = wlc.i(f);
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
        fpb fpbVar = this.a.c;
        if (fpbVar == null) {
            return false;
        }
        e parentFragment = fpbVar.getParentFragment();
        if (parentFragment instanceof gw1) {
            return ((gw1) parentFragment).T7();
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
    public final boolean j() {
        return false;
    }

    @Override // gz2
    public final boolean k(int i) {
        fpb fpbVar = this.a.c;
        if (fpbVar == null) {
            return false;
        }
        e parentFragment = fpbVar.getParentFragment();
        if (!(parentFragment instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) parentFragment;
        if (!gw1Var.M4()) {
            return false;
        }
        if (ilc.h(ilc.t0).p()) {
            return true;
        }
        return gw1Var.h() != null && wlc.D(gw1Var.h());
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        hpb hpbVar = this.a;
        cyb cybVar = hpbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ilc.h(ilc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        oj7.s1(hpbVar.a).w5(emojiStatus, null);
        cpb cpbVar = new cpb((Object) this, tL_emojiStatusEmpty, (byte) 0);
        fpb fpbVar = hpbVar.c;
        e parentFragment = fpbVar == null ? null : fpbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                m41.b0(parentFragment).r(document, ki6.M0(2131745179, null), ki6.M0(2131743443, null), cpbVar).j();
                return;
            }
            w31 w31Var = new w31(hpbVar.getContext(), cybVar);
            w31Var.b.setText(ki6.M0(2131745929, null));
            w31Var.a.setImageResource(R.drawable.msg_settings_premium);
            c41 c41Var = new c41(cybVar, hpbVar.getContext(), true);
            c41Var.b = cpbVar;
            w31Var.setButton(c41Var);
            e41.g(parentFragment, w31Var, 1500).j();
        }
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final db7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
        hpb hpbVar = this.a;
        fpb fpbVar = hpbVar.c;
        if (fpbVar != null) {
            e parentFragment = fpbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                ((gw1) parentFragment).vb(document);
                hpbVar.c.setFieldText("");
            }
        }
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(mga mgaVar) {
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
    public final void m(String str) {
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
    }

    @Override // gz2
    public final void q() {
    }

    @Override // gz2
    public final void r() {
    }

    @Override // gz2
    public final void w(String str) {
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // gz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // gz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // gz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
