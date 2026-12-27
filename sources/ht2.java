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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ht2 extends d01 implements m28, zf4, ql3 {
    public static final /* synthetic */ int O1 = 0;
    public final wb A1;
    public final wb B1;
    public final bd5 C1;
    public final bd5 D1;
    public final View E1;
    public final pt2 F1;
    public final boolean G1;
    public final e91 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public r26 M1;
    public r26 N1;
    public final bp0 k1;
    public final bp0 l1;
    public final yt1 m1;
    public final long n1;
    public TLRPC.Chat o1;
    public boolean p1;
    public y71 q1;
    public y71 r1;
    public final e s1;
    public final ct2 t1;
    public final bt2 u1;
    public final bt2 v1;
    public final hz4 w1;
    public final hz4 x1;
    public final np4 y1;
    public final qce z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht2(e eVar, long j, ArrayList arrayList, e91 e91Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        byte b = 1;
        c93 c93Var = c93.h;
        this.k1 = new bp0(1, this, c93Var, 350L, false);
        this.l1 = new bp0(2, this, c93Var, 350L, false);
        this.C1 = new bd5(2);
        this.D1 = new bd5(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        r26 r26Var = r26.e;
        this.M1 = r26Var;
        this.N1 = r26Var;
        an.T(getWindow());
        this.s1 = eVar;
        byte b2 = 0;
        this.G1 = arrayList != null;
        this.J1 = arrayList;
        this.H1 = e91Var;
        Context context = eVar.getContext();
        q28.f(this.a).b(this, q28.V);
        q28.f(this.a).b(this, 2);
        int i = fqd.U6;
        paint.setColor(fqd.u0(i, this.K0));
        G(i);
        this.b = new dt2(this, context);
        yt1 yt1Var = new yt1(b, context, this);
        this.m1 = yt1Var;
        int i2 = this.v0;
        yt1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, hyg.e(-1, -1, q28.D1));
        byte b3 = 9;
        this.A1 = new wb(b3, context, this);
        this.B1 = new wb(b3, context, this);
        hz4 hz4Var = new hz4(context, this.K0);
        this.w1 = hz4Var;
        hz4Var.setCloseButtonVisible(true);
        hz4Var.y = true;
        hz4Var.updateColors();
        String M0 = oo6.M0(2131745398, null);
        n7 n7Var = hz4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new at2(this, b2));
        hz4Var.setVisibility(8);
        hz4 hz4Var2 = new hz4(context, this.K0);
        this.x1 = hz4Var2;
        hz4Var2.setCloseButtonVisible(true);
        hz4Var2.y = true;
        hz4Var2.updateColors();
        String M02 = oo6.M0(2131745398, null);
        n7 n7Var2 = hz4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new at2(this, b));
        hz4Var2.setVisibility(8);
        qce qceVar = new qce(context, this.a, 0, false, new ws2(this, b2), new xs2(this, b2), null, this.K0);
        this.z1 = qceVar;
        qceVar.l(new ss2(this, b));
        qceVar.setClipToPadding(false);
        qceVar.setVisibility(8);
        qceVar.z1();
        qceVar.j3.r = false;
        qceVar.setPadding(0, an.M(52.0f) + an.m, 0, an.n);
        np4 np4Var = new np4(eVar);
        this.y1 = np4Var;
        np4Var.setVisibility(8);
        np4Var.setBackground(null);
        byte b4 = 16;
        np4Var.setChatPreviewDelegate(new yn2(b4));
        np4Var.setUiCallback(new vv6(this));
        np4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        bqd bqdVar = this.K0;
        pt2 pt2Var = new pt2(context2, bqdVar, new w51((FrameLayout) this.b, bqdVar), this.a, j);
        this.F1 = pt2Var;
        pt2Var.h = new rl2(this, eVar, b4);
        this.n1 = j;
        this.o1 = wp7.w1(this.a).O0(Long.valueOf(j));
        wp7.w1(this.a).P0(j);
        TLRPC.Chat chat = this.o1;
        this.p1 = chat != null && chat.collapsed_in_dialogs;
        dq4 dq4Var = new dq4(R.drawable.search_users_filled, 4, cm3.t(chat));
        dq4Var.f = this.o1;
        dq4Var.h = false;
        ArrayList arrayList2 = hz4Var.K;
        arrayList2.add(dq4Var);
        hz4Var.N = arrayList2.size() - 1;
        hz4Var.f();
        p0(fqd.u0(i, this.K0));
        this.u1 = new bt2(this, context, (byte) 1);
        this.t1 = new ct2(this, context);
        this.v1 = new bt2(this, context, (byte) 0);
        this.m1.setAdapter(new wq2(this, b));
        hz4Var.setCloseButtonOnClickListener(new ys2(this, b2));
        hz4Var2.setCloseButtonOnClickListener(new ys2(this, b));
        pt2Var.d();
        wp7.w1(this.a).j3(0, j, true);
        p51.a((FrameLayout) this.b, new d10((byte) 6));
        ViewGroup viewGroup = this.b;
        xs2 xs2Var = new xs2(this, b);
        WeakHashMap weakHashMap = dme.a;
        vle.i(viewGroup, xs2Var);
    }

    public final void A0(ArrayList arrayList, boolean z) {
        String str;
        int i = 0;
        if (!z) {
            arrayList.add(zae.G(99, (int) (an.q.y * 0.35f)));
            arrayList.add(zae.G(0, an.M(56.0f)));
        }
        if (this.J1 != null) {
            String lowerCase = (!z || (str = this.L1) == null) ? null : str.toLowerCase();
            ArrayList arrayList2 = this.J1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!z || TextUtils.isEmpty(lowerCase)) {
                    arrayList.add(zae.x(chat));
                } else {
                    String str2 = chat.title;
                    if (str2 != null && str2.toLowerCase().contains(lowerCase)) {
                        arrayList.add(zae.x(chat));
                    }
                }
            }
        }
    }

    public final void B0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = xg2.V(chat);
        if (xg2.T(chat)) {
            wp7.w1(this.a).d3(j2, j, false, z, new zs2(this, V, (byte) 0));
            return;
        }
        df dfVar = new df(3, null, getContext());
        dfVar.r(250L);
        wp7.w1(this.a).R(getContext(), -j2, null, new yr2(this, dfVar, j, z, (byte) 1), null);
    }

    @Override // d01
    public final void C() {
        q28.f(this.a).n(this, q28.V);
        q28.f(this.a).n(this, 2);
        super.C();
    }

    public final void C0(zae zaeVar) {
        Object obj = zaeVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (!this.G1) {
                new tr2(getContext(), this.o1, -chat.id, new ow1(this, chat, (byte) 12)).show();
            } else {
                this.H1.a(chat);
                dismiss();
            }
        }
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 1) {
            float a = hsg.a(f);
            float V1 = an.V1(0.9f, 1.0f, a);
            ct2 ct2Var = this.t1;
            ct2Var.a.setAlpha(a);
            ct2Var.a.setScaleX(V1);
            ct2Var.a.setScaleY(V1);
            ct2Var.a.setVisibility(a > 0.0f ? 0 : 8);
            float V12 = an.V1(0.9f, 1.0f, f);
            hz4 hz4Var = this.w1;
            hz4Var.setAlpha(f);
            hz4Var.setScaleX(V12);
            hz4Var.setScaleY(V12);
            hz4Var.setVisibility(f > 0.0f ? 0 : 8);
            ct2Var.d.setAlpha(a);
            ct2Var.d.setVisibility(a > 0.0f ? 0 : 8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(an.V1(0.95f, 1.0f, a));
            this.q1.setScaleY(an.V1(0.95f, 1.0f, a));
            this.q1.setVisibility(a > 0.0f ? 0 : 8);
            np4 np4Var = this.y1;
            np4Var.setAlpha(f);
            np4Var.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = hsg.a(f);
            float V13 = an.V1(0.9f, 1.0f, a2);
            bt2 bt2Var = this.v1;
            bt2Var.a.setAlpha(a2);
            bt2Var.a.setScaleX(V13);
            bt2Var.a.setScaleY(V13);
            bt2Var.a.setVisibility(a2 > 0.0f ? 0 : 8);
            float V14 = an.V1(0.9f, 1.0f, f);
            hz4 hz4Var2 = this.x1;
            hz4Var2.setAlpha(f);
            hz4Var2.setScaleX(V14);
            hz4Var2.setScaleY(V14);
            hz4Var2.setVisibility(f > 0.0f ? 0 : 8);
            bt2Var.d.setAlpha(a2);
            bt2Var.d.setVisibility(a2 > 0.0f ? 0 : 8);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(an.V1(0.95f, 1.0f, a2));
                this.r1.setScaleY(an.V1(0.95f, 1.0f, a2));
                this.r1.setVisibility(a2 > 0.0f ? 0 : 8);
            }
            qce qceVar = this.z1;
            qceVar.setAlpha(f);
            qceVar.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.V;
        long j = this.n1;
        ct2 ct2Var = this.t1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                ct2Var.d.j3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = wp7.A5;
            if ((intValue & TLObject.FLAG_13) == 0 && (num.intValue() & 2) == 0 && (num.intValue() & 8) == 0 && (num.intValue() & 16) == 0) {
                return;
            }
            TLRPC.Chat O0 = wp7.w1(this.a).O0(Long.valueOf(j));
            this.o1 = O0;
            ct2Var.a.setTitle(cm3.l(O0));
            ct2Var.h.g(this.o1, ct2Var.n);
        }
    }

    @Override // ql3
    public final void k(ul3 ul3Var) {
        if (wp7.w1(this.a).S1().J(ul3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ul3Var.getDialogId(), vob.a((pn9) ul3Var.getParent()));
        }
    }

    @Override // ql3
    public final boolean l() {
        return true;
    }

    @Override // d01
    public final void m0() {
        Paint paint = this.I1;
        try {
            super.m0();
            int u0 = fqd.u0(fqd.U6, this.K0);
            if (paint.getColor() != u0) {
                p0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ql3
    public final void o(ul3 ul3Var) {
        TLRPC.TL_forumTopic g;
        if (ul3Var.getMessage() == null || (g = wp7.w1(this.a).m4.g(-ul3Var.getDialogId(), hh7.i2(this.a, ul3Var.getMessage().k, true, false))) == null) {
            return;
        }
        ix4.m(this.s1, -ul3Var.getDialogId(), g, 0);
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        yt1 yt1Var = this.m1;
        if (yt1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        if (yt1Var.getCurrentPosition() == 2) {
            bp0 bp0Var = this.l1;
            if (bp0Var.f) {
                this.v1.d.i3.g1(1, this.N1.b);
                bp0Var.a(false, true);
                this.s0 = true;
                hz4 hz4Var = this.x1;
                an.x1(hz4Var.r);
                hz4Var.r.clearFocus();
                return;
            }
        }
        yt1Var.E(0);
    }

    @Override // d01
    public final boolean z() {
        if (this.k1.f || this.l1.f) {
            return false;
        }
        View currentView = this.m1.getCurrentView();
        if (currentView instanceof ft2) {
            return ((ft2) currentView).e;
        }
        return true;
    }

    public final boolean z0(zae zaeVar) {
        Object obj = zaeVar.H;
        if (!(obj instanceof ns2)) {
            return false;
        }
        ns2 ns2Var = (ns2) obj;
        long j = ns2Var.a;
        TLRPC.Chat O0 = wp7.w1(this.a).O0(Long.valueOf(-j));
        TLRPC.User b2 = wp7.w1(this.a).b2(Long.valueOf(j));
        e eVar = this.s1;
        if (b2 != null) {
            eVar.presentFragment(qx1.ra(b2.id));
            return true;
        }
        if (xg2.t0(O0) || xg2.j0(O0)) {
            eVar.presentFragment(qx1.ra(-O0.id));
            return true;
        }
        new is2(getContext(), O0, new be2(this, ns2Var, (byte) 22)).show();
        return true;
    }

    @Override // ql3
    public final void r() {
    }

    @Override // ql3
    public final void u(ul3 ul3Var) {
    }

    @Override // ql3
    public final void v(ul3 ul3Var) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    public ht2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
