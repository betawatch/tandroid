// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rkb implements my2 {
    public final /* synthetic */ vkb a;

    public rkb(vkb vkbVar) {
        this.a = vkbVar;
    }

    @Override // my2
    public final boolean A() {
        return false;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return xgc.h(xgc.t0).p();
    }

    @Override // my2
    public final String D(boolean z) {
        return null;
    }

    @Override // my2
    public final void G(TLRPC.Document document) {
        tkb tkbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s87.U(document));
        valueOf.setSpan(new om(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!ol.g(valueOf) || (tkbVar = this.a.c) == null) {
            return;
        }
        b41.b0(tkbVar.getParentFragment()).i(of6.M0(2131751141, null)).j();
    }

    @Override // my2
    public final boolean H() {
        return false;
    }

    @Override // my2
    public final by5 J(ViewGroup viewGroup) {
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
        if (this.a.F || !xgc.h(xgc.t0).p() || (f = xgc.h(xgc.t0).f()) == null) {
            return null;
        }
        Long i = lhc.i(f);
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
        tkb tkbVar = this.a.c;
        if (tkbVar == null) {
            return false;
        }
        e parentFragment = tkbVar.getParentFragment();
        if (parentFragment instanceof bw1) {
            return ((bw1) parentFragment).W7();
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
        tkb tkbVar = this.a.c;
        if (tkbVar == null) {
            return false;
        }
        e parentFragment = tkbVar.getParentFragment();
        if (!(parentFragment instanceof bw1)) {
            return false;
        }
        bw1 bw1Var = (bw1) parentFragment;
        if (!bw1Var.N4()) {
            return false;
        }
        if (xgc.h(xgc.t0).p()) {
            return true;
        }
        return bw1Var.i() != null && lhc.D(bw1Var.i());
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        vkb vkbVar = this.a;
        rtb rtbVar = vkbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = xgc.h(xgc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        yg7.s1(vkbVar.a).u5(emojiStatus, null);
        heb hebVar = new heb((Object) this, tL_emojiStatusEmpty, (byte) 8);
        tkb tkbVar = vkbVar.c;
        e parentFragment = tkbVar == null ? null : tkbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                b41.b0(parentFragment).r(document, of6.M0(2131745260, null), of6.M0(2131743526, null), hebVar).j();
                return;
            }
            l31 l31Var = new l31(vkbVar.getContext(), rtbVar);
            l31Var.b.setText(of6.M0(2131746001, null));
            l31Var.a.setImageResource(R.drawable.msg_settings_premium);
            r31 r31Var = new r31(rtbVar, vkbVar.getContext(), true);
            r31Var.b = hebVar;
            l31Var.setButton(r31Var);
            t31.g(parentFragment, l31Var, 1500).j();
        }
    }

    @Override // my2
    public final boolean t() {
        return true;
    }

    @Override // my2
    public final s87 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
        vkb vkbVar = this.a;
        tkb tkbVar = vkbVar.c;
        if (tkbVar != null) {
            e parentFragment = tkbVar.getParentFragment();
            if (parentFragment instanceof bw1) {
                ((bw1) parentFragment).yb(document);
                vkbVar.c.setFieldText("");
            }
        }
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void K(vca vcaVar) {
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
    public final void v(String str) {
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
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
