// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ezb implements n13 {
    public final /* synthetic */ izb a;

    public ezb(izb izbVar) {
        this.a = izbVar;
    }

    @Override // n13
    public final fi7 B() {
        return null;
    }

    @Override // n13
    public final boolean D() {
        return false;
    }

    @Override // n13
    public final void E(TLRPC.Document document) {
        izb izbVar = this.a;
        gzb gzbVar = izbVar.c;
        if (gzbVar != null) {
            e parentFragment = gzbVar.getParentFragment();
            if (parentFragment instanceof yx1) {
                ((yx1) parentFragment).Fb(document);
                izbVar.c.setFieldText("");
            }
        }
    }

    @Override // n13
    public final boolean F() {
        return false;
    }

    @Override // n13
    public final boolean G(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return hwc.h(hwc.w0).p();
    }

    @Override // n13
    public final String I(boolean z) {
        return null;
    }

    @Override // n13
    public final void K(TLRPC.Document document) {
        gzb gzbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fi7.V(document));
        valueOf.setSpan(new co(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!cn.g(valueOf) || (gzbVar = this.a.c) == null) {
            return;
        }
        d61.b0(gzbVar.getParentFragment()).i(xo6.M0(2131751107, null)).j();
    }

    @Override // n13
    public final boolean M() {
        return false;
    }

    @Override // n13
    public final g76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // n13
    public final boolean Q() {
        return false;
    }

    @Override // n13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.I || !hwc.h(hwc.w0).p() || (f = hwc.h(hwc.w0).f()) == null) {
            return null;
        }
        Long i = uwc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // n13
    public final boolean Y() {
        return true;
    }

    @Override // n13
    public final long a() {
        return 0L;
    }

    @Override // n13
    public final boolean b() {
        return false;
    }

    @Override // n13
    public final boolean d() {
        gzb gzbVar = this.a.c;
        if (gzbVar == null) {
            return false;
        }
        e parentFragment = gzbVar.getParentFragment();
        if (parentFragment instanceof yx1) {
            return ((yx1) parentFragment).b8();
        }
        return false;
    }

    @Override // n13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // n13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final boolean h() {
        return false;
    }

    @Override // n13
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // n13
    public final boolean l() {
        return true;
    }

    @Override // n13
    public final boolean n() {
        return false;
    }

    @Override // n13
    public final boolean o(int i) {
        gzb gzbVar = this.a.c;
        if (gzbVar == null) {
            return false;
        }
        e parentFragment = gzbVar.getParentFragment();
        if (!(parentFragment instanceof yx1)) {
            return false;
        }
        yx1 yx1Var = (yx1) parentFragment;
        if (!yx1Var.T4()) {
            return false;
        }
        if (hwc.h(hwc.w0).p()) {
            return true;
        }
        return yx1Var.j() != null && uwc.D(yx1Var.j());
    }

    @Override // n13
    public final boolean s() {
        return false;
    }

    @Override // n13
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        izb izbVar = this.a;
        h8c h8cVar = izbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = hwc.h(hwc.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        pq7.v1(izbVar.a).A5(emojiStatus, null);
        rpb rpbVar = new rpb(this, tL_emojiStatusEmpty, (byte) 25);
        gzb gzbVar = izbVar.c;
        e parentFragment = gzbVar == null ? null : gzbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                d61.b0(parentFragment).r(document, xo6.M0(2131745098, null), xo6.M0(2131743331, null), rpbVar).j();
                return;
            }
            o51 o51Var = new o51(izbVar.getContext(), h8cVar);
            o51Var.b.setText(xo6.M0(2131745848, null));
            o51Var.a.setImageResource(R.drawable.msg_settings_premium);
            u51 u51Var = new u51(h8cVar, izbVar.getContext(), true);
            u51Var.b = rpbVar;
            o51Var.setButton(u51Var);
            w51.g(parentFragment, o51Var, 1500).j();
        }
    }

    @Override // n13
    public final boolean y() {
        return true;
    }

    @Override // n13
    public final void R() {
    }

    @Override // n13
    public final void S() {
    }

    @Override // n13
    public final void u() {
    }

    @Override // n13
    public final void v() {
    }

    @Override // n13
    public final void A(String str) {
    }

    @Override // n13
    public final void H(TLRPC.Document document) {
    }

    @Override // n13
    public final void O(xpa xpaVar) {
    }

    @Override // n13
    public final void V(String str) {
    }

    @Override // n13
    public final void q(String str) {
    }

    @Override // n13
    public final void r(TLRPC.Document document) {
    }

    @Override // n13
    public final void t(TLRPC.Document document) {
    }

    @Override // n13
    public final void P(Object obj, Object obj2) {
    }

    @Override // n13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // n13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // n13
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }

    @Override // n13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // n13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
