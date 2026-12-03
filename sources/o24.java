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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class o24 implements ny2 {
    public final /* synthetic */ s44 a;

    public o24(s44 s44Var) {
        this.a = s44Var;
    }

    @Override // ny2
    public final boolean A() {
        return true;
    }

    @Override // ny2
    public final boolean B(TLRPC.Document document) {
        return true;
    }

    @Override // ny2
    public final void C(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = iw6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new gf(this, (byte) 23));
    }

    @Override // ny2
    public final String D(boolean z) {
        s44 s44Var = this.a;
        if (z) {
            sc9 adapter = s44Var.i0.getAdapter();
            x34 x34Var = s44Var.k0;
            if (adapter == x34Var) {
                return x34Var.x;
            }
            return null;
        }
        sc9 adapter2 = s44Var.Q.getAdapter();
        s34 s34Var = s44Var.T;
        if (adapter2 == s34Var) {
            return s34Var.w;
        }
        return null;
    }

    @Override // ny2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(u87.U(document));
        valueOf.setSpan(new pm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pl.g(valueOf)) {
            s44 s44Var = this.a;
            e eVar = s44Var.Z1;
            (eVar != null ? c41.b0(eVar) : new c41(s44Var.r, s44Var.a2)).i(qf6.M0(2131751141, null)).j();
        }
    }

    @Override // ny2
    public final boolean H() {
        return false;
    }

    @Override // ny2
    public final dy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ny2
    public final void L(Object obj, Object obj2) {
        s44 s44Var = this.a;
        v14 v14Var = s44Var.i0;
        if (v14Var.getAdapter() == s44Var.o0 || v14Var.getAdapter() == s44Var.k0) {
            s44Var.u1.e(obj, obj2);
        }
    }

    @Override // ny2
    public final boolean M() {
        return false;
    }

    @Override // ny2
    public final void P() {
        this.a.X();
    }

    @Override // ny2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override // ny2
    public final boolean R(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = tx3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // ny2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!ygc.h(ygc.t0).p() || (f = ygc.h(ygc.t0).f()) == null) {
            return null;
        }
        Long i = mhc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ny2
    public final boolean U() {
        return true;
    }

    @Override // ny2
    public final long a() {
        return this.a.u1.a();
    }

    @Override // ny2
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override // ny2
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override // ny2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ny2
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
    }

    @Override // ny2
    public final boolean f() {
        return false;
    }

    @Override // ny2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ny2
    public final boolean h() {
        s44 s44Var = this.a;
        return (s44Var.Z1 == null && s44Var.v0) ? false : true;
    }

    @Override // ny2
    public final boolean i() {
        return false;
    }

    @Override // ny2
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof cw1) || !((cw1) eVar).N4()) {
            return false;
        }
        if (ygc.h(ygc.t0).p()) {
            return true;
        }
        return ((cw1) eVar).i() != null && mhc.D(((cw1) eVar).i());
    }

    @Override // ny2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // ny2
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
        s44 s44Var = this.a;
        nab.B0(s44Var.Z1, iw6.d0(s44Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // ny2
    public final boolean n() {
        return false;
    }

    @Override // ny2
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = tx3.h;
            hashMap.remove(str);
            ArrayList arrayList = tx3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                tx3.a(tx3.o[0]);
            }
            c34 c34Var = this.a.S;
            if (c34Var != null) {
                c34Var.F(false);
            }
        }
    }

    @Override // ny2
    public final void q() {
        f34 f34Var = this.a.Q;
        if (f34Var == null || f34Var.m3 == null) {
            return;
        }
        while (f34Var.m3.size() > 0) {
            e34 e34Var = (e34) f34Var.m3.valueAt(0);
            f34Var.m3.removeAt(0);
            if (e34Var != null) {
                if (e34Var.d.getBackground() instanceof RippleDrawable) {
                    e34Var.d.getBackground().setState(new int[0]);
                }
                e34Var.d.setPressed(false);
            }
        }
    }

    @Override // ny2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        s44 s44Var = this.a;
        FrameLayout frameLayout = s44Var.r;
        e eVar = s44Var.Z1;
        stb stbVar = s44Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ygc.h(ygc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ah7.s1(s44Var.d1).w5(emojiStatus, null);
        d24 d24Var = new d24(this, tL_emojiStatusEmpty, (byte) 0);
        if (document != null) {
            (eVar != null ? c41.b0(eVar) : new c41(frameLayout, stbVar)).r(document, qf6.M0(2131745258, null), qf6.M0(2131743524, null), d24Var).j();
            return;
        }
        m31 m31Var = new m31(s44Var.getContext(), stbVar);
        m31Var.b.setText(qf6.M0(2131746001, null));
        ImageView imageView = m31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        uub.s(imageView, wtb.z9, stbVar, PorterDuff.Mode.MULTIPLY);
        s31 s31Var = new s31(stbVar, s44Var.getContext(), true);
        s31Var.b = d24Var;
        m31Var.setButton(s31Var);
        if (eVar != null) {
            u31.g(eVar, m31Var, 1500).j();
        } else {
            u31.f(frameLayout, m31Var, 1500).j();
        }
    }

    @Override // ny2
    public final boolean t() {
        return true;
    }

    @Override // ny2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        s44 s44Var = this.a;
        v14 v14Var = s44Var.i0;
        if (v14Var.getAdapter() == s44Var.o0) {
            s44Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (v14Var.getAdapter() == s44Var.k0) {
            s44Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // ny2
    public final u87 x() {
        return null;
    }

    @Override // ny2
    public final boolean y() {
        return false;
    }

    @Override // ny2
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof cw1) {
            ((cw1) eVar).yb(document);
        }
    }

    @Override // ny2
    public final void K(wca wcaVar) {
    }

    @Override // ny2
    public final void N() {
    }

    @Override // ny2
    public final void S(String str) {
    }

    @Override // ny2
    public final void l(String str) {
    }

    @Override // ny2
    public final void p() {
    }

    @Override // ny2
    public final void v(String str) {
    }

    @Override // ny2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ny2
    public final void E(CharSequence charSequence, String str, uy1 uy1Var) {
    }
}
