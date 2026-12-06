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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s24 implements ry2 {
    public final /* synthetic */ w44 a;

    public s24(w44 w44Var) {
        this.a = w44Var;
    }

    @Override // ry2
    public final boolean A(TLRPC.Document document) {
        return true;
    }

    @Override // ry2
    public final void B(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = yw6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new nf(this, (byte) 23));
    }

    @Override // ry2
    public final String D(boolean z) {
        w44 w44Var = this.a;
        if (z) {
            ie9 adapter = w44Var.i0.getAdapter();
            b44 b44Var = w44Var.k0;
            if (adapter == b44Var) {
                return b44Var.x;
            }
            return null;
        }
        ie9 adapter2 = w44Var.Q.getAdapter();
        w34 w34Var = w44Var.T;
        if (adapter2 == w34Var) {
            return w34Var.w;
        }
        return null;
    }

    @Override // ry2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(k97.U(document));
        valueOf.setSpan(new um(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (ul.g(valueOf)) {
            w44 w44Var = this.a;
            e eVar = w44Var.Z1;
            (eVar != null ? h41.b0(eVar) : new h41(w44Var.r, w44Var.a2)).i(fg6.M0(2131751142, null)).j();
        }
    }

    @Override // ry2
    public final boolean H() {
        return false;
    }

    @Override // ry2
    public final sy5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ry2
    public final void K(Object obj, Object obj2) {
        w44 w44Var = this.a;
        z14 z14Var = w44Var.i0;
        if (z14Var.getAdapter() == w44Var.o0 || z14Var.getAdapter() == w44Var.k0) {
            w44Var.u1.e(obj, obj2);
        }
    }

    @Override // ry2
    public final boolean M() {
        return false;
    }

    @Override // ry2
    public final void P() {
        this.a.X();
    }

    @Override // ry2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override // ry2
    public final boolean R(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = yx3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // ry2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!uic.h(uic.t0).p() || (f = uic.h(uic.t0).f()) == null) {
            return null;
        }
        Long i = ijc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ry2
    public final boolean U() {
        return true;
    }

    @Override // ry2
    public final long a() {
        return this.a.u1.a();
    }

    @Override // ry2
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override // ry2
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override // ry2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ry2
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
    }

    @Override // ry2
    public final boolean f() {
        return false;
    }

    @Override // ry2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ry2
    public final boolean h() {
        w44 w44Var = this.a;
        return (w44Var.Z1 == null && w44Var.v0) ? false : true;
    }

    @Override // ry2
    public final boolean i() {
        return false;
    }

    @Override // ry2
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof gw1) || !((gw1) eVar).N4()) {
            return false;
        }
        if (uic.h(uic.t0).p()) {
            return true;
        }
        return ((gw1) eVar).i() != null && ijc.D(((gw1) eVar).i());
    }

    @Override // ry2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // ry2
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
        w44 w44Var = this.a;
        icb.B0(w44Var.Z1, yw6.d0(w44Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // ry2
    public final boolean n() {
        return false;
    }

    @Override // ry2
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = yx3.h;
            hashMap.remove(str);
            ArrayList arrayList = yx3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                yx3.a(yx3.o[0]);
            }
            g34 g34Var = this.a.S;
            if (g34Var != null) {
                g34Var.F(false);
            }
        }
    }

    @Override // ry2
    public final void q() {
        j34 j34Var = this.a.Q;
        if (j34Var == null || j34Var.n3 == null) {
            return;
        }
        while (j34Var.n3.size() > 0) {
            i34 i34Var = (i34) j34Var.n3.valueAt(0);
            j34Var.n3.removeAt(0);
            if (i34Var != null) {
                if (i34Var.d.getBackground() instanceof RippleDrawable) {
                    i34Var.d.getBackground().setState(new int[0]);
                }
                i34Var.d.setPressed(false);
            }
        }
    }

    @Override // ry2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        w44 w44Var = this.a;
        FrameLayout frameLayout = w44Var.r;
        e eVar = w44Var.Z1;
        nvb nvbVar = w44Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = uic.h(uic.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        qh7.s1(w44Var.d1).w5(emojiStatus, null);
        h24 h24Var = new h24(this, tL_emojiStatusEmpty, (byte) 0);
        if (document != null) {
            (eVar != null ? h41.b0(eVar) : new h41(frameLayout, nvbVar)).r(document, fg6.M0(2131745218, null), fg6.M0(2131743482, null), h24Var).j();
            return;
        }
        r31 r31Var = new r31(w44Var.getContext(), nvbVar);
        r31Var.b.setText(fg6.M0(2131745962, null));
        ImageView imageView = r31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        qwb.s(imageView, svb.z9, nvbVar, PorterDuff.Mode.MULTIPLY);
        x31 x31Var = new x31(nvbVar, w44Var.getContext(), true);
        x31Var.b = h24Var;
        r31Var.setButton(x31Var);
        if (eVar != null) {
            z31.g(eVar, r31Var, 1500).j();
        } else {
            z31.f(frameLayout, r31Var, 1500).j();
        }
    }

    @Override // ry2
    public final boolean t() {
        return true;
    }

    @Override // ry2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        w44 w44Var = this.a;
        z14 z14Var = w44Var.i0;
        if (z14Var.getAdapter() == w44Var.o0) {
            w44Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (z14Var.getAdapter() == w44Var.k0) {
            w44Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // ry2
    public final k97 w() {
        return null;
    }

    @Override // ry2
    public final boolean x() {
        return false;
    }

    @Override // ry2
    public final void y(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof gw1) {
            ((gw1) eVar).yb(document);
        }
    }

    @Override // ry2
    public final boolean z() {
        return true;
    }

    @Override // ry2
    public final void J(oea oeaVar) {
    }

    @Override // ry2
    public final void N() {
    }

    @Override // ry2
    public final void S(String str) {
    }

    @Override // ry2
    public final void l(String str) {
    }

    @Override // ry2
    public final void p() {
    }

    @Override // ry2
    public final void v(String str) {
    }

    @Override // ry2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ry2
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }
}
