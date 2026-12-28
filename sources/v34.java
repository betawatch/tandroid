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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v34 implements ky2 {
    public final /* synthetic */ t54 a;

    public v34(t54 t54Var) {
        this.a = t54Var;
    }

    @Override // ky2
    public final boolean A0() {
        return false;
    }

    @Override // ky2
    public final boolean C1() {
        return false;
    }

    @Override // ky2
    public final void E0(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof yv1) {
            ((yv1) eVar).Jb(document);
        }
    }

    @Override // ky2
    public final boolean F0() {
        return true;
    }

    @Override // ky2
    public final void G(TLRPC.Document document) {
        x7c x7cVar;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                x7cVar = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (x7cVar = documentAttribute.stickerset) != null) {
                break;
            } else {
                i++;
            }
        }
        t54 t54Var = this.a;
        tcb.C0(t54Var.c2, sy6.e0(t54Var.g1).o0(x7cVar, true), document);
    }

    @Override // ky2
    public final boolean I() {
        return false;
    }

    @Override // ky2
    public final boolean J0(TLRPC.Document document) {
        return true;
    }

    @Override // ky2
    public final void M(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = nz3.h;
            hashMap.remove(str);
            ArrayList arrayList = nz3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                nz3.a(nz3.o[0]);
            }
            f44 f44Var = this.a.V;
            if (f44Var != null) {
                f44Var.F(false);
            }
        }
    }

    @Override // ky2
    public final void T1() {
        this.a.W();
    }

    @Override // ky2
    public final void V() {
        h44 h44Var = this.a.T;
        if (h44Var == null || h44Var.j3 == null) {
            return;
        }
        while (h44Var.j3.size() > 0) {
            g44 g44Var = (g44) h44Var.j3.valueAt(0);
            h44Var.j3.removeAt(0);
            if (g44Var != null) {
                if (g44Var.d.getBackground() instanceof RippleDrawable) {
                    g44Var.d.getBackground().setState(new int[0]);
                }
                g44Var.d.setPressed(false);
            }
        }
    }

    @Override // ky2
    public final void X0(TLRPC.Document document) {
        v9e v9eVar = new v9e();
        v9eVar.sticker = sy6.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(v9eVar, new fg(this, (byte) 23));
    }

    @Override // ky2
    public final String Z0(boolean z) {
        t54 t54Var = this.a;
        if (z) {
            of9 adapter = t54Var.l0.getAdapter();
            z44 z44Var = t54Var.n0;
            if (adapter == z44Var) {
                return z44Var.x;
            }
            return null;
        }
        of9 adapter2 = t54Var.T.getAdapter();
        u44 u44Var = t54Var.W;
        if (adapter2 == u44Var) {
            return u44Var.w;
        }
        return null;
    }

    @Override // ky2
    public final long a() {
        return this.a.x1.a();
    }

    @Override // ky2
    public final boolean a2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = nz3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // ky2
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override // ky2
    public final boolean e() {
        return this.a.x1.e();
    }

    @Override // ky2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // ky2
    public final void g0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        t54 t54Var = this.a;
        FrameLayout frameLayout = t54Var.r;
        e eVar = t54Var.c2;
        wie wieVar = t54Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        qzc f = b6f.h(b6f.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        gj7.w1(t54Var.g1).C5(emojiStatus, null);
        b04 b04Var = new b04(this, tL_emojiStatusEmpty, (byte) 2);
        if (document != null) {
            (eVar != null ? u41.b0(eVar) : new u41(frameLayout, wieVar)).r(document, ki6.M0(2131745101, null), ki6.M0(2131743334, null), b04Var).j();
            return;
        }
        f41 f41Var = new f41(t54Var.getContext(), wieVar);
        f41Var.b.setText(ki6.M0(2131745851, null));
        ImageView imageView = f41Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        cke.s(imageView, aje.t9, wieVar, PorterDuff.Mode.MULTIPLY);
        l41 l41Var = new l41(wieVar, t54Var.getContext(), true);
        l41Var.b = b04Var;
        f41Var.setButton(l41Var);
        if (eVar != null) {
            n41.g(eVar, f41Var, 1500).j();
        } else {
            n41.f(frameLayout, f41Var, 1500).j();
        }
    }

    @Override // ky2
    public final void h1(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(xa7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (nm.g(valueOf)) {
            t54 t54Var = this.a;
            e eVar = t54Var.c2;
            (eVar != null ? u41.b0(eVar) : new u41(t54Var.r, t54Var.d2)).i(ki6.M0(2131751107, null)).j();
        }
    }

    @Override // ky2
    public final boolean i(TLRPC.Document document) {
        return this.a.x1.i();
    }

    @Override // ky2
    public final boolean i1() {
        return false;
    }

    @Override // ky2
    public final Boolean j2(TLRPC.Document document) {
        qzc f;
        if (!b6f.h(b6f.w0).p() || (f = b6f.h(b6f.w0).f()) == null) {
            return null;
        }
        Long h = n6f.h(f);
        return Boolean.valueOf(document != null && (h == null || h.longValue() != document.id));
    }

    @Override // ky2
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override // ky2
    public final boolean m() {
        return false;
    }

    @Override // ky2
    public final boolean m2() {
        return true;
    }

    @Override // ky2
    public final boolean n0() {
        return true;
    }

    @Override // ky2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // ky2
    public final boolean q() {
        t54 t54Var = this.a;
        return (t54Var.c2 == null && t54Var.y0) ? false : true;
    }

    @Override // ky2
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
        t54 t54Var = this.a;
        j34 j34Var = t54Var.l0;
        if (j34Var.getAdapter() == t54Var.r0) {
            t54Var.x1.t(null, obj, null, obj2, z, i, i2);
        } else if (j34Var.getAdapter() == t54Var.n0) {
            t54Var.x1.t(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // ky2
    public final boolean s() {
        return false;
    }

    @Override // ky2
    public final boolean v(int i) {
        e eVar = this.a.c2;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof yv1) || !((yv1) eVar).U4()) {
            return false;
        }
        if (b6f.h(b6f.w0).p()) {
            return true;
        }
        return ((yv1) eVar).i() != null && n6f.D(((yv1) eVar).i());
    }

    @Override // ky2
    public final void w1(Object obj, Object obj2) {
        t54 t54Var = this.a;
        j34 j34Var = t54Var.l0;
        if (j34Var.getAdapter() == t54Var.r0 || j34Var.getAdapter() == t54Var.n0) {
            t54Var.x1.c(obj, obj2);
        }
    }

    @Override // ky2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.w(null, document, str, obj, null, z, i);
    }

    @Override // ky2
    public final void y(x7c x7cVar, boolean z) {
        if (x7cVar == null) {
            return;
        }
        this.a.x1.l(null, x7cVar, false);
    }

    @Override // ky2
    public final xa7 z0() {
        return null;
    }

    @Override // ky2
    public final void H1() {
    }

    @Override // ky2
    public final void S() {
    }

    @Override // ky2
    public final void B(String str) {
    }

    @Override // ky2
    public final void c2(String str) {
    }

    @Override // ky2
    public final void q1(ofa ofaVar) {
    }

    @Override // ky2
    public final void u0(String str) {
    }

    @Override // ky2
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ky2
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }
}
