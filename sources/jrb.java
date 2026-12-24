// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jrb implements dz2 {
    public final /* synthetic */ nrb a;

    public jrb(nrb nrbVar) {
        this.a = nrbVar;
    }

    @Override // dz2
    public final void A(TLRPC.Document document) {
        nrb nrbVar = this.a;
        lrb lrbVar = nrbVar.c;
        if (lrbVar != null) {
            e parentFragment = lrbVar.getParentFragment();
            if (parentFragment instanceof zv1) {
                ((zv1) parentFragment).xb(document);
                nrbVar.c.setFieldText("");
            }
        }
    }

    @Override // dz2
    public final boolean B() {
        return false;
    }

    @Override // dz2
    public final boolean C(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return znc.h(znc.t0).p();
    }

    @Override // dz2
    public final String E(boolean z) {
        return null;
    }

    @Override // dz2
    public final void G(TLRPC.Document document) {
        lrb lrbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fc7.V(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!bm.g(valueOf) || (lrbVar = this.a.c) == null) {
            return;
        }
        j41.b0(lrbVar.getParentFragment()).i(wi6.M0(2131751140, null)).j();
    }

    @Override // dz2
    public final boolean H() {
        return false;
    }

    @Override // dz2
    public final g16 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // dz2
    public final boolean M() {
        return false;
    }

    @Override // dz2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.F || !znc.h(znc.t0).p() || (f = znc.h(znc.t0).f()) == null) {
            return null;
        }
        Long i = moc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // dz2
    public final boolean U() {
        return true;
    }

    @Override // dz2
    public final long a() {
        return 0L;
    }

    @Override // dz2
    public final boolean b() {
        return false;
    }

    @Override // dz2
    public final boolean c() {
        lrb lrbVar = this.a.c;
        if (lrbVar == null) {
            return false;
        }
        e parentFragment = lrbVar.getParentFragment();
        if (parentFragment instanceof zv1) {
            return ((zv1) parentFragment).U7();
        }
        return false;
    }

    @Override // dz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // dz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final boolean f() {
        return false;
    }

    @Override // dz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // dz2
    public final boolean h() {
        return true;
    }

    @Override // dz2
    public final boolean j() {
        return false;
    }

    @Override // dz2
    public final boolean k(int i) {
        lrb lrbVar = this.a.c;
        if (lrbVar == null) {
            return false;
        }
        e parentFragment = lrbVar.getParentFragment();
        if (!(parentFragment instanceof zv1)) {
            return false;
        }
        zv1 zv1Var = (zv1) parentFragment;
        if (!zv1Var.M4()) {
            return false;
        }
        if (znc.h(znc.t0).p()) {
            return true;
        }
        return zv1Var.i() != null && moc.D(zv1Var.i());
    }

    @Override // dz2
    public final boolean o() {
        return false;
    }

    @Override // dz2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        nrb nrbVar = this.a;
        k0c k0cVar = nrbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = znc.h(znc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        pk7.u1(nrbVar.a).y5(emojiStatus, null);
        ijb ijbVar = new ijb((Object) this, tL_emojiStatusEmpty, (byte) 11);
        lrb lrbVar = nrbVar.c;
        e parentFragment = lrbVar == null ? null : lrbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                j41.b0(parentFragment).r(document, wi6.M0(2131745129, null), wi6.M0(2131743362, null), ijbVar).j();
                return;
            }
            t31 t31Var = new t31(nrbVar.getContext(), k0cVar);
            t31Var.b.setText(wi6.M0(2131745879, null));
            t31Var.a.setImageResource(R.drawable.msg_settings_premium);
            z31 z31Var = new z31(k0cVar, nrbVar.getContext(), true);
            z31Var.b = ijbVar;
            t31Var.setButton(z31Var);
            b41.g(parentFragment, t31Var, 1500).j();
        }
    }

    @Override // dz2
    public final boolean u() {
        return true;
    }

    @Override // dz2
    public final fc7 y() {
        return null;
    }

    @Override // dz2
    public final boolean z() {
        return false;
    }

    @Override // dz2
    public final void N() {
    }

    @Override // dz2
    public final void P() {
    }

    @Override // dz2
    public final void q() {
    }

    @Override // dz2
    public final void r() {
    }

    @Override // dz2
    public final void D(TLRPC.Document document) {
    }

    @Override // dz2
    public final void K(iia iiaVar) {
    }

    @Override // dz2
    public final void S(String str) {
    }

    @Override // dz2
    public final void m(String str) {
    }

    @Override // dz2
    public final void n(TLRPC.Document document) {
    }

    @Override // dz2
    public final void p(TLRPC.Document document) {
    }

    @Override // dz2
    public final void w(String str) {
    }

    @Override // dz2
    public final void L(Object obj, Object obj2) {
    }

    @Override // dz2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // dz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // dz2
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
    }

    @Override // dz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // dz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
