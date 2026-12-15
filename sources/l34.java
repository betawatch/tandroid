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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l34 implements gz2 {
    public final /* synthetic */ p54 a;

    public l34(p54 p54Var) {
        this.a = p54Var;
    }

    @Override // gz2
    public final boolean A() {
        return true;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        return true;
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = sy6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new tf(this, (byte) 23));
    }

    @Override // gz2
    public final String D(boolean z) {
        p54 p54Var = this.a;
        if (z) {
            lg9 adapter = p54Var.i0.getAdapter();
            u44 u44Var = p54Var.k0;
            if (adapter == u44Var) {
                return u44Var.x;
            }
            return null;
        }
        lg9 adapter2 = p54Var.Q.getAdapter();
        p44 p44Var = p54Var.T;
        if (adapter2 == p44Var) {
            return p44Var.w;
        }
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(db7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            p54 p54Var = this.a;
            e eVar = p54Var.Z1;
            (eVar != null ? m41.b0(eVar) : new m41(p54Var.r, p54Var.a2)).i(ki6.M0(2131751143, null)).j();
        }
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final v06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
        p54 p54Var = this.a;
        s24 s24Var = p54Var.i0;
        if (s24Var.getAdapter() == p54Var.o0 || s24Var.getAdapter() == p54Var.k0) {
            p54Var.u1.e(obj, obj2);
        }
    }

    @Override // gz2
    public final boolean L() {
        return false;
    }

    @Override // gz2
    public final void O() {
        this.a.X();
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override // gz2
    public final boolean Q(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = ry3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        if (!ilc.h(ilc.t0).p() || (f = ilc.h(ilc.t0).f()) == null) {
            return null;
        }
        Long i = wlc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // gz2
    public final boolean T() {
        return true;
    }

    @Override // gz2
    public final long a() {
        return this.a.u1.a();
    }

    @Override // gz2
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override // gz2
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override // gz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // gz2
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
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
        p54 p54Var = this.a;
        return (p54Var.Z1 == null && p54Var.v0) ? false : true;
    }

    @Override // gz2
    public final boolean j() {
        return false;
    }

    @Override // gz2
    public final boolean k(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof gw1) || !((gw1) eVar).M4()) {
            return false;
        }
        if (ilc.h(ilc.t0).p()) {
            return true;
        }
        return ((gw1) eVar).h() != null && wlc.D(((gw1) eVar).h());
    }

    @Override // gz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // gz2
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
        p54 p54Var = this.a;
        seb.B0(p54Var.Z1, sy6.d0(p54Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = ry3.h;
            hashMap.remove(str);
            ArrayList arrayList = ry3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                ry3.a(ry3.o[0]);
            }
            z34 z34Var = this.a.S;
            if (z34Var != null) {
                z34Var.F(false);
            }
        }
    }

    @Override // gz2
    public final void r() {
        c44 c44Var = this.a.Q;
        if (c44Var == null || c44Var.n3 == null) {
            return;
        }
        while (c44Var.n3.size() > 0) {
            b44 b44Var = (b44) c44Var.n3.valueAt(0);
            c44Var.n3.removeAt(0);
            if (b44Var != null) {
                if (b44Var.d.getBackground() instanceof RippleDrawable) {
                    b44Var.d.getBackground().setState(new int[0]);
                }
                b44Var.d.setPressed(false);
            }
        }
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        p54 p54Var = this.a;
        FrameLayout frameLayout = p54Var.r;
        e eVar = p54Var.Z1;
        cyb cybVar = p54Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ilc.h(ilc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        oj7.s1(p54Var.d1).w5(emojiStatus, null);
        vj3 vj3Var = new vj3(this, tL_emojiStatusEmpty, (byte) 29);
        if (document != null) {
            (eVar != null ? m41.b0(eVar) : new m41(frameLayout, cybVar)).r(document, ki6.M0(2131745179, null), ki6.M0(2131743443, null), vj3Var).j();
            return;
        }
        w31 w31Var = new w31(p54Var.getContext(), cybVar);
        w31Var.b.setText(ki6.M0(2131745929, null));
        ImageView imageView = w31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        izb.s(imageView, gyb.t9, cybVar, PorterDuff.Mode.MULTIPLY);
        c41 c41Var = new c41(cybVar, p54Var.getContext(), true);
        c41Var.b = vj3Var;
        w31Var.setButton(c41Var);
        if (eVar != null) {
            e41.g(eVar, w31Var, 1500).j();
        } else {
            e41.f(frameLayout, w31Var, 1500).j();
        }
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
        p54 p54Var = this.a;
        s24 s24Var = p54Var.i0;
        if (s24Var.getAdapter() == p54Var.o0) {
            p54Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (s24Var.getAdapter() == p54Var.k0) {
            p54Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // gz2
    public final db7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof gw1) {
            ((gw1) eVar).vb(document);
        }
    }

    @Override // gz2
    public final void J(mga mgaVar) {
    }

    @Override // gz2
    public final void M() {
    }

    @Override // gz2
    public final void R(String str) {
    }

    @Override // gz2
    public final void m(String str) {
    }

    @Override // gz2
    public final void q() {
    }

    @Override // gz2
    public final void w(String str) {
    }

    @Override // gz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }
}
