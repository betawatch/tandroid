// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cxb implements l03 {
    public final /* synthetic */ gxb a;

    public cxb(gxb gxbVar) {
        this.a = gxbVar;
    }

    @Override // l03
    public final ug7 B() {
        return null;
    }

    @Override // l03
    public final boolean D() {
        return false;
    }

    @Override // l03
    public final void E(TLRPC.Document document) {
        gxb gxbVar = this.a;
        exb exbVar = gxbVar.c;
        if (exbVar != null) {
            e parentFragment = exbVar.getParentFragment();
            if (parentFragment instanceof zw1) {
                ((zw1) parentFragment).Cb(document);
                gxbVar.c.setFieldText("");
            }
        }
    }

    @Override // l03
    public final boolean F() {
        return false;
    }

    @Override // l03
    public final boolean G(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return ztc.h(ztc.w0).p();
    }

    @Override // l03
    public final String I(boolean z) {
        return null;
    }

    @Override // l03
    public final void J(TLRPC.Document document) {
        exb exbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ug7.U(document));
        valueOf.setSpan(new cn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!cm.g(valueOf) || (exbVar = this.a.c) == null) {
            return;
        }
        d51.b0(exbVar.getParentFragment()).i(on6.M0(2131751143, null)).j();
    }

    @Override // l03
    public final boolean K() {
        return false;
    }

    @Override // l03
    public final y56 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // l03
    public final boolean Q() {
        return false;
    }

    @Override // l03
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // l03
    public final Boolean W(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.I || !ztc.h(ztc.w0).p() || (f = ztc.h(ztc.w0).f()) == null) {
            return null;
        }
        Long i = muc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // l03
    public final boolean X() {
        return true;
    }

    @Override // l03
    public final long a() {
        return 0L;
    }

    @Override // l03
    public final boolean b() {
        return false;
    }

    @Override // l03
    public final boolean d() {
        exb exbVar = this.a.c;
        if (exbVar == null) {
            return false;
        }
        e parentFragment = exbVar.getParentFragment();
        if (parentFragment instanceof zw1) {
            return ((zw1) parentFragment).a8();
        }
        return false;
    }

    @Override // l03
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // l03
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // l03
    public final boolean h() {
        return false;
    }

    @Override // l03
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // l03
    public final boolean l() {
        return true;
    }

    @Override // l03
    public final boolean n() {
        return false;
    }

    @Override // l03
    public final boolean o(int i) {
        exb exbVar = this.a.c;
        if (exbVar == null) {
            return false;
        }
        e parentFragment = exbVar.getParentFragment();
        if (!(parentFragment instanceof zw1)) {
            return false;
        }
        zw1 zw1Var = (zw1) parentFragment;
        if (!zw1Var.T4()) {
            return false;
        }
        if (ztc.h(ztc.w0).p()) {
            return true;
        }
        return zw1Var.j() != null && muc.D(zw1Var.j());
    }

    @Override // l03
    public final boolean s() {
        return false;
    }

    @Override // l03
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        gxb gxbVar = this.a;
        f6c f6cVar = gxbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ztc.h(ztc.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ep7.s1(gxbVar.a).w5(emojiStatus, null);
        hob hobVar = new hob(this, tL_emojiStatusEmpty, (byte) 15);
        exb exbVar = gxbVar.c;
        e parentFragment = exbVar == null ? null : exbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                d51.b0(parentFragment).r(document, on6.M0(2131745143, null), on6.M0(2131743407, null), hobVar).j();
                return;
            }
            o41 o41Var = new o41(gxbVar.getContext(), f6cVar);
            o41Var.b.setText(on6.M0(2131745893, null));
            o41Var.a.setImageResource(R.drawable.msg_settings_premium);
            u41 u41Var = new u41(f6cVar, gxbVar.getContext(), true);
            u41Var.b = hobVar;
            o41Var.setButton(u41Var);
            w41.g(parentFragment, o41Var, 1500).j();
        }
    }

    @Override // l03
    public final boolean y() {
        return true;
    }

    @Override // l03
    public final void R() {
    }

    @Override // l03
    public final void S() {
    }

    @Override // l03
    public final void u() {
    }

    @Override // l03
    public final void v() {
    }

    @Override // l03
    public final void A(String str) {
    }

    @Override // l03
    public final void H(TLRPC.Document document) {
    }

    @Override // l03
    public final void O(goa goaVar) {
    }

    @Override // l03
    public final void V(String str) {
    }

    @Override // l03
    public final void q(String str) {
    }

    @Override // l03
    public final void r(TLRPC.Document document) {
    }

    @Override // l03
    public final void t(TLRPC.Document document) {
    }

    @Override // l03
    public final void P(Object obj, Object obj2) {
    }

    @Override // l03
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // l03
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // l03
    public final void m(CharSequence charSequence, String str, py1 py1Var) {
    }

    @Override // l03
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // l03
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
