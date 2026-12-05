// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fmb implements my2 {
    public final /* synthetic */ jmb a;

    public fmb(jmb jmbVar) {
        this.a = jmbVar;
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
        return nic.h(nic.t0).p();
    }

    @Override // my2
    public final String E(boolean z) {
        return null;
    }

    @Override // my2
    public final void H(TLRPC.Document document) {
        hmb hmbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(e97.U(document));
        valueOf.setSpan(new pm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!pl.g(valueOf) || (hmbVar = this.a.c) == null) {
            return;
        }
        c41.b0(hmbVar.getParentFragment()).i(ag6.M0(2131751141, null)).j();
    }

    @Override // my2
    public final boolean I() {
        return false;
    }

    @Override // my2
    public final ny5 J(ViewGroup viewGroup) {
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
        if (this.a.F || !nic.h(nic.t0).p() || (f = nic.h(nic.t0).f()) == null) {
            return null;
        }
        Long i = bjc.i(f);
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
        hmb hmbVar = this.a.c;
        if (hmbVar == null) {
            return false;
        }
        e parentFragment = hmbVar.getParentFragment();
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
        hmb hmbVar = this.a.c;
        if (hmbVar == null) {
            return false;
        }
        e parentFragment = hmbVar.getParentFragment();
        if (!(parentFragment instanceof bw1)) {
            return false;
        }
        bw1 bw1Var = (bw1) parentFragment;
        if (!bw1Var.N4()) {
            return false;
        }
        if (nic.h(nic.t0).p()) {
            return true;
        }
        return bw1Var.h() != null && bjc.D(bw1Var.h());
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        jmb jmbVar = this.a;
        hvb hvbVar = jmbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = nic.h(nic.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        kh7.s1(jmbVar.a).w5(emojiStatus, null);
        xdb xdbVar = new xdb(this, tL_emojiStatusEmpty, (byte) 19);
        hmb hmbVar = jmbVar.c;
        e parentFragment = hmbVar == null ? null : hmbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                c41.b0(parentFragment).r(document, ag6.M0(2131745217, null), ag6.M0(2131743481, null), xdbVar).j();
                return;
            }
            m31 m31Var = new m31(jmbVar.getContext(), hvbVar);
            m31Var.b.setText(ag6.M0(2131745961, null));
            m31Var.a.setImageResource(R.drawable.msg_settings_premium);
            s31 s31Var = new s31(hvbVar, jmbVar.getContext(), true);
            s31Var.b = xdbVar;
            m31Var.setButton(s31Var);
            u31.g(parentFragment, m31Var, 1500).j();
        }
    }

    @Override // my2
    public final boolean t() {
        return true;
    }

    @Override // my2
    public final e97 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
        jmb jmbVar = this.a;
        hmb hmbVar = jmbVar.c;
        if (hmbVar != null) {
            e parentFragment = hmbVar.getParentFragment();
            if (parentFragment instanceof bw1) {
                ((bw1) parentFragment).yb(document);
                jmbVar.c.setFieldText("");
            }
        }
    }

    @Override // my2
    public final void D(TLRPC.Document document) {
    }

    @Override // my2
    public final void K(dea deaVar) {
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
    public final void w(String str) {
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
    public final void F(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
