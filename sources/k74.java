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
import org.telegram.tlgen.TLMethod_stickers_removeStickerFromSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k74 implements l13 {
    public final /* synthetic */ n94 a;

    public k74(n94 n94Var) {
        this.a = n94Var;
    }

    @Override // l13
    public final qh7 B() {
        return null;
    }

    @Override // l13
    public final boolean D() {
        return false;
    }

    @Override // l13
    public final void E(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof wx1) {
            ((wx1) eVar).Gb(document);
        }
    }

    @Override // l13
    public final boolean F() {
        return true;
    }

    @Override // l13
    public final boolean G(TLRPC.Document document) {
        return true;
    }

    @Override // l13
    public final void H(TLRPC.Document document) {
        TLMethod_stickers_removeStickerFromSet tLMethod_stickers_removeStickerFromSet = new TLMethod_stickers_removeStickerFromSet();
        tLMethod_stickers_removeStickerFromSet.sticker = i57.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(tLMethod_stickers_removeStickerFromSet, new ug(this, (byte) 23));
    }

    @Override // l13
    public final String I(boolean z) {
        n94 n94Var = this.a;
        if (z) {
            zn9 adapter = n94Var.l0.getAdapter();
            s84 s84Var = n94Var.n0;
            if (adapter == s84Var) {
                return s84Var.x;
            }
            return null;
        }
        zn9 adapter2 = n94Var.T.getAdapter();
        n84 n84Var = n94Var.W;
        if (adapter2 == n84Var) {
            return n84Var.w;
        }
        return null;
    }

    @Override // l13
    public final void K(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(qh7.V(document));
        valueOf.setSpan(new co(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (cn.g(valueOf)) {
            n94 n94Var = this.a;
            e eVar = n94Var.c2;
            (eVar != null ? b61.b0(eVar) : new b61(n94Var.r, n94Var.d2)).i(uo6.M0(2131751107, null)).j();
        }
    }

    @Override // l13
    public final boolean M() {
        return false;
    }

    @Override // l13
    public final d76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // l13
    public final void P(Object obj, Object obj2) {
        n94 n94Var = this.a;
        s64 s64Var = n94Var.l0;
        if (s64Var.getAdapter() == n94Var.r0 || s64Var.getAdapter() == n94Var.n0) {
            n94Var.x1.e(obj, obj2);
        }
    }

    @Override // l13
    public final boolean Q() {
        return false;
    }

    @Override // l13
    public final void S() {
        this.a.W();
    }

    @Override // l13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.x1.c(null, inputStickerSet, false);
    }

    @Override // l13
    public final boolean U(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = s24.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // l13
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        if (!yuc.h(yuc.w0).p() || (f = yuc.h(yuc.w0).f()) == null) {
            return null;
        }
        Long i = lvc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // l13
    public final boolean Z() {
        return true;
    }

    @Override // l13
    public final long a() {
        return this.a.x1.a();
    }

    @Override // l13
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override // l13
    public final boolean d() {
        return this.a.x1.d();
    }

    @Override // l13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // l13
    public final boolean f(TLRPC.Document document) {
        return this.a.x1.k();
    }

    @Override // l13
    public final boolean h() {
        return false;
    }

    @Override // l13
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // l13
    public final boolean l() {
        n94 n94Var = this.a;
        return (n94Var.c2 == null && n94Var.y0) ? false : true;
    }

    @Override // l13
    public final boolean n() {
        return false;
    }

    @Override // l13
    public final boolean o(int i) {
        e eVar = this.a.c2;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof wx1) || !((wx1) eVar).T4()) {
            return false;
        }
        if (yuc.h(yuc.w0).p()) {
            return true;
        }
        return ((wx1) eVar).j() != null && lvc.D(((wx1) eVar).j());
    }

    @Override // l13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.x(null, document, str, obj, null, z, i);
    }

    @Override // l13
    public final void r(TLRPC.Document document) {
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
        n94 n94Var = this.a;
        jnb.C0(n94Var.c2, i57.e0(n94Var.g1).o0(inputStickerSet, true), document);
    }

    @Override // l13
    public final boolean s() {
        return false;
    }

    @Override // l13
    public final void t(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = s24.h;
            hashMap.remove(str);
            ArrayList arrayList = s24.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                s24.a(s24.o[0]);
            }
            y74 y74Var = this.a.V;
            if (y74Var != null) {
                y74Var.F(false);
            }
        }
    }

    @Override // l13
    public final void v() {
        a84 a84Var = this.a.T;
        if (a84Var == null || a84Var.j3 == null) {
            return;
        }
        while (a84Var.j3.size() > 0) {
            z74 z74Var = (z74) a84Var.j3.valueAt(0);
            a84Var.j3.removeAt(0);
            if (z74Var != null) {
                if (z74Var.d.getBackground() instanceof RippleDrawable) {
                    z74Var.d.getBackground().setState(new int[0]);
                }
                z74Var.d.setPressed(false);
            }
        }
    }

    @Override // l13
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        n94 n94Var = this.a;
        FrameLayout frameLayout = n94Var.r;
        e eVar = n94Var.c2;
        z6c z6cVar = n94Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = yuc.h(yuc.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        cq7.w1(n94Var.g1).B5(emojiStatus, null);
        h34 h34Var = new h34(this, tL_emojiStatusEmpty, (byte) 2);
        if (document != null) {
            (eVar != null ? b61.b0(eVar) : new b61(frameLayout, z6cVar)).r(document, uo6.M0(2131745101, null), uo6.M0(2131743334, null), h34Var).j();
            return;
        }
        m51 m51Var = new m51(n94Var.getContext(), z6cVar);
        m51Var.b.setText(uo6.M0(2131745851, null));
        ImageView imageView = m51Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        f8c.s(imageView, d7c.t9, z6cVar, PorterDuff.Mode.MULTIPLY);
        s51 s51Var = new s51(z6cVar, n94Var.getContext(), true);
        s51Var.b = h34Var;
        m51Var.setButton(s51Var);
        if (eVar != null) {
            u51.g(eVar, m51Var, 1500).j();
        } else {
            u51.f(frameLayout, m51Var, 1500).j();
        }
    }

    @Override // l13
    public final boolean y() {
        return true;
    }

    @Override // l13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
        n94 n94Var = this.a;
        s64 s64Var = n94Var.l0;
        if (s64Var.getAdapter() == n94Var.r0) {
            n94Var.x1.u(null, obj, null, obj2, z, i, i2);
        } else if (s64Var.getAdapter() == n94Var.n0) {
            n94Var.x1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // l13
    public final void R() {
    }

    @Override // l13
    public final void u() {
    }

    @Override // l13
    public final void A(String str) {
    }

    @Override // l13
    public final void O(xoa xoaVar) {
    }

    @Override // l13
    public final void V(String str) {
    }

    @Override // l13
    public final void q(String str) {
    }

    @Override // l13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // l13
    public final void m(CharSequence charSequence, String str, uw1 uw1Var) {
    }
}
