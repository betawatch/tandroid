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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f74 implements e13 {
    public final /* synthetic */ i94 a;

    public f74(i94 i94Var) {
        this.a = i94Var;
    }

    @Override // e13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
        i94 i94Var = this.a;
        n64 n64Var = i94Var.l0;
        if (n64Var.getAdapter() == i94Var.r0) {
            i94Var.x1.u(null, obj, null, obj2, z, i, i2);
        } else if (n64Var.getAdapter() == i94Var.n0) {
            i94Var.x1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // e13
    public final hh7 D() {
        return null;
    }

    @Override // e13
    public final boolean E() {
        return false;
    }

    @Override // e13
    public final void F(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof qx1) {
            ((qx1) eVar).Jb(document);
        }
    }

    @Override // e13
    public final boolean G() {
        return true;
    }

    @Override // e13
    public final boolean H(TLRPC.Document document) {
        return true;
    }

    @Override // e13
    public final void I(TLRPC.Document document) {
        ngd ngdVar = new ngd();
        ngdVar.sticker = c57.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(ngdVar, new sg(this, (byte) 23));
    }

    @Override // e13
    public final String J(boolean z) {
        i94 i94Var = this.a;
        if (z) {
            un9 adapter = i94Var.l0.getAdapter();
            n84 n84Var = i94Var.n0;
            if (adapter == n84Var) {
                return n84Var.x;
            }
            return null;
        }
        un9 adapter2 = i94Var.T.getAdapter();
        i84 i84Var = i94Var.W;
        if (adapter2 == i84Var) {
            return i84Var.w;
        }
        return null;
    }

    @Override // e13
    public final void K(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(hh7.V(document));
        valueOf.setSpan(new ao(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (an.g(valueOf)) {
            i94 i94Var = this.a;
            e eVar = i94Var.c2;
            (eVar != null ? w51.b0(eVar) : new w51(i94Var.r, i94Var.d2)).i(oo6.M0(2131751107, null)).j();
        }
    }

    @Override // e13
    public final boolean L() {
        return false;
    }

    @Override // e13
    public final w66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // e13
    public final void P(Object obj, Object obj2) {
        i94 i94Var = this.a;
        n64 n64Var = i94Var.l0;
        if (n64Var.getAdapter() == i94Var.r0 || n64Var.getAdapter() == i94Var.n0) {
            i94Var.x1.e(obj, obj2);
        }
    }

    @Override // e13
    public final boolean Q() {
        return false;
    }

    @Override // e13
    public final void T() {
        this.a.W();
    }

    @Override // e13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.x1.c(null, inputStickerSet, false);
    }

    @Override // e13
    public final boolean V(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = o24.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // e13
    public final Boolean Y(TLRPC.Document document) {
        TLRPC.User f;
        if (!aee.h(aee.w0).p() || (f = aee.h(aee.w0).f()) == null) {
            return null;
        }
        Long i = nee.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // e13
    public final boolean Z() {
        return true;
    }

    @Override // e13
    public final long a() {
        return this.a.x1.a();
    }

    @Override // e13
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override // e13
    public final boolean d() {
        return this.a.x1.d();
    }

    @Override // e13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // e13
    public final boolean f(TLRPC.Document document) {
        return this.a.x1.k();
    }

    @Override // e13
    public final boolean g() {
        return false;
    }

    @Override // e13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // e13
    public final boolean k() {
        i94 i94Var = this.a;
        return (i94Var.c2 == null && i94Var.y0) ? false : true;
    }

    @Override // e13
    public final boolean m() {
        return false;
    }

    @Override // e13
    public final boolean n(int i) {
        e eVar = this.a.c2;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof qx1) || !((qx1) eVar).U4()) {
            return false;
        }
        if (aee.h(aee.w0).p()) {
            return true;
        }
        return ((qx1) eVar).j() != null && nee.D(((qx1) eVar).j());
    }

    @Override // e13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.x(null, document, str, obj, null, z, i);
    }

    @Override // e13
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
        i94 i94Var = this.a;
        cnb.C0(i94Var.c2, c57.e0(i94Var.g1).o0(inputStickerSet, true), document);
    }

    @Override // e13
    public final boolean s() {
        return false;
    }

    @Override // e13
    public final void u(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = o24.h;
            hashMap.remove(str);
            ArrayList arrayList = o24.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                o24.a(o24.o[0]);
            }
            t74 t74Var = this.a.V;
            if (t74Var != null) {
                t74Var.F(false);
            }
        }
    }

    @Override // e13
    public final void w() {
        v74 v74Var = this.a.T;
        if (v74Var == null || v74Var.j3 == null) {
            return;
        }
        while (v74Var.j3.size() > 0) {
            u74 u74Var = (u74) v74Var.j3.valueAt(0);
            v74Var.j3.removeAt(0);
            if (u74Var != null) {
                if (u74Var.d.getBackground() instanceof RippleDrawable) {
                    u74Var.d.getBackground().setState(new int[0]);
                }
                u74Var.d.setPressed(false);
            }
        }
    }

    @Override // e13
    public final void x(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        i94 i94Var = this.a;
        FrameLayout frameLayout = i94Var.r;
        e eVar = i94Var.c2;
        bqd bqdVar = i94Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = aee.h(aee.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        wp7.w1(i94Var.g1).C5(emojiStatus, null);
        d34 d34Var = new d34(this, tL_emojiStatusEmpty, (byte) 2);
        if (document != null) {
            (eVar != null ? w51.b0(eVar) : new w51(frameLayout, bqdVar)).r(document, oo6.M0(2131745101, null), oo6.M0(2131743334, null), d34Var).j();
            return;
        }
        h51 h51Var = new h51(i94Var.getContext(), bqdVar);
        h51Var.b.setText(oo6.M0(2131745851, null));
        ImageView imageView = h51Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        hrd.s(imageView, fqd.t9, bqdVar, PorterDuff.Mode.MULTIPLY);
        n51 n51Var = new n51(bqdVar, i94Var.getContext(), true);
        n51Var.b = d34Var;
        h51Var.setButton(n51Var);
        if (eVar != null) {
            p51.g(eVar, h51Var, 1500).j();
        } else {
            p51.f(frameLayout, h51Var, 1500).j();
        }
    }

    @Override // e13
    public final boolean z() {
        return true;
    }

    @Override // e13
    public final void R() {
    }

    @Override // e13
    public final void v() {
    }

    @Override // e13
    public final void B(String str) {
    }

    @Override // e13
    public final void O(qoa qoaVar) {
    }

    @Override // e13
    public final void W(String str) {
    }

    @Override // e13
    public final void p(String str) {
    }

    @Override // e13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // e13
    public final void q(CharSequence charSequence, String str, ow1 ow1Var) {
    }
}
