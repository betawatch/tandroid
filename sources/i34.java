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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i34 implements gz2 {
    public final /* synthetic */ m54 a;

    public i34(m54 m54Var) {
        this.a = m54Var;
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
        tL_stickers_removeStickerFromSet.sticker = my6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new tf(this, (byte) 23));
    }

    @Override // gz2
    public final String D(boolean z) {
        m54 m54Var = this.a;
        if (z) {
            fg9 adapter = m54Var.i0.getAdapter();
            r44 r44Var = m54Var.k0;
            if (adapter == r44Var) {
                return r44Var.x;
            }
            return null;
        }
        fg9 adapter2 = m54Var.Q.getAdapter();
        m44 m44Var = m54Var.T;
        if (adapter2 == m44Var) {
            return m44Var.w;
        }
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(xa7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            m54 m54Var = this.a;
            e eVar = m54Var.Z1;
            (eVar != null ? m41.b0(eVar) : new m41(m54Var.r, m54Var.a2)).i(fi6.M0(2131751143, null)).j();
        }
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final q06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
        m54 m54Var = this.a;
        p24 p24Var = m54Var.i0;
        if (p24Var.getAdapter() == m54Var.o0 || p24Var.getAdapter() == m54Var.k0) {
            m54Var.u1.e(obj, obj2);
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
        ArrayList arrayList = oy3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        if (!wkc.h(wkc.t0).p() || (f = wkc.h(wkc.t0).f()) == null) {
            return null;
        }
        Long i = klc.i(f);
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
        m54 m54Var = this.a;
        return (m54Var.Z1 == null && m54Var.v0) ? false : true;
    }

    @Override // gz2
    public final boolean i() {
        return false;
    }

    @Override // gz2
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof gw1) || !((gw1) eVar).M4()) {
            return false;
        }
        if (wkc.h(wkc.t0).p()) {
            return true;
        }
        return ((gw1) eVar).h() != null && klc.D(((gw1) eVar).h());
    }

    @Override // gz2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // gz2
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
        m54 m54Var = this.a;
        meb.B0(m54Var.Z1, my6.d0(m54Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // gz2
    public final boolean n() {
        return false;
    }

    @Override // gz2
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = oy3.h;
            hashMap.remove(str);
            ArrayList arrayList = oy3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                oy3.a(oy3.o[0]);
            }
            w34 w34Var = this.a.S;
            if (w34Var != null) {
                w34Var.F(false);
            }
        }
    }

    @Override // gz2
    public final void q() {
        z34 z34Var = this.a.Q;
        if (z34Var == null || z34Var.n3 == null) {
            return;
        }
        while (z34Var.n3.size() > 0) {
            y34 y34Var = (y34) z34Var.n3.valueAt(0);
            z34Var.n3.removeAt(0);
            if (y34Var != null) {
                if (y34Var.d.getBackground() instanceof RippleDrawable) {
                    y34Var.d.getBackground().setState(new int[0]);
                }
                y34Var.d.setPressed(false);
            }
        }
    }

    @Override // gz2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        m54 m54Var = this.a;
        FrameLayout frameLayout = m54Var.r;
        e eVar = m54Var.Z1;
        rxb rxbVar = m54Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = wkc.h(wkc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ij7.s1(m54Var.d1).w5(emojiStatus, null);
        uj3 uj3Var = new uj3(this, tL_emojiStatusEmpty, (byte) 29);
        if (document != null) {
            (eVar != null ? m41.b0(eVar) : new m41(frameLayout, rxbVar)).r(document, fi6.M0(2131745179, null), fi6.M0(2131743443, null), uj3Var).j();
            return;
        }
        w31 w31Var = new w31(m54Var.getContext(), rxbVar);
        w31Var.b.setText(fi6.M0(2131745929, null));
        ImageView imageView = w31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        xyb.s(imageView, vxb.t9, rxbVar, PorterDuff.Mode.MULTIPLY);
        c41 c41Var = new c41(rxbVar, m54Var.getContext(), true);
        c41Var.b = uj3Var;
        w31Var.setButton(c41Var);
        if (eVar != null) {
            e41.g(eVar, w31Var, 1500).j();
        } else {
            e41.f(frameLayout, w31Var, 1500).j();
        }
    }

    @Override // gz2
    public final boolean t() {
        return true;
    }

    @Override // gz2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        m54 m54Var = this.a;
        p24 p24Var = m54Var.i0;
        if (p24Var.getAdapter() == m54Var.o0) {
            m54Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (p24Var.getAdapter() == m54Var.k0) {
            m54Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // gz2
    public final xa7 x() {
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
    public final void J(gga ggaVar) {
    }

    @Override // gz2
    public final void M() {
    }

    @Override // gz2
    public final void R(String str) {
    }

    @Override // gz2
    public final void l(String str) {
    }

    @Override // gz2
    public final void p() {
    }

    @Override // gz2
    public final void v(String str) {
    }

    @Override // gz2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }
}
