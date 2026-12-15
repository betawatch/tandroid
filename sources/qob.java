// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qob implements gz2 {
    public final /* synthetic */ uob a;

    public qob(uob uobVar) {
        this.a = uobVar;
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
        return wkc.h(wkc.t0).p();
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        sob sobVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(xa7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!bm.g(valueOf) || (sobVar = this.a.c) == null) {
            return;
        }
        m41.b0(sobVar.getParentFragment()).i(fi6.M0(2131751143, null)).j();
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
        if (this.a.F || !wkc.h(wkc.t0).p() || (f = wkc.h(wkc.t0).f()) == null) {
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
        sob sobVar = this.a.c;
        if (sobVar == null) {
            return false;
        }
        e parentFragment = sobVar.getParentFragment();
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
    public final boolean i() {
        return false;
    }

    @Override // gz2
    public final boolean j(int i) {
        sob sobVar = this.a.c;
        if (sobVar == null) {
            return false;
        }
        e parentFragment = sobVar.getParentFragment();
        if (!(parentFragment instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) parentFragment;
        if (!gw1Var.M4()) {
            return false;
        }
        if (wkc.h(wkc.t0).p()) {
            return true;
        }
        return gw1Var.h() != null && klc.D(gw1Var.h());
    }

    @Override // gz2
    public final boolean n() {
        return false;
    }

    @Override // gz2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        uob uobVar = this.a;
        rxb rxbVar = uobVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = wkc.h(wkc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ij7.s1(uobVar.a).w5(emojiStatus, null);
        efb efbVar = new efb(this, tL_emojiStatusEmpty, (byte) 29);
        sob sobVar = uobVar.c;
        e parentFragment = sobVar == null ? null : sobVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                m41.b0(parentFragment).r(document, fi6.M0(2131745179, null), fi6.M0(2131743443, null), efbVar).j();
                return;
            }
            w31 w31Var = new w31(uobVar.getContext(), rxbVar);
            w31Var.b.setText(fi6.M0(2131745929, null));
            w31Var.a.setImageResource(R.drawable.msg_settings_premium);
            c41 c41Var = new c41(rxbVar, uobVar.getContext(), true);
            c41Var.b = efbVar;
            w31Var.setButton(c41Var);
            e41.g(parentFragment, w31Var, 1500).j();
        }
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
        uob uobVar = this.a;
        sob sobVar = uobVar.c;
        if (sobVar != null) {
            e parentFragment = sobVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                ((gw1) parentFragment).vb(document);
                uobVar.c.setFieldText("");
            }
        }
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
