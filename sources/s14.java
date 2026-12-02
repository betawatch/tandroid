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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class s14 implements tx2 {
    public final /* synthetic */ w34 a;

    public s14(w34 w34Var) {
        this.a = w34Var;
    }

    @Override // tx2
    public final boolean A() {
        return true;
    }

    @Override // tx2
    public final boolean B(TLRPC.Document document) {
        return true;
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = nv6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new xe(this, (byte) 23));
    }

    @Override // tx2
    public final String D(boolean z) {
        w34 w34Var = this.a;
        if (z) {
            cc9 adapter = w34Var.i0.getAdapter();
            b34 b34Var = w34Var.k0;
            if (adapter == b34Var) {
                return b34Var.x;
            }
            return null;
        }
        cc9 adapter2 = w34Var.Q.getAdapter();
        w24 w24Var = w34Var.T;
        if (adapter2 == w24Var) {
            return w24Var.w;
        }
        return null;
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf)) {
            w34 w34Var = this.a;
            e eVar = w34Var.Z1;
            (eVar != null ? p31.b0(eVar) : new p31(w34Var.r, w34Var.a2)).i(ue6.M0(2131751141, null)).j();
        }
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // tx2
    public final hx5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
        w34 w34Var = this.a;
        z04 z04Var = w34Var.i0;
        if (z04Var.getAdapter() == w34Var.o0 || z04Var.getAdapter() == w34Var.k0) {
            w34Var.u1.e(obj, obj2);
        }
    }

    @Override // tx2
    public final boolean M() {
        return false;
    }

    @Override // tx2
    public final void P() {
        this.a.X();
    }

    @Override // tx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override // tx2
    public final boolean R(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = yw3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!dgc.h(dgc.t0).p() || (f = dgc.h(dgc.t0).f()) == null) {
            return null;
        }
        Long i = rgc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // tx2
    public final boolean U() {
        return true;
    }

    @Override // tx2
    public final long a() {
        return this.a.u1.a();
    }

    @Override // tx2
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override // tx2
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override // tx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // tx2
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
    }

    @Override // tx2
    public final boolean f() {
        return false;
    }

    @Override // tx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // tx2
    public final boolean h() {
        w34 w34Var = this.a;
        return (w34Var.Z1 == null && w34Var.v0) ? false : true;
    }

    @Override // tx2
    public final boolean i() {
        return false;
    }

    @Override // tx2
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof ov1) || !((ov1) eVar).N4()) {
            return false;
        }
        if (dgc.h(dgc.t0).p()) {
            return true;
        }
        return ((ov1) eVar).i() != null && rgc.D(((ov1) eVar).i());
    }

    @Override // tx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // tx2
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
        w34 w34Var = this.a;
        u9b.B0(w34Var.Z1, nv6.d0(w34Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = yw3.h;
            hashMap.remove(str);
            ArrayList arrayList = yw3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                yw3.a(yw3.o[0]);
            }
            g24 g24Var = this.a.S;
            if (g24Var != null) {
                g24Var.F(false);
            }
        }
    }

    @Override // tx2
    public final void q() {
        j24 j24Var = this.a.Q;
        if (j24Var == null || j24Var.m3 == null) {
            return;
        }
        while (j24Var.m3.size() > 0) {
            i24 i24Var = (i24) j24Var.m3.valueAt(0);
            j24Var.m3.removeAt(0);
            if (i24Var != null) {
                if (i24Var.d.getBackground() instanceof RippleDrawable) {
                    i24Var.d.getBackground().setState(new int[0]);
                }
                i24Var.d.setPressed(false);
            }
        }
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        w34 w34Var = this.a;
        FrameLayout frameLayout = w34Var.r;
        e eVar = w34Var.Z1;
        atb atbVar = w34Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dgc.h(dgc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        fg7.s1(w34Var.d1).v5(emojiStatus, null);
        h14 h14Var = new h14(this, tL_emojiStatusEmpty, (byte) 0);
        if (document != null) {
            (eVar != null ? p31.b0(eVar) : new p31(frameLayout, atbVar)).r(document, ue6.M0(2131745260, null), ue6.M0(2131743527, null), h14Var).j();
            return;
        }
        z21 z21Var = new z21(w34Var.getContext(), atbVar);
        z21Var.b.setText(ue6.M0(2131746001, null));
        ImageView imageView = z21Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        cub.s(imageView, etb.z9, atbVar, PorterDuff.Mode.MULTIPLY);
        f31 f31Var = new f31(atbVar, w34Var.getContext(), true);
        f31Var.b = h14Var;
        z21Var.setButton(f31Var);
        if (eVar != null) {
            h31.g(eVar, z21Var, 1500).j();
        } else {
            h31.f(frameLayout, z21Var, 1500).j();
        }
    }

    @Override // tx2
    public final boolean t() {
        return true;
    }

    @Override // tx2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        w34 w34Var = this.a;
        z04 z04Var = w34Var.i0;
        if (z04Var.getAdapter() == w34Var.o0) {
            w34Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (z04Var.getAdapter() == w34Var.k0) {
            w34Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // tx2
    public final z77 x() {
        return null;
    }

    @Override // tx2
    public final boolean y() {
        return false;
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof ov1) {
            ((ov1) eVar).yb(document);
        }
    }

    @Override // tx2
    public final void N() {
    }

    @Override // tx2
    public final void p() {
    }

    @Override // tx2
    public final void K(hca hcaVar) {
    }

    @Override // tx2
    public final void S(String str) {
    }

    @Override // tx2
    public final void l(String str) {
    }

    @Override // tx2
    public final void w(String str) {
    }

    @Override // tx2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // tx2
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }
}
