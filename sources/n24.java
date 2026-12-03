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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class n24 implements my2 {
    public final /* synthetic */ r44 a;

    public n24(r44 r44Var) {
        this.a = r44Var;
    }

    @Override // my2
    public final boolean A() {
        return true;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        return true;
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = hw6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new ff(this, (byte) 23));
    }

    @Override // my2
    public final String D(boolean z) {
        r44 r44Var = this.a;
        if (z) {
            sc9 adapter = r44Var.i0.getAdapter();
            w34 w34Var = r44Var.k0;
            if (adapter == w34Var) {
                return w34Var.x;
            }
            return null;
        }
        sc9 adapter2 = r44Var.Q.getAdapter();
        r34 r34Var = r44Var.T;
        if (adapter2 == r34Var) {
            return r34Var.w;
        }
        return null;
    }

    @Override // my2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(t87.U(document));
        valueOf.setSpan(new om(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (ol.g(valueOf)) {
            r44 r44Var = this.a;
            e eVar = r44Var.Z1;
            (eVar != null ? b41.b0(eVar) : new b41(r44Var.r, r44Var.a2)).i(pf6.M0(2131751141, null)).j();
        }
    }

    @Override // my2
    public final boolean H() {
        return false;
    }

    @Override // my2
    public final cy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final void L(Object obj, Object obj2) {
        r44 r44Var = this.a;
        u14 u14Var = r44Var.i0;
        if (u14Var.getAdapter() == r44Var.o0 || u14Var.getAdapter() == r44Var.k0) {
            r44Var.u1.e(obj, obj2);
        }
    }

    @Override // my2
    public final boolean M() {
        return false;
    }

    @Override // my2
    public final void P() {
        this.a.X();
    }

    @Override // my2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override // my2
    public final boolean R(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = sx3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // my2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!ygc.h(ygc.t0).p() || (f = ygc.h(ygc.t0).f()) == null) {
            return null;
        }
        Long i = mhc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // my2
    public final boolean U() {
        return true;
    }

    @Override // my2
    public final long a() {
        return this.a.u1.a();
    }

    @Override // my2
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override // my2
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // my2
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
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
        r44 r44Var = this.a;
        return (r44Var.Z1 == null && r44Var.v0) ? false : true;
    }

    @Override // my2
    public final boolean i() {
        return false;
    }

    @Override // my2
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof bw1) || !((bw1) eVar).N4()) {
            return false;
        }
        if (ygc.h(ygc.t0).p()) {
            return true;
        }
        return ((bw1) eVar).i() != null && mhc.D(((bw1) eVar).i());
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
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
        r44 r44Var = this.a;
        nab.B0(r44Var.Z1, hw6.d0(r44Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    @Override // my2
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = sx3.h;
            hashMap.remove(str);
            ArrayList arrayList = sx3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                sx3.a(sx3.o[0]);
            }
            b34 b34Var = this.a.S;
            if (b34Var != null) {
                b34Var.F(false);
            }
        }
    }

    @Override // my2
    public final void q() {
        e34 e34Var = this.a.Q;
        if (e34Var == null || e34Var.m3 == null) {
            return;
        }
        while (e34Var.m3.size() > 0) {
            d34 d34Var = (d34) e34Var.m3.valueAt(0);
            e34Var.m3.removeAt(0);
            if (d34Var != null) {
                if (d34Var.d.getBackground() instanceof RippleDrawable) {
                    d34Var.d.getBackground().setState(new int[0]);
                }
                d34Var.d.setPressed(false);
            }
        }
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        r44 r44Var = this.a;
        FrameLayout frameLayout = r44Var.r;
        e eVar = r44Var.Z1;
        stb stbVar = r44Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ygc.h(ygc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        zg7.s1(r44Var.d1).u5(emojiStatus, null);
        c24 c24Var = new c24(this, tL_emojiStatusEmpty, (byte) 0);
        if (document != null) {
            (eVar != null ? b41.b0(eVar) : new b41(frameLayout, stbVar)).r(document, pf6.M0(2131745260, null), pf6.M0(2131743526, null), c24Var).j();
            return;
        }
        l31 l31Var = new l31(r44Var.getContext(), stbVar);
        l31Var.b.setText(pf6.M0(2131746001, null));
        ImageView imageView = l31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        vub.s(imageView, xtb.z9, stbVar, PorterDuff.Mode.MULTIPLY);
        r31 r31Var = new r31(stbVar, r44Var.getContext(), true);
        r31Var.b = c24Var;
        l31Var.setButton(r31Var);
        if (eVar != null) {
            t31.g(eVar, l31Var, 1500).j();
        } else {
            t31.f(frameLayout, l31Var, 1500).j();
        }
    }

    @Override // my2
    public final boolean t() {
        return true;
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        r44 r44Var = this.a;
        u14 u14Var = r44Var.i0;
        if (u14Var.getAdapter() == r44Var.o0) {
            r44Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (u14Var.getAdapter() == r44Var.k0) {
            r44Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // my2
    public final t87 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof bw1) {
            ((bw1) eVar).yb(document);
        }
    }

    @Override // my2
    public final void K(wca wcaVar) {
    }

    @Override // my2
    public final void N() {
    }

    @Override // my2
    public final void S(String str) {
    }

    @Override // my2
    public final void l(String str) {
    }

    @Override // my2
    public final void p() {
    }

    @Override // my2
    public final void v(String str) {
    }

    @Override // my2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }
}
