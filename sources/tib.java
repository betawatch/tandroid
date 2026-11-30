// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tib implements ax2 {
    public final /* synthetic */ xib a;

    public tib(xib xibVar) {
        this.a = xibVar;
    }

    @Override // ax2
    public final boolean A() {
        return false;
    }

    @Override // ax2
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return wec.h(wec.t0).p();
    }

    @Override // ax2
    public final String E(boolean z) {
        return null;
    }

    @Override // ax2
    public final void G(TLRPC.Document document) {
        vib vibVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a77.U(document));
        valueOf.setSpan(new hm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!hl.g(valueOf) || (vibVar = this.a.c) == null) {
            return;
        }
        e31.b0(vibVar.getParentFragment()).i(xd6.M0(2131751141, null)).j();
    }

    @Override // ax2
    public final boolean H() {
        return false;
    }

    @Override // ax2
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ax2
    public final boolean M() {
        return false;
    }

    @Override // ax2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.F || !wec.h(wec.t0).p() || (f = wec.h(wec.t0).f()) == null) {
            return null;
        }
        Long i = jfc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ax2
    public final boolean U() {
        return true;
    }

    @Override // ax2
    public final long a() {
        return 0L;
    }

    @Override // ax2
    public final boolean b() {
        return false;
    }

    @Override // ax2
    public final boolean c() {
        vib vibVar = this.a.c;
        if (vibVar == null) {
            return false;
        }
        e parentFragment = vibVar.getParentFragment();
        if (parentFragment instanceof cv1) {
            return ((cv1) parentFragment).V7();
        }
        return false;
    }

    @Override // ax2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ax2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final boolean f() {
        return false;
    }

    @Override // ax2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ax2
    public final boolean h() {
        return true;
    }

    @Override // ax2
    public final boolean i() {
        return false;
    }

    @Override // ax2
    public final boolean j(int i) {
        vib vibVar = this.a.c;
        if (vibVar == null) {
            return false;
        }
        e parentFragment = vibVar.getParentFragment();
        if (!(parentFragment instanceof cv1)) {
            return false;
        }
        cv1 cv1Var = (cv1) parentFragment;
        if (!cv1Var.M4()) {
            return false;
        }
        if (wec.h(wec.t0).p()) {
            return true;
        }
        return cv1Var.i() != null && jfc.D(cv1Var.i());
    }

    @Override // ax2
    public final boolean n() {
        return false;
    }

    @Override // ax2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        xib xibVar = this.a;
        trb trbVar = xibVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = wec.h(wec.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ef7.s1(xibVar.a).v5(emojiStatus, null);
        pcb pcbVar = new pcb((Object) this, tL_emojiStatusEmpty, (byte) 7);
        vib vibVar = xibVar.c;
        e parentFragment = vibVar == null ? null : vibVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                e31.b0(parentFragment).r(document, xd6.M0(2131745265, null), xd6.M0(2131743532, null), pcbVar).j();
                return;
            }
            o21 o21Var = new o21(xibVar.getContext(), trbVar);
            o21Var.b.setText(xd6.M0(2131746006, null));
            o21Var.a.setImageResource(R.drawable.msg_settings_premium);
            u21 u21Var = new u21(trbVar, xibVar.getContext(), true);
            u21Var.b = pcbVar;
            o21Var.setButton(u21Var);
            w21.g(parentFragment, o21Var, 1500).j();
        }
    }

    @Override // ax2
    public final boolean u() {
        return true;
    }

    @Override // ax2
    public final a77 x() {
        return null;
    }

    @Override // ax2
    public final boolean y() {
        return false;
    }

    @Override // ax2
    public final void z(TLRPC.Document document) {
        xib xibVar = this.a;
        vib vibVar = xibVar.c;
        if (vibVar != null) {
            e parentFragment = vibVar.getParentFragment();
            if (parentFragment instanceof cv1) {
                ((cv1) parentFragment).xb(document);
                xibVar.c.setFieldText("");
            }
        }
    }

    @Override // ax2
    public final void D(TLRPC.Document document) {
    }

    @Override // ax2
    public final void K(dba dbaVar) {
    }

    @Override // ax2
    public final void N() {
    }

    @Override // ax2
    public final void O() {
    }

    @Override // ax2
    public final void S(String str) {
    }

    @Override // ax2
    public final void l(String str) {
    }

    @Override // ax2
    public final void m(TLRPC.Document document) {
    }

    @Override // ax2
    public final void o(TLRPC.Document document) {
    }

    @Override // ax2
    public final void p() {
    }

    @Override // ax2
    public final void q() {
    }

    @Override // ax2
    public final void w(String str) {
    }

    @Override // ax2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ax2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ax2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ax2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // ax2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ax2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
