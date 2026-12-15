// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bpb implements gz2 {
    public final /* synthetic */ fpb a;

    public bpb(fpb fpbVar) {
        this.a = fpbVar;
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
        return glc.h(glc.t0).p();
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        dpb dpbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(bb7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!bm.g(valueOf) || (dpbVar = this.a.c) == null) {
            return;
        }
        m41.b0(dpbVar.getParentFragment()).i(ii6.M0(2131751143, null)).j();
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final t06 G(ViewGroup viewGroup) {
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
        if (this.a.F || !glc.h(glc.t0).p() || (f = glc.h(glc.t0).f()) == null) {
            return null;
        }
        Long i = tlc.i(f);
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
        dpb dpbVar = this.a.c;
        if (dpbVar == null) {
            return false;
        }
        e parentFragment = dpbVar.getParentFragment();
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
        dpb dpbVar = this.a.c;
        if (dpbVar == null) {
            return false;
        }
        e parentFragment = dpbVar.getParentFragment();
        if (!(parentFragment instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) parentFragment;
        if (!gw1Var.M4()) {
            return false;
        }
        if (glc.h(glc.t0).p()) {
            return true;
        }
        return gw1Var.h() != null && tlc.D(gw1Var.h());
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        fpb fpbVar = this.a;
        ayb aybVar = fpbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = glc.h(glc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        mj7.s1(fpbVar.a).w5(emojiStatus, null);
        apb apbVar = new apb((Object) this, tL_emojiStatusEmpty, (byte) 0);
        dpb dpbVar = fpbVar.c;
        e parentFragment = dpbVar == null ? null : dpbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                m41.b0(parentFragment).r(document, ii6.M0(2131745179, null), ii6.M0(2131743443, null), apbVar).j();
                return;
            }
            w31 w31Var = new w31(fpbVar.getContext(), aybVar);
            w31Var.b.setText(ii6.M0(2131745929, null));
            w31Var.a.setImageResource(R.drawable.msg_settings_premium);
            c41 c41Var = new c41(aybVar, fpbVar.getContext(), true);
            c41Var.b = apbVar;
            w31Var.setButton(c41Var);
            e41.g(parentFragment, w31Var, 1500).j();
        }
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final bb7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
        fpb fpbVar = this.a;
        dpb dpbVar = fpbVar.c;
        if (dpbVar != null) {
            e parentFragment = dpbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                ((gw1) parentFragment).vb(document);
                fpbVar.c.setFieldText("");
            }
        }
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(kga kgaVar) {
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
