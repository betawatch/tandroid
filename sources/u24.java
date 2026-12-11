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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u24 implements ty2 {
    public final /* synthetic */ y44 a;

    public u24(y44 y44Var) {
        this.a = y44Var;
    }

    @Override // ty2
    public final boolean B() {
        return true;
    }

    @Override // ty2
    public final boolean C(TLRPC.Document document) {
        return true;
    }

    @Override // ty2
    public final void D(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = rx6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new sf(this, (byte) 23));
    }

    @Override // ty2
    public final String E(boolean z) {
        y44 y44Var = this.a;
        if (z) {
            df9 adapter = y44Var.i0.getAdapter();
            d44 d44Var = y44Var.k0;
            if (adapter == d44Var) {
                return d44Var.x;
            }
            return null;
        }
        df9 adapter2 = y44Var.Q.getAdapter();
        y34 y34Var = y44Var.T;
        if (adapter2 == y34Var) {
            return y34Var.w;
        }
        return null;
    }

    @Override // ty2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ca7.U(document));
        valueOf.setSpan(new an(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (am.g(valueOf)) {
            y44 y44Var = this.a;
            e eVar = y44Var.Z1;
            (eVar != null ? m41.b0(eVar) : new m41(y44Var.r, y44Var.a2)).i(jh6.M0(2131751143, null)).j();
        }
    }

    @Override // ty2
    public final boolean H() {
        return false;
    }

    @Override // ty2
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ty2
    public final void L(Object obj, Object obj2) {
        y44 y44Var = this.a;
        c24 c24Var = y44Var.i0;
        if (c24Var.getAdapter() == y44Var.o0 || c24Var.getAdapter() == y44Var.k0) {
            y44Var.u1.e(obj, obj2);
        }
    }

    @Override // ty2
    public final boolean M() {
        return false;
    }

    @Override // ty2
    public final void P() {
        this.a.X();
    }

    @Override // ty2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override // ty2
    public final boolean R(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = ay3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // ty2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!djc.h(djc.t0).p() || (f = djc.h(djc.t0).f()) == null) {
            return null;
        }
        Long i = rjc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ty2
    public final boolean U() {
        return true;
    }

    @Override // ty2
    public final long a() {
        return this.a.u1.a();
    }

    @Override // ty2
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override // ty2
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override // ty2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ty2
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
    }

    @Override // ty2
    public final boolean f() {
        return false;
    }

    @Override // ty2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ty2
    public final boolean h() {
        y44 y44Var = this.a;
        return (y44Var.Z1 == null && y44Var.v0) ? false : true;
    }

    @Override // ty2
    public final boolean i() {
        return false;
    }

    @Override // ty2
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof hw1) || !((hw1) eVar).O4()) {
            return false;
        }
        if (djc.h(djc.t0).p()) {
            return true;
        }
        return ((hw1) eVar).i() != null && rjc.D(((hw1) eVar).i());
    }

    @Override // ty2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // ty2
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
        y44 y44Var = this.a;
        adb.B0(y44Var.Z1, rx6.d0(y44Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // ty2
    public final boolean n() {
        return false;
    }

    @Override // ty2
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = ay3.h;
            hashMap.remove(str);
            ArrayList arrayList = ay3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                ay3.a(ay3.o[0]);
            }
            i34 i34Var = this.a.S;
            if (i34Var != null) {
                i34Var.F(false);
            }
        }
    }

    @Override // ty2
    public final void q() {
        l34 l34Var = this.a.Q;
        if (l34Var == null || l34Var.n3 == null) {
            return;
        }
        while (l34Var.n3.size() > 0) {
            k34 k34Var = (k34) l34Var.n3.valueAt(0);
            l34Var.n3.removeAt(0);
            if (k34Var != null) {
                if (k34Var.d.getBackground() instanceof RippleDrawable) {
                    k34Var.d.getBackground().setState(new int[0]);
                }
                k34Var.d.setPressed(false);
            }
        }
    }

    @Override // ty2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        y44 y44Var = this.a;
        FrameLayout frameLayout = y44Var.r;
        e eVar = y44Var.Z1;
        ewb ewbVar = y44Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = djc.h(djc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        li7.s1(y44Var.d1).w5(emojiStatus, null);
        g04 g04Var = new g04(this, tL_emojiStatusEmpty, (byte) 1);
        if (document != null) {
            (eVar != null ? m41.b0(eVar) : new m41(frameLayout, ewbVar)).r(document, jh6.M0(2131745195, null), jh6.M0(2131743459, null), g04Var).j();
            return;
        }
        w31 w31Var = new w31(y44Var.getContext(), ewbVar);
        w31Var.b.setText(jh6.M0(2131745945, null));
        ImageView imageView = w31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        hxb.s(imageView, jwb.z9, ewbVar, PorterDuff.Mode.MULTIPLY);
        c41 c41Var = new c41(ewbVar, y44Var.getContext(), true);
        c41Var.b = g04Var;
        w31Var.setButton(c41Var);
        if (eVar != null) {
            e41.g(eVar, w31Var, 1500).j();
        } else {
            e41.f(frameLayout, w31Var, 1500).j();
        }
    }

    @Override // ty2
    public final boolean t() {
        return true;
    }

    @Override // ty2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        y44 y44Var = this.a;
        c24 c24Var = y44Var.i0;
        if (c24Var.getAdapter() == y44Var.o0) {
            y44Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (c24Var.getAdapter() == y44Var.k0) {
            y44Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // ty2
    public final ca7 x() {
        return null;
    }

    @Override // ty2
    public final boolean y() {
        return false;
    }

    @Override // ty2
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof hw1) {
            ((hw1) eVar).zb(document);
        }
    }

    @Override // ty2
    public final void J(bfa bfaVar) {
    }

    @Override // ty2
    public final void N() {
    }

    @Override // ty2
    public final void S(String str) {
    }

    @Override // ty2
    public final void l(String str) {
    }

    @Override // ty2
    public final void p() {
    }

    @Override // ty2
    public final void v(String str) {
    }

    @Override // ty2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ty2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }
}
