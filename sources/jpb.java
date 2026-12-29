// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jpb implements my2 {
    public final /* synthetic */ mpb a;

    public jpb(mpb mpbVar) {
        this.a = mpbVar;
    }

    @Override // my2
    public final boolean A0() {
        return false;
    }

    @Override // my2
    public final boolean C1() {
        return false;
    }

    @Override // my2
    public final void E0(TLRPC.Document document) {
        mpb mpbVar = this.a;
        kpb kpbVar = mpbVar.c;
        if (kpbVar != null) {
            e parentFragment = kpbVar.getParentFragment();
            if (parentFragment instanceof yv1) {
                ((yv1) parentFragment).Jb(document);
                mpbVar.c.setFieldText("");
            }
        }
    }

    @Override // my2
    public final boolean F0() {
        return false;
    }

    @Override // my2
    public final boolean G() {
        return false;
    }

    @Override // my2
    public final boolean J0(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return t9f.h(t9f.w0).p();
    }

    @Override // my2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // my2
    public final long a() {
        return 0L;
    }

    @Override // my2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // my2
    public final boolean e() {
        kpb kpbVar = this.a.c;
        if (kpbVar == null) {
            return false;
        }
        e parentFragment = kpbVar.getParentFragment();
        if (parentFragment instanceof yv1) {
            return ((yv1) parentFragment).f8();
        }
        return false;
    }

    @Override // my2
    public final void f0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        mpb mpbVar = this.a;
        ule uleVar = mpbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        k2d f = t9f.h(t9f.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        mk7.w1(mpbVar.a).A5(emojiStatus, null);
        ufb ufbVar = new ufb(this, tL_emojiStatusEmpty, (byte) 25);
        kpb kpbVar = mpbVar.c;
        e parentFragment = kpbVar == null ? null : kpbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                v41.b0(parentFragment).r(document, fj6.M0(2131745068, null), fj6.M0(2131743300, null), ufbVar).j();
                return;
            }
            g41 g41Var = new g41(mpbVar.getContext(), uleVar);
            g41Var.b.setText(fj6.M0(2131745818, null));
            g41Var.a.setImageResource(R.drawable.msg_settings_premium);
            m41 m41Var = new m41(uleVar, mpbVar.getContext(), true);
            m41Var.b = ufbVar;
            g41Var.setButton(m41Var);
            o41.g(parentFragment, g41Var, 1500).j();
        }
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // my2
    public final void h1(TLRPC.Document document) {
        kpb kpbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(dc7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!nm.g(valueOf) || (kpbVar = this.a.c) == null) {
            return;
        }
        v41.b0(kpbVar.getParentFragment()).i(fj6.M0(2131751107, null)).j();
    }

    @Override // my2
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean i1() {
        return false;
    }

    @Override // my2
    public final Boolean j2(TLRPC.Document document) {
        k2d f;
        if (this.a.I || !t9f.h(t9f.w0).p() || (f = t9f.h(t9f.w0).f()) == null) {
            return null;
        }
        Long h = faf.h(f);
        return Boolean.valueOf(document != null && (h == null || h.longValue() != document.id));
    }

    @Override // my2
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean m() {
        return false;
    }

    @Override // my2
    public final boolean m0() {
        return true;
    }

    @Override // my2
    public final boolean m2() {
        return true;
    }

    @Override // my2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // my2
    public final boolean q() {
        return true;
    }

    @Override // my2
    public final boolean s() {
        return false;
    }

    @Override // my2
    public final boolean v(int i) {
        kpb kpbVar = this.a.c;
        if (kpbVar == null) {
            return false;
        }
        e parentFragment = kpbVar.getParentFragment();
        if (!(parentFragment instanceof yv1)) {
            return false;
        }
        yv1 yv1Var = (yv1) parentFragment;
        if (!yv1Var.U4()) {
            return false;
        }
        if (t9f.h(t9f.w0).p()) {
            return true;
        }
        return yv1Var.i() != null && faf.D(yv1Var.i());
    }

    @Override // my2
    public final dc7 z0() {
        return null;
    }

    @Override // my2
    public final void I1() {
    }

    @Override // my2
    public final void M() {
    }

    @Override // my2
    public final void U() {
    }

    @Override // my2
    public final void U1() {
    }

    @Override // my2
    public final void B(String str) {
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void I(TLRPC.Document document) {
    }

    @Override // my2
    public final void X0(TLRPC.Document document) {
    }

    @Override // my2
    public final void c2(String str) {
    }

    @Override // my2
    public final void q1(hha hhaVar) {
    }

    @Override // my2
    public final void t0(String str) {
    }

    @Override // my2
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // my2
    public final void y(oac oacVar, boolean z) {
    }

    @Override // my2
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override // my2
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
