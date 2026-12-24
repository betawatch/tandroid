// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class gr2 extends ry0 implements tw7, nb4, ei3 {
    public static final /* synthetic */ int L1 = 0;
    public final t75 A1;
    public final View B1;
    public final or2 C1;
    public final boolean D1;
    public final r71 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public hx5 J1;
    public hx5 K1;
    public final mn0 h1;
    public final mn0 i1;
    public final ks1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public l61 n1;
    public l61 o1;
    public final e p1;
    public final br2 q1;
    public final ar2 r1;
    public final ar2 s1;
    public final ou4 t1;
    public final ou4 u1;
    public final vk4 v1;
    public final pmc w1;
    public final wb x1;
    public final wb y1;
    public final t75 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr2(e eVar, long j, ArrayList arrayList, r71 r71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        byte b = 1;
        a73 a73Var = a73.h;
        this.h1 = new mn0(1, this, a73Var, 350L, false);
        this.i1 = new mn0(2, this, a73Var, 350L, false);
        this.z1 = new t75(2);
        this.A1 = new t75(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        hx5 hx5Var = hx5.e;
        this.J1 = hx5Var;
        this.K1 = hx5Var;
        bm.T(getWindow());
        this.p1 = eVar;
        byte b2 = 0;
        this.D1 = arrayList != null;
        this.G1 = arrayList;
        this.E1 = r71Var;
        Context context = eVar.getContext();
        xw7.f(this.a).b(this, xw7.V);
        xw7.f(this.a).b(this, 2);
        int i = p0c.U6;
        paint.setColor(p0c.u0(i, this.H0));
        H(i);
        this.b = new cr2(this, context);
        ks1 ks1Var = new ks1(b, context, this);
        this.j1 = ks1Var;
        int i2 = this.s0;
        ks1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, n6f.e(-1, -1, xw7.D1));
        byte b3 = 9;
        this.x1 = new wb(b3, context, this);
        this.y1 = new wb(b3, context, this);
        ou4 ou4Var = new ou4(context, this.H0);
        this.t1 = ou4Var;
        ou4Var.setCloseButtonVisible(true);
        ou4Var.y = true;
        ou4Var.updateColors();
        String M0 = wi6.M0(2131745426, null);
        n7 n7Var = ou4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new yq2(this, b2));
        ou4Var.setVisibility(8);
        ou4 ou4Var2 = new ou4(context, this.H0);
        this.u1 = ou4Var2;
        ou4Var2.setCloseButtonVisible(true);
        ou4Var2.y = true;
        ou4Var2.updateColors();
        String M02 = wi6.M0(2131745426, null);
        n7 n7Var2 = ou4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new yq2(this, b));
        ou4Var2.setVisibility(8);
        pmc pmcVar = new pmc(context, this.a, 0, false, new uq2(this, b2), new vq2(this, b2), null, this.H0);
        this.w1 = pmcVar;
        pmcVar.l(new zq2(this, b2));
        pmcVar.setClipToPadding(false);
        pmcVar.setVisibility(8);
        pmcVar.z1();
        pmcVar.g3.r = false;
        pmcVar.setPadding(0, bm.M(52.0f) + bm.m, 0, bm.n);
        vk4 vk4Var = new vk4(eVar);
        this.v1 = vk4Var;
        vk4Var.setVisibility(8);
        vk4Var.setBackground(null);
        byte b4 = 15;
        vk4Var.setChatPreviewDelegate(new klf(b4));
        vk4Var.setUiCallback(new d65(this));
        vk4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        k0c k0cVar = this.H0;
        or2 or2Var = new or2(context2, k0cVar, new j41((FrameLayout) this.b, k0cVar), this.a, j);
        this.C1 = or2Var;
        or2Var.h = new a57(this, eVar, b4);
        this.k1 = j;
        this.l1 = pk7.u1(this.a).M0(Long.valueOf(j));
        pk7.u1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        this.m1 = chat != null && chat.collapsed_in_dialogs;
        ml4 ml4Var = new ml4(R.drawable.search_users_filled, 4, qi3.t(chat));
        ml4Var.f = this.l1;
        ml4Var.h = false;
        ArrayList arrayList2 = ou4Var.H;
        arrayList2.add(ml4Var);
        ou4Var.K = arrayList2.size() - 1;
        ou4Var.f();
        p0(p0c.u0(i, this.H0));
        this.r1 = new ar2(this, context, (byte) 1);
        this.q1 = new br2(this, context);
        this.s1 = new ar2(this, context, (byte) 0);
        this.j1.setAdapter(new wo2(this, b));
        ou4Var.setCloseButtonOnClickListener(new wq2(this, b2));
        ou4Var2.setCloseButtonOnClickListener(new wq2(this, b));
        or2Var.d();
        pk7.u1(this.a).g3(0, j, true);
        b41.a((FrameLayout) this.b, new a00((byte) 6));
        ViewGroup viewGroup = this.b;
        vq2 vq2Var = new vq2(this, b);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(viewGroup, vq2Var);
    }

    @Override // ry0
    public final boolean A() {
        if (this.h1.f || this.i1.f) {
            return false;
        }
        View currentView = this.j1.getCurrentView();
        if (currentView instanceof er2) {
            return ((er2) currentView).e;
        }
        return true;
    }

    public final void A0(ArrayList arrayList, boolean z) {
        String str;
        int i = 0;
        if (!z) {
            arrayList.add(ykc.G(99, (int) (bm.q.y * 0.35f)));
            arrayList.add(ykc.G(0, bm.M(56.0f)));
        }
        if (this.G1 != null) {
            String lowerCase = (!z || (str = this.I1) == null) ? null : str.toLowerCase();
            ArrayList arrayList2 = this.G1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!z || TextUtils.isEmpty(lowerCase)) {
                    arrayList.add(ykc.x(chat));
                } else {
                    String str2 = chat.title;
                    if (str2 != null && str2.toLowerCase().contains(lowerCase)) {
                        arrayList.add(ykc.x(chat));
                    }
                }
            }
        }
    }

    public final void B0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = bf2.V(chat);
        if (bf2.T(chat)) {
            pk7.u1(this.a).a3(j2, j, false, z, new xq2(this, V, (byte) 0));
            return;
        }
        de deVar = new de(3, null, getContext());
        deVar.r(250L);
        pk7.u1(this.a).R(getContext(), -j2, null, new xp2(this, deVar, j, z, (byte) 1), null);
    }

    public final void C0(ykc ykcVar) {
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (!this.D1) {
                new tp2(getContext(), this.l1, -chat.id, new nx1(this, chat, (byte) 11)).show();
            } else {
                this.E1.a(chat);
                dismiss();
            }
        }
    }

    @Override // ry0
    public final void E() {
        xw7.f(this.a).n(this, xw7.V);
        xw7.f(this.a).n(this, 2);
        super.E();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.V;
        long j = this.k1;
        br2 br2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                br2Var.d.g3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = pk7.w5;
            if ((intValue & TLObject.FLAG_13) == 0 && (num.intValue() & 2) == 0 && (num.intValue() & 8) == 0 && (num.intValue() & 16) == 0) {
                return;
            }
            TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(j));
            this.l1 = M0;
            br2Var.a.setTitle(qi3.l(M0));
            br2Var.h.g(this.l1, br2Var.n);
        }
    }

    @Override // ei3
    public final void k(ii3 ii3Var) {
        if (pk7.u1(this.a).Q1().J(ii3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ii3Var.getDialogId(), gib.a((bi9) ii3Var.getParent()));
        }
    }

    @Override // ei3
    public final boolean l() {
        return true;
    }

    @Override // ry0
    public final void l0() {
        Paint paint = this.F1;
        try {
            super.l0();
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (paint.getColor() != u0) {
                p0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ei3
    public final void o(ii3 ii3Var) {
        TLRPC.TL_forumTopic g;
        if (ii3Var.getMessage() == null || (g = pk7.u1(this.a).j4.g(-ii3Var.getDialogId(), fc7.f2(this.a, ii3Var.getMessage().k, true, false))) == null) {
            return;
        }
        ps4.m(this.p1, -ii3Var.getDialogId(), g, 0);
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        ks1 ks1Var = this.j1;
        if (ks1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        if (ks1Var.getCurrentPosition() == 2) {
            mn0 mn0Var = this.i1;
            if (mn0Var.f) {
                this.s1.d.f3.g1(1, this.K1.b);
                mn0Var.a(false, true);
                this.p0 = true;
                ou4 ou4Var = this.u1;
                bm.x1(ou4Var.r);
                ou4Var.r.clearFocus();
                return;
            }
        }
        ks1Var.E(0);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 1) {
            float a = kze.a(f);
            float V1 = bm.V1(0.9f, 1.0f, a);
            br2 br2Var = this.q1;
            br2Var.a.setAlpha(a);
            br2Var.a.setScaleX(V1);
            br2Var.a.setScaleY(V1);
            br2Var.a.setVisibility(a > 0.0f ? 0 : 8);
            float V12 = bm.V1(0.9f, 1.0f, f);
            ou4 ou4Var = this.t1;
            ou4Var.setAlpha(f);
            ou4Var.setScaleX(V12);
            ou4Var.setScaleY(V12);
            ou4Var.setVisibility(f > 0.0f ? 0 : 8);
            br2Var.d.setAlpha(a);
            br2Var.d.setVisibility(a > 0.0f ? 0 : 8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(bm.V1(0.95f, 1.0f, a));
            this.n1.setScaleY(bm.V1(0.95f, 1.0f, a));
            this.n1.setVisibility(a > 0.0f ? 0 : 8);
            vk4 vk4Var = this.v1;
            vk4Var.setAlpha(f);
            vk4Var.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = kze.a(f);
            float V13 = bm.V1(0.9f, 1.0f, a2);
            ar2 ar2Var = this.s1;
            ar2Var.a.setAlpha(a2);
            ar2Var.a.setScaleX(V13);
            ar2Var.a.setScaleY(V13);
            ar2Var.a.setVisibility(a2 > 0.0f ? 0 : 8);
            float V14 = bm.V1(0.9f, 1.0f, f);
            ou4 ou4Var2 = this.u1;
            ou4Var2.setAlpha(f);
            ou4Var2.setScaleX(V14);
            ou4Var2.setScaleY(V14);
            ou4Var2.setVisibility(f > 0.0f ? 0 : 8);
            ar2Var.d.setAlpha(a2);
            ar2Var.d.setVisibility(a2 > 0.0f ? 0 : 8);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(bm.V1(0.95f, 1.0f, a2));
                this.o1.setScaleY(bm.V1(0.95f, 1.0f, a2));
                this.o1.setVisibility(a2 > 0.0f ? 0 : 8);
            }
            pmc pmcVar = this.w1;
            pmcVar.setAlpha(f);
            pmcVar.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    public final boolean z0(ykc ykcVar) {
        Object obj = ykcVar.H;
        if (!(obj instanceof mq2)) {
            return false;
        }
        mq2 mq2Var = (mq2) obj;
        long j = mq2Var.a;
        TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-j));
        TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(j));
        e eVar = this.p1;
        if (Z1 != null) {
            eVar.presentFragment(zv1.fa(Z1.id));
            return true;
        }
        if (bf2.t0(M0) || bf2.j0(M0)) {
            eVar.presentFragment(zv1.fa(-M0.id));
            return true;
        }
        new hq2(getContext(), M0, new jc2(this, mq2Var, (byte) 20)).show();
        return true;
    }

    @Override // ei3
    public final void r() {
    }

    @Override // ei3
    public final void u(ii3 ii3Var) {
    }

    @Override // ei3
    public final void v(ii3 ii3Var) {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }

    public gr2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
