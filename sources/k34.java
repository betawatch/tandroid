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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k34 implements gz2 {
    public final /* synthetic */ o54 a;

    public k34(o54 o54Var) {
        this.a = o54Var;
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
        tL_stickers_removeStickerFromSet.sticker = py6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new tf(this, (byte) 23));
    }

    @Override // gz2
    public final String D(boolean z) {
        o54 o54Var = this.a;
        if (z) {
            ig9 adapter = o54Var.i0.getAdapter();
            t44 t44Var = o54Var.k0;
            if (adapter == t44Var) {
                return t44Var.x;
            }
            return null;
        }
        ig9 adapter2 = o54Var.Q.getAdapter();
        o44 o44Var = o54Var.T;
        if (adapter2 == o44Var) {
            return o44Var.w;
        }
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ab7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            o54 o54Var = this.a;
            e eVar = o54Var.Z1;
            (eVar != null ? m41.b0(eVar) : new m41(o54Var.r, o54Var.a2)).i(hi6.M0(2131751143, null)).j();
        }
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final s06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
        o54 o54Var = this.a;
        r24 r24Var = o54Var.i0;
        if (r24Var.getAdapter() == o54Var.o0 || r24Var.getAdapter() == o54Var.k0) {
            o54Var.u1.e(obj, obj2);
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
        ArrayList arrayList = qy3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        if (!dlc.h(dlc.t0).p() || (f = dlc.h(dlc.t0).f()) == null) {
            return null;
        }
        Long i = rlc.i(f);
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
        o54 o54Var = this.a;
        return (o54Var.Z1 == null && o54Var.v0) ? false : true;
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
        if (dlc.h(dlc.t0).p()) {
            return true;
        }
        return ((gw1) eVar).h() != null && rlc.D(((gw1) eVar).h());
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
        o54 o54Var = this.a;
        peb.B0(o54Var.Z1, py6.d0(o54Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = qy3.h;
            hashMap.remove(str);
            ArrayList arrayList = qy3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                qy3.a(qy3.o[0]);
            }
            y34 y34Var = this.a.S;
            if (y34Var != null) {
                y34Var.F(false);
            }
        }
    }

    @Override // gz2
    public final void r() {
        b44 b44Var = this.a.Q;
        if (b44Var == null || b44Var.n3 == null) {
            return;
        }
        while (b44Var.n3.size() > 0) {
            a44 a44Var = (a44) b44Var.n3.valueAt(0);
            b44Var.n3.removeAt(0);
            if (a44Var != null) {
                if (a44Var.d.getBackground() instanceof RippleDrawable) {
                    a44Var.d.getBackground().setState(new int[0]);
                }
                a44Var.d.setPressed(false);
            }
        }
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        o54 o54Var = this.a;
        FrameLayout frameLayout = o54Var.r;
        e eVar = o54Var.Z1;
        yxb yxbVar = o54Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dlc.h(dlc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        lj7.s1(o54Var.d1).w5(emojiStatus, null);
        vj3 vj3Var = new vj3(this, tL_emojiStatusEmpty, (byte) 29);
        if (document != null) {
            (eVar != null ? m41.b0(eVar) : new m41(frameLayout, yxbVar)).r(document, hi6.M0(2131745179, null), hi6.M0(2131743443, null), vj3Var).j();
            return;
        }
        w31 w31Var = new w31(o54Var.getContext(), yxbVar);
        w31Var.b.setText(hi6.M0(2131745929, null));
        ImageView imageView = w31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        ezb.s(imageView, cyb.t9, yxbVar, PorterDuff.Mode.MULTIPLY);
        c41 c41Var = new c41(yxbVar, o54Var.getContext(), true);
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
        o54 o54Var = this.a;
        r24 r24Var = o54Var.i0;
        if (r24Var.getAdapter() == o54Var.o0) {
            o54Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (r24Var.getAdapter() == o54Var.k0) {
            o54Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // gz2
    public final ab7 x() {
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
    public final void J(jga jgaVar) {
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
