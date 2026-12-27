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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g74 implements f13 {
    public final /* synthetic */ j94 a;

    public g74(j94 j94Var) {
        this.a = j94Var;
    }

    @Override // f13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
        j94 j94Var = this.a;
        o64 o64Var = j94Var.l0;
        if (o64Var.getAdapter() == j94Var.r0) {
            j94Var.x1.u(null, obj, null, obj2, z, i, i2);
        } else if (o64Var.getAdapter() == j94Var.n0) {
            j94Var.x1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // f13
    public final vh7 D() {
        return null;
    }

    @Override // f13
    public final boolean E() {
        return false;
    }

    @Override // f13
    public final void F(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof rx1) {
            ((rx1) eVar).Jb(document);
        }
    }

    @Override // f13
    public final boolean G() {
        return true;
    }

    @Override // f13
    public final boolean H(TLRPC.Document document) {
        return true;
    }

    @Override // f13
    public final void I(TLRPC.Document document) {
        xhd xhdVar = new xhd();
        xhdVar.sticker = q57.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(xhdVar, new sg(this, (byte) 23));
    }

    @Override // f13
    public final String J(boolean z) {
        j94 j94Var = this.a;
        if (z) {
            to9 adapter = j94Var.l0.getAdapter();
            o84 o84Var = j94Var.n0;
            if (adapter == o84Var) {
                return o84Var.x;
            }
            return null;
        }
        to9 adapter2 = j94Var.T.getAdapter();
        j84 j84Var = j94Var.W;
        if (adapter2 == j84Var) {
            return j84Var.w;
        }
        return null;
    }

    @Override // f13
    public final void K(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(vh7.V(document));
        valueOf.setSpan(new ao(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (an.g(valueOf)) {
            j94 j94Var = this.a;
            e eVar = j94Var.c2;
            (eVar != null ? x51.b0(eVar) : new x51(j94Var.r, j94Var.d2)).i(qo6.M0(2131751107, null)).j();
        }
    }

    @Override // f13
    public final boolean L() {
        return false;
    }

    @Override // f13
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // f13
    public final void P(Object obj, Object obj2) {
        j94 j94Var = this.a;
        o64 o64Var = j94Var.l0;
        if (o64Var.getAdapter() == j94Var.r0 || o64Var.getAdapter() == j94Var.n0) {
            j94Var.x1.e(obj, obj2);
        }
    }

    @Override // f13
    public final boolean Q() {
        return false;
    }

    @Override // f13
    public final void T() {
        this.a.W();
    }

    @Override // f13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.x1.c(null, inputStickerSet, false);
    }

    @Override // f13
    public final boolean V(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = p24.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // f13
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        if (!mfe.h(mfe.w0).p() || (f = mfe.h(mfe.w0).f()) == null) {
            return null;
        }
        Long i = zfe.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // f13
    public final boolean Z() {
        return true;
    }

    @Override // f13
    public final long a() {
        return this.a.x1.a();
    }

    @Override // f13
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override // f13
    public final boolean d() {
        return this.a.x1.d();
    }

    @Override // f13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // f13
    public final boolean f(TLRPC.Document document) {
        return this.a.x1.k();
    }

    @Override // f13
    public final boolean g() {
        return false;
    }

    @Override // f13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // f13
    public final boolean k() {
        j94 j94Var = this.a;
        return (j94Var.c2 == null && j94Var.y0) ? false : true;
    }

    @Override // f13
    public final boolean m() {
        return false;
    }

    @Override // f13
    public final boolean n(int i) {
        e eVar = this.a.c2;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof rx1) || !((rx1) eVar).U4()) {
            return false;
        }
        if (mfe.h(mfe.w0).p()) {
            return true;
        }
        return ((rx1) eVar).j() != null && zfe.D(((rx1) eVar).j());
    }

    @Override // f13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.x(null, document, str, obj, null, z, i);
    }

    @Override // f13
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
        j94 j94Var = this.a;
        bob.C0(j94Var.c2, q57.e0(j94Var.g1).o0(inputStickerSet, true), document);
    }

    @Override // f13
    public final boolean s() {
        return false;
    }

    @Override // f13
    public final void u(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = p24.h;
            hashMap.remove(str);
            ArrayList arrayList = p24.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                p24.a(p24.o[0]);
            }
            u74 u74Var = this.a.V;
            if (u74Var != null) {
                u74Var.F(false);
            }
        }
    }

    @Override // f13
    public final void w() {
        w74 w74Var = this.a.T;
        if (w74Var == null || w74Var.j3 == null) {
            return;
        }
        while (w74Var.j3.size() > 0) {
            v74 v74Var = (v74) w74Var.j3.valueAt(0);
            w74Var.j3.removeAt(0);
            if (v74Var != null) {
                if (v74Var.d.getBackground() instanceof RippleDrawable) {
                    v74Var.d.getBackground().setState(new int[0]);
                }
                v74Var.d.setPressed(false);
            }
        }
    }

    @Override // f13
    public final void x(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        j94 j94Var = this.a;
        FrameLayout frameLayout = j94Var.r;
        e eVar = j94Var.c2;
        krd krdVar = j94Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = mfe.h(mfe.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        kq7.w1(j94Var.g1).C5(emojiStatus, null);
        e34 e34Var = new e34(this, tL_emojiStatusEmpty, (byte) 2);
        if (document != null) {
            (eVar != null ? x51.b0(eVar) : new x51(frameLayout, krdVar)).r(document, qo6.M0(2131745101, null), qo6.M0(2131743334, null), e34Var).j();
            return;
        }
        i51 i51Var = new i51(j94Var.getContext(), krdVar);
        i51Var.b.setText(qo6.M0(2131745851, null));
        ImageView imageView = i51Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        qsd.s(imageView, ord.t9, krdVar, PorterDuff.Mode.MULTIPLY);
        o51 o51Var = new o51(krdVar, j94Var.getContext(), true);
        o51Var.b = e34Var;
        i51Var.setButton(o51Var);
        if (eVar != null) {
            q51.g(eVar, i51Var, 1500).j();
        } else {
            q51.f(frameLayout, i51Var, 1500).j();
        }
    }

    @Override // f13
    public final boolean z() {
        return true;
    }

    @Override // f13
    public final void R() {
    }

    @Override // f13
    public final void v() {
    }

    @Override // f13
    public final void B(String str) {
    }

    @Override // f13
    public final void O(ppa ppaVar) {
    }

    @Override // f13
    public final void W(String str) {
    }

    @Override // f13
    public final void p(String str) {
    }

    @Override // f13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // f13
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }
}
