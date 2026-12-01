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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t14 implements tx2 {
    public final /* synthetic */ x34 a;

    public t14(x34 x34Var) {
        this.a = x34Var;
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
        tL_stickers_removeStickerFromSet.sticker = ov6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new xe(this, (byte) 23));
    }

    @Override // tx2
    public final String D(boolean z) {
        x34 x34Var = this.a;
        if (z) {
            bc9 adapter = x34Var.i0.getAdapter();
            c34 c34Var = x34Var.k0;
            if (adapter == c34Var) {
                return c34Var.x;
            }
            return null;
        }
        bc9 adapter2 = x34Var.Q.getAdapter();
        x24 x24Var = x34Var.T;
        if (adapter2 == x24Var) {
            return x24Var.w;
        }
        return null;
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a87.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf)) {
            x34 x34Var = this.a;
            e eVar = x34Var.Z1;
            (eVar != null ? p31.b0(eVar) : new p31(x34Var.r, x34Var.a2)).i(ve6.M0(2131751141, null)).j();
        }
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // tx2
    public final ix5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
        x34 x34Var = this.a;
        a14 a14Var = x34Var.i0;
        if (a14Var.getAdapter() == x34Var.o0 || a14Var.getAdapter() == x34Var.k0) {
            x34Var.u1.e(obj, obj2);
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
        ArrayList arrayList = zw3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!bgc.h(bgc.t0).p() || (f = bgc.h(bgc.t0).f()) == null) {
            return null;
        }
        Long i = ogc.i(f);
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
        x34 x34Var = this.a;
        return (x34Var.Z1 == null && x34Var.v0) ? false : true;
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
        if (!(eVar instanceof ov1) || !((ov1) eVar).M4()) {
            return false;
        }
        if (bgc.h(bgc.t0).p()) {
            return true;
        }
        return ((ov1) eVar).i() != null && ogc.D(((ov1) eVar).i());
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
        x34 x34Var = this.a;
        t9b.B0(x34Var.Z1, ov6.d0(x34Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = zw3.h;
            hashMap.remove(str);
            ArrayList arrayList = zw3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                zw3.a(zw3.o[0]);
            }
            h24 h24Var = this.a.S;
            if (h24Var != null) {
                h24Var.F(false);
            }
        }
    }

    @Override // tx2
    public final void q() {
        k24 k24Var = this.a.Q;
        if (k24Var == null || k24Var.m3 == null) {
            return;
        }
        while (k24Var.m3.size() > 0) {
            j24 j24Var = (j24) k24Var.m3.valueAt(0);
            k24Var.m3.removeAt(0);
            if (j24Var != null) {
                if (j24Var.d.getBackground() instanceof RippleDrawable) {
                    j24Var.d.getBackground().setState(new int[0]);
                }
                j24Var.d.setPressed(false);
            }
        }
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        x34 x34Var = this.a;
        FrameLayout frameLayout = x34Var.r;
        e eVar = x34Var.Z1;
        ysb ysbVar = x34Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = bgc.h(bgc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        fg7.s1(x34Var.d1).v5(emojiStatus, null);
        i14 i14Var = new i14(this, tL_emojiStatusEmpty, (byte) 0);
        if (document != null) {
            (eVar != null ? p31.b0(eVar) : new p31(frameLayout, ysbVar)).r(document, ve6.M0(2131745265, null), ve6.M0(2131743532, null), i14Var).j();
            return;
        }
        z21 z21Var = new z21(x34Var.getContext(), ysbVar);
        z21Var.b.setText(ve6.M0(2131746006, null));
        ImageView imageView = z21Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        aub.s(imageView, ctb.z9, ysbVar, PorterDuff.Mode.MULTIPLY);
        f31 f31Var = new f31(ysbVar, x34Var.getContext(), true);
        f31Var.b = i14Var;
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
        x34 x34Var = this.a;
        a14 a14Var = x34Var.i0;
        if (a14Var.getAdapter() == x34Var.o0) {
            x34Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (a14Var.getAdapter() == x34Var.k0) {
            x34Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // tx2
    public final a87 x() {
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
            ((ov1) eVar).xb(document);
        }
    }

    @Override // tx2
    public final void K(gca gcaVar) {
    }

    @Override // tx2
    public final void N() {
    }

    @Override // tx2
    public final void S(String str) {
    }

    @Override // tx2
    public final void l(String str) {
    }

    @Override // tx2
    public final void p() {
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
