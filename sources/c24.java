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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c24 implements xw2 {
    public final /* synthetic */ w34 a;

    public c24(w34 w34Var) {
        this.a = w34Var;
    }

    @Override // xw2
    public final void C0(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof wu1) {
            ((wu1) eVar).Jb(document);
        }
    }

    @Override // xw2
    public final boolean D0() {
        return true;
    }

    @Override // xw2
    public final void F(TLRPC.Document document) {
        q6c q6cVar;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                q6cVar = null;
                break;
            }
            jvb jvbVar = document.attributes.get(i);
            if ((jvbVar instanceof pvb) && (q6cVar = jvbVar.stickerset) != null) {
                break;
            } else {
                i++;
            }
        }
        w34 w34Var = this.a;
        l7b.B0(w34Var.c2, cw6.e0(w34Var.g1).o0(q6cVar, true), document);
    }

    @Override // xw2
    public final boolean H0(TLRPC.Document document) {
        return true;
    }

    @Override // xw2
    public final boolean I() {
        return false;
    }

    @Override // xw2
    public final void L(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = wx3.h;
            hashMap.remove(str);
            ArrayList arrayList = wx3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                wx3.a(wx3.o[0]);
            }
            l24 l24Var = this.a.V;
            if (l24Var != null) {
                l24Var.F(false);
            }
        }
    }

    @Override // xw2
    public final void O1() {
        this.a.W();
    }

    @Override // xw2
    public final void T() {
        n24 n24Var = this.a.T;
        if (n24Var == null || n24Var.j3 == null) {
            return;
        }
        while (n24Var.j3.size() > 0) {
            m24 m24Var = (m24) n24Var.j3.valueAt(0);
            n24Var.j3.removeAt(0);
            if (m24Var != null) {
                if (m24Var.d.getBackground() instanceof RippleDrawable) {
                    m24Var.d.getBackground().setState(new int[0]);
                }
                m24Var.d.setPressed(false);
            }
        }
    }

    @Override // xw2
    public final void T0(TLRPC.Document document) {
        tle tleVar = new tle();
        tleVar.sticker = cw6.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(tleVar, new hg(this, (byte) 23));
    }

    @Override // xw2
    public final String V0(boolean z) {
        w34 w34Var = this.a;
        if (z) {
            vb9 adapter = w34Var.l0.getAdapter();
            e34 e34Var = w34Var.n0;
            if (adapter == e34Var) {
                return e34Var.x;
            }
            return null;
        }
        vb9 adapter2 = w34Var.T.getAdapter();
        z24 z24Var = w34Var.W;
        if (adapter2 == z24Var) {
            return z24Var.w;
        }
        return null;
    }

    @Override // xw2
    public final boolean V1(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = wx3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // xw2
    public final long a() {
        return this.a.x1.a();
    }

    @Override // xw2
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override // xw2
    public final void b1(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.V(document));
        valueOf.setSpan(new pn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pm.g(valueOf)) {
            w34 w34Var = this.a;
            e eVar = w34Var.c2;
            (eVar != null ? j41.b0(eVar) : new j41(w34Var.r, w34Var.d2)).i(rf6.M0(2131751107, null)).j();
        }
    }

    @Override // xw2
    public final Boolean b2(TLRPC.Document document) {
        s8d f;
        if (!zhf.h(zhf.w0).p() || (f = zhf.h(zhf.w0).f()) == null) {
            return null;
        }
        Long i = iif.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // xw2
    public final boolean c1() {
        return false;
    }

    @Override // xw2
    public final boolean e() {
        return this.a.x1.e();
    }

    @Override // xw2
    public final boolean e2() {
        return true;
    }

    @Override // xw2
    public final hgc f() {
        return null;
    }

    @Override // xw2
    public final wx5 f1(ViewGroup viewGroup) {
        return null;
    }

    @Override // xw2
    public final void g0(TLRPC.Document document) {
        rwb rwbVar;
        w34 w34Var = this.a;
        FrameLayout frameLayout = w34Var.r;
        e eVar = w34Var.c2;
        wue wueVar = w34Var.d2;
        if (document == null) {
            rwbVar = new uwb();
        } else {
            swb swbVar = new swb();
            swbVar.document_id = document.id;
            rwbVar = swbVar;
        }
        s8d f = zhf.h(zhf.w0).f();
        Object uwbVar = f == null ? new uwb() : f.emoji_status;
        gg7.w1(w34Var.g1).A5(rwbVar, null);
        ly3 ly3Var = new ly3(this, uwbVar, (byte) 2);
        if (document != null) {
            (eVar != null ? j41.b0(eVar) : new j41(frameLayout, wueVar)).r(document, rf6.M0(2131745068, null), rf6.M0(2131743298, null), ly3Var).j();
            return;
        }
        u31 u31Var = new u31(w34Var.getContext(), wueVar);
        u31Var.b.setText(rf6.M0(2131745818, null));
        ImageView imageView = u31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        bwe.s(imageView, ave.t9, wueVar, PorterDuff.Mode.MULTIPLY);
        a41 a41Var = new a41(wueVar, w34Var.getContext(), true);
        a41Var.b = ly3Var;
        u31Var.setButton(a41Var);
        if (eVar != null) {
            c41.g(eVar, u31Var, 1500).j();
        } else {
            c41.f(frameLayout, u31Var, 1500).j();
        }
    }

    @Override // xw2
    public final boolean h0() {
        return true;
    }

    @Override // xw2
    public final boolean j(TLRPC.Document document) {
        return this.a.x1.i();
    }

    @Override // xw2
    public final boolean l() {
        return false;
    }

    @Override // xw2
    public final toc n() {
        return null;
    }

    @Override // xw2
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
        w34 w34Var = this.a;
        q14 q14Var = w34Var.l0;
        if (q14Var.getAdapter() == w34Var.r0) {
            w34Var.x1.s(null, obj, null, obj2, z, i, i2);
        } else if (q14Var.getAdapter() == w34Var.n0) {
            w34Var.x1.s(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // xw2
    public final void o1(Object obj, Object obj2) {
        w34 w34Var = this.a;
        q14 q14Var = w34Var.l0;
        if (q14Var.getAdapter() == w34Var.r0 || q14Var.getAdapter() == w34Var.n0) {
            w34Var.x1.c(obj, obj2);
        }
    }

    @Override // xw2
    public final boolean p() {
        w34 w34Var = this.a;
        return (w34Var.c2 == null && w34Var.y0) ? false : true;
    }

    @Override // xw2
    public final boolean p1() {
        return false;
    }

    @Override // xw2
    public final boolean r() {
        return false;
    }

    @Override // xw2
    public final boolean v(int i) {
        e eVar = this.a.c2;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof wu1) || !((wu1) eVar).U4()) {
            return false;
        }
        if (zhf.h(zhf.w0).p()) {
            return true;
        }
        return ((wu1) eVar).h() != null && iif.D(((wu1) eVar).h());
    }

    @Override // xw2
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.v(null, document, str, obj, null, z, i);
    }

    @Override // xw2
    public final z77 y0() {
        return null;
    }

    @Override // xw2
    public final void z(q6c q6cVar, boolean z) {
        if (q6cVar == null) {
            return;
        }
        this.a.x1.w(null, q6cVar, false);
    }

    @Override // xw2
    public final boolean z0() {
        return false;
    }

    @Override // xw2
    public final void C1() {
    }

    @Override // xw2
    public final void Q() {
    }

    @Override // xw2
    public final void E(String str) {
    }

    @Override // xw2
    public final void W1(String str) {
    }

    @Override // xw2
    public final void k1(bba bbaVar) {
    }

    @Override // xw2
    public final void t0(String str) {
    }

    @Override // xw2
    public final void J0(rzc rzcVar, String str) {
    }

    @Override // xw2
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }
}
