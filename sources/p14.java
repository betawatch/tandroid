// default package

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p14 implements vx2 {
    public final /* synthetic */ t34 a;

    public p14(t34 t34Var) {
        this.a = t34Var;
    }

    @Override // vx2
    public final void A(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof zv1) {
            ((zv1) eVar).yb(document);
        }
    }

    @Override // vx2
    public final boolean B() {
        return true;
    }

    @Override // vx2
    public final boolean D(TLRPC.Document document) {
        return true;
    }

    @Override // vx2
    public final void E(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = iu6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new zf(this, (byte) 23));
    }

    @Override // vx2
    public final String F(boolean z) {
        t34 t34Var = this.a;
        if (z) {
            aa9 adapter = t34Var.i0.getAdapter();
            y24 y24Var = t34Var.k0;
            if (adapter == y24Var) {
                return y24Var.x;
            }
            return null;
        }
        aa9 adapter2 = t34Var.Q.getAdapter();
        t24 t24Var = t34Var.T;
        if (adapter2 == t24Var) {
            return t24Var.w;
        }
        return null;
    }

    @Override // vx2
    public final void H(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s67.U(document));
        valueOf.setSpan(new hn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hm.g(valueOf)) {
            t34 t34Var = this.a;
            e eVar = t34Var.Z1;
            (eVar != null ? d41.b0(eVar) : new d41(t34Var.r, t34Var.a2)).i(nd6.M0(2131751117, null)).j();
        }
    }

    @Override // vx2
    public final boolean I() {
        return false;
    }

    @Override // vx2
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // vx2
    public final void L(Object obj, Object obj2) {
        t34 t34Var = this.a;
        w04 w04Var = t34Var.i0;
        if (w04Var.getAdapter() == t34Var.o0 || w04Var.getAdapter() == t34Var.k0) {
            t34Var.u1.e(obj, obj2);
        }
    }

    @Override // vx2
    public final boolean M() {
        return false;
    }

    @Override // vx2
    public final void P() {
        this.a.W();
    }

    @Override // vx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override // vx2
    public final boolean R(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = uw3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // vx2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!aec.h(aec.t0).p() || (f = aec.h(aec.t0).f()) == null) {
            return null;
        }
        Long i = nec.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // vx2
    public final boolean U() {
        return true;
    }

    @Override // vx2
    public final long a() {
        return this.a.u1.a();
    }

    @Override // vx2
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override // vx2
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override // vx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // vx2
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
    }

    @Override // vx2
    public final boolean f() {
        return false;
    }

    @Override // vx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // vx2
    public final boolean h() {
        t34 t34Var = this.a;
        return (t34Var.Z1 == null && t34Var.v0) ? false : true;
    }

    @Override // vx2
    public final boolean i() {
        return false;
    }

    @Override // vx2
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof zv1) || !((zv1) eVar).N4()) {
            return false;
        }
        if (aec.h(aec.t0).p()) {
            return true;
        }
        return ((zv1) eVar).i() != null && nec.D(((zv1) eVar).i());
    }

    @Override // vx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // vx2
    public final void n(TLRPC.Document document) {
        TLRPC.InputStickerSet inputStickerSet;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                inputStickerSet = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (inputStickerSet = documentAttribute.stickerset) != null) {
                break;
            } else {
                i++;
            }
        }
        t34 t34Var = this.a;
        p7b.H0(t34Var.Z1, iu6.d0(t34Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // vx2
    public final boolean o() {
        return false;
    }

    @Override // vx2
    public final void p(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = uw3.h;
            hashMap.remove(str);
            ArrayList arrayList = uw3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                uw3.a(uw3.o[0]);
            }
            d24 d24Var = this.a.S;
            if (d24Var != null) {
                d24Var.F(false);
            }
        }
    }

    @Override // vx2
    public final void r() {
        g24 g24Var = this.a.Q;
        if (g24Var == null || g24Var.m3 == null) {
            return;
        }
        while (g24Var.m3.size() > 0) {
            f24 f24Var = (f24) g24Var.m3.valueAt(0);
            g24Var.m3.removeAt(0);
            if (f24Var != null) {
                if (f24Var.d.getBackground() instanceof RippleDrawable) {
                    f24Var.d.getBackground().setState(new int[0]);
                }
                f24Var.d.setPressed(false);
            }
        }
    }

    @Override // vx2
    public final void t(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        t34 t34Var = this.a;
        FrameLayout frameLayout = t34Var.r;
        e eVar = t34Var.Z1;
        wqb wqbVar = t34Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = aec.h(aec.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ye7.t1(t34Var.d1).w5(emojiStatus, null);
        lx3 lx3Var = new lx3(this, tL_emojiStatusEmpty, (byte) 2);
        if (document != null) {
            (eVar != null ? d41.b0(eVar) : new d41(frameLayout, wqbVar)).r(document, nd6.M0(2131745241, null), nd6.M0(2131743508, null), lx3Var).j();
            return;
        }
        n31 n31Var = new n31(t34Var.getContext(), wqbVar);
        n31Var.b.setText(nd6.M0(2131745982, null));
        ImageView imageView = n31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        asb.s(imageView, brb.z9, wqbVar, PorterDuff.Mode.MULTIPLY);
        t31 t31Var = new t31(wqbVar, t34Var.getContext(), true);
        t31Var.b = lx3Var;
        n31Var.setButton(t31Var);
        if (eVar != null) {
            v31.g(eVar, n31Var, 1500).j();
        } else {
            v31.f(frameLayout, n31Var, 1500).j();
        }
    }

    @Override // vx2
    public final boolean v() {
        return true;
    }

    @Override // vx2
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
        t34 t34Var = this.a;
        w04 w04Var = t34Var.i0;
        if (w04Var.getAdapter() == t34Var.o0) {
            t34Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (w04Var.getAdapter() == t34Var.k0) {
            t34Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // vx2
    public final s67 y() {
        return null;
    }

    @Override // vx2
    public final boolean z() {
        return false;
    }

    @Override // vx2
    public final void N() {
    }

    @Override // vx2
    public final void q() {
    }

    @Override // vx2
    public final void K(caa caaVar) {
    }

    @Override // vx2
    public final void S(String str) {
    }

    @Override // vx2
    public final void l(String str) {
    }

    @Override // vx2
    public final void x(String str) {
    }

    @Override // vx2
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // vx2
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }
}
