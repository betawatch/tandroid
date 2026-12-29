// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class l7a extends qjf implements ul4, ax7, np5 {
    public final ch9 A0;
    public final c7a B0;
    public ImageView C0;
    public i7a D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public r7 H0;
    public r7 I0;
    public r7 J0;
    public r7 K0;
    public r6 L0;
    public z5a M0;
    public final int N0;
    public boolean O0;
    public final an3 P0;
    public String Q0;
    public ml4 R0;
    public final vl4 S0;
    public int T0;
    public boolean U0;
    public final hm3 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public zia b1;
    public final ap0 c0;
    public kn0 c1;
    public final FrameLayout d0;
    public final le8 e0;
    public final y6a f0;
    public final re3 g0;
    public final e7a h0;
    public final xb6 i0;
    public final hg9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final y6a m0;
    public final xb6 n0;
    public final ch9 o0;
    public final g7a p0;
    public final FrameLayout q0;
    public final y6a r0;
    public final xb6 s0;
    public final ch9 t0;
    public final z6a u0;
    public final rt8 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final y6a y0;
    public final xb6 z0;

    public l7a(Activity activity, an3 an3Var, int i, int i2, int i3, long j, hm3 hm3Var) {
        super(activity, null);
        byte b = 0;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i4 = t9f.w0;
        this.N0 = i4;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = an3Var;
        this.V0 = hm3Var;
        re3 re3Var = new re3();
        this.g0 = re3Var;
        re3Var.c = (short) 150;
        re3Var.e = (short) 350;
        re3Var.f = (short) 0;
        re3Var.g = (short) 0;
        re3Var.d = (short) 0;
        re3Var.i = new OvershootInterpolator(1.1f);
        re3Var.o = i63.h;
        im3 im3Var = (im3) this;
        this.h0 = new e7a(im3Var, activity, an3Var, i, i2, re3Var, an3Var.J, an3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList v3 = an3Var.v3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < v3.size(); i5 = zkg.f(i5, 1, ((g0c) v3.get(i5)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        le8 le8Var = new le8((byte) 4, activity, im3Var);
        this.e0 = le8Var;
        le8Var.setItemAnimator(this.g0);
        le8Var.setPivotY(0.0f);
        le8Var.setClipToPadding(false);
        le8Var.setAdapter(this.h0);
        le8Var.setVerticalScrollBarEnabled(true);
        le8Var.setInstantClick(true);
        byte b3 = 2;
        le8Var.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
        xb6 xb6Var = new xb6(1, false);
        this.i0 = xb6Var;
        le8Var.setLayoutManager(xb6Var);
        le8Var.a2 = true;
        le8Var.b2 = false;
        le8Var.setOnScrollListener(new a7a(im3Var, an3Var, b3));
        byte b4 = 26;
        le8Var.J0(new um9(im3Var, b4));
        vl4 vl4Var = new vl4(this.P0);
        this.S0 = vl4Var;
        ov ovVar = vl4Var.b;
        ovVar.setClipToPadding(false);
        ovVar.l(new d7a(im3Var, b2));
        ovVar.J0(new um9(im3Var, b4));
        vl4Var.setUiCallback(this);
        vl4Var.setVisibility(8);
        vl4Var.setChatPreviewDelegate(hm3Var);
        lp4 lp4Var = new lp4(activity, null);
        lp4Var.setViewType(1);
        y6a y6aVar = new y6a(im3Var, activity, lp4Var, b3);
        this.f0 = y6aVar;
        y6aVar.d.setText(fj6.M0(2131747703, null));
        y6aVar.e.setVisibility(8);
        y6aVar.setVisibility(8);
        y6aVar.addView(lp4Var, 0);
        y6aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(y6aVar);
        frameLayout.addView(le8Var);
        frameLayout.addView(vl4Var);
        le8Var.setEmptyView(y6aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        f7a f7aVar = new f7a(im3Var);
        f7aVar.m = false;
        f7aVar.C = false;
        i63 i63Var = i63.h;
        f7aVar.o(i63Var);
        f7aVar.n(350L);
        ch9 ch9Var = new ch9(activity, null);
        this.o0 = ch9Var;
        ch9Var.setItemAnimator(f7aVar);
        ch9Var.setPivotY(0.0f);
        ch9Var.setVerticalScrollBarEnabled(true);
        ch9Var.setInstantClick(true);
        ch9Var.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
        xb6 xb6Var2 = new xb6(1, false);
        this.n0 = xb6Var2;
        ch9Var.setLayoutManager(xb6Var2);
        ch9Var.a2 = true;
        ch9Var.b2 = false;
        ch9Var.setClipToPadding(false);
        lp4 lp4Var2 = new lp4(activity, null);
        lp4Var2.setViewType(1);
        y6a y6aVar2 = new y6a(im3Var, activity, lp4Var2, (byte) 3);
        this.m0 = y6aVar2;
        y6aVar2.d.setText(fj6.M0(2131747703, null));
        y6aVar2.e.setVisibility(8);
        y6aVar2.setVisibility(8);
        y6aVar2.addView(lp4Var2, 0);
        y6aVar2.e(true, false);
        frameLayout2.addView(y6aVar2);
        frameLayout2.addView(ch9Var);
        ch9Var.setEmptyView(y6aVar2);
        g7a g7aVar = new g7a(im3Var, ch9Var, activity, this.N0, i3, an3Var);
        this.p0 = g7aVar;
        ch9Var.setAdapter(g7aVar);
        ch9Var.setOnScrollListener(new a7a(im3Var, an3Var, (byte) 3));
        ch9Var.J0(new um9(im3Var, (byte) 26));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        x6a x6aVar = new x6a(im3Var);
        x6aVar.m = false;
        x6aVar.C = false;
        x6aVar.o(i63Var);
        x6aVar.n(350L);
        ch9 ch9Var2 = new ch9(activity, null);
        this.t0 = ch9Var2;
        ch9Var2.setItemAnimator(x6aVar);
        ch9Var2.setPivotY(0.0f);
        ch9Var2.setClipToPadding(false);
        ch9Var2.setVerticalScrollBarEnabled(true);
        ch9Var2.setInstantClick(true);
        ch9Var2.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
        xb6 xb6Var3 = new xb6(1, false);
        this.s0 = xb6Var3;
        ch9Var2.setLayoutManager(xb6Var3);
        ch9Var2.a2 = true;
        ch9Var2.b2 = false;
        lp4 lp4Var3 = new lp4(activity, null);
        lp4Var3.setViewType(1);
        y6a y6aVar3 = new y6a(im3Var, activity, lp4Var3, b);
        this.r0 = y6aVar3;
        y6aVar3.d.setText(fj6.M0(2131747703, null));
        y6aVar3.e.setVisibility(8);
        y6aVar3.setVisibility(8);
        y6aVar3.addView(lp4Var3, 0);
        y6aVar3.e(true, false);
        frameLayout3.addView(y6aVar3);
        frameLayout3.addView(ch9Var2);
        ch9Var2.setEmptyView(y6aVar3);
        z6a z6aVar = new z6a(im3Var, ch9Var2, activity, this.N0, i3);
        this.u0 = z6aVar;
        ch9Var2.setAdapter(z6aVar);
        ch9Var2.setOnScrollListener(new a7a(im3Var, an3Var, b));
        ch9Var2.J0(new um9(im3Var, (byte) 26));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        b7a b7aVar = new b7a(im3Var);
        b7aVar.m = false;
        b7aVar.C = false;
        b7aVar.o(i63Var);
        b7aVar.n(350L);
        ch9 ch9Var3 = new ch9(activity, null);
        this.A0 = ch9Var3;
        ch9Var3.setItemAnimator(b7aVar);
        ch9Var3.setPivotY(0.0f);
        byte b5 = 1;
        ch9Var3.setVerticalScrollBarEnabled(true);
        ch9Var3.setInstantClick(true);
        ch9Var3.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
        xb6 xb6Var4 = new xb6(1, false);
        this.z0 = xb6Var4;
        ch9Var3.setLayoutManager(xb6Var4);
        ch9Var3.a2 = true;
        ch9Var3.b2 = false;
        ch9Var3.setClipToPadding(false);
        lp4 lp4Var4 = new lp4(activity, null);
        lp4Var4.setViewType(1);
        y6a y6aVar4 = new y6a(im3Var, activity, lp4Var4, b5);
        this.y0 = y6aVar4;
        y6aVar4.d.setText(fj6.M0(2131747703, null));
        y6aVar4.e.setVisibility(8);
        y6aVar4.setVisibility(8);
        y6aVar4.addView(lp4Var4, 0);
        y6aVar4.e(true, false);
        frameLayout4.addView(y6aVar4);
        frameLayout4.addView(ch9Var3);
        ch9Var3.setEmptyView(y6aVar4);
        c7a c7aVar = new c7a(im3Var, ch9Var3, activity, this.N0);
        this.B0 = c7aVar;
        ch9Var3.setAdapter(c7aVar);
        ch9Var3.setOnScrollListener(new a7a(im3Var, an3Var, b5));
        ch9Var3.J0(new um9(im3Var, (byte) 26));
        this.j0 = new hg9(le8Var, true);
        rt8 rt8Var = new rt8(activity, an3Var);
        this.v0 = rt8Var;
        l8f l8fVar = rt8Var.c;
        l8fVar.setClipToPadding(false);
        l8fVar.l(new d7a(im3Var, b));
        l8fVar.J0(new um9(im3Var, (byte) 26));
        ap0 ap0Var = new ap0(im3Var);
        this.c0 = ap0Var;
        setAdapter(ap0Var);
    }

    public static yv1 M(int i, dc7 dc7Var) {
        Bundle bundle = new Bundle();
        long E0 = dc7.E0(dc7Var.k);
        if (gj3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (gj3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            bxb O0 = mk7.w1(j5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", dc7Var.j1());
        return new yv1(bundle);
    }

    public static void Q(FrameLayout frameLayout, ch9 ch9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            ch9Var.y1(0, i, 0, i2);
        } else {
            ch9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ch9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            gjf gjfVar = this.Q;
            if (gjfVar != null && gjfVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            e7a e7aVar = this.h0;
            if (e7aVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((lm4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                e7aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            ap0 ap0Var = this.c0;
            ArrayList arrayList = (ArrayList) ap0Var.b;
            ArrayList arrayList2 = (ArrayList) ap0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((k7a) arrayList2.get(i2)).a == 3 && ((k7a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.N0;
        if (!t9f.h(i).p() && !mk7.w1(i).R3()) {
            for (dc7 dc7Var : this.F0.values()) {
                if (dc7Var.I0() != null && dc7Var.I0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        y6a y6aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        y6a y6aVar2 = this.f0;
        if (isEmpty) {
            y6aVar2.e.setVisibility(8);
        } else {
            y6aVar2.e.setVisibility(0);
            y6aVar2.e.setText(fj6.a0(null, null, 2131747701, str));
        }
        e7a e7aVar = this.h0;
        el3 el3Var = e7aVar.Y;
        long a = el3Var != null ? el3Var.a() : 0L;
        long j2 = i == 0 ? 0L : a;
        int i2 = 0;
        int i3 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.G0;
            if (i2 >= arrayList.size()) {
                break;
            }
            lm4 lm4Var = (lm4) arrayList.get(i2);
            byte b = lm4Var.d;
            if (b == 4) {
                TLObject tLObject = lm4Var.f;
                if (tLObject instanceof k2d) {
                    j = ((k2d) tLObject).id;
                } else if ((tLObject instanceof bxb) && !qe2.Y((bxb) tLObject)) {
                    j = -((bxb) lm4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                jm4 jm4Var = lm4Var.g;
                long j5 = jm4Var.b;
                j4 = jm4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        c7a c7aVar = this.B0;
        c7aVar.getClass();
        if (ul5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            mk7.w1(this.N0).N0(0L);
            g7a g7aVar = this.p0;
            ch9 ch9Var = g7aVar.d;
            ArrayList arrayList2 = g7aVar.W;
            ArrayList arrayList3 = g7aVar.X;
            ArrayList arrayList4 = g7aVar.Y;
            fd3 fd3Var = g7aVar.i0;
            g7aVar.X();
            if (!TextUtils.equals(str, g7aVar.h0)) {
                g7aVar.h0 = str;
                nm.r(fd3Var);
                boolean isEmpty2 = TextUtils.isEmpty(g7aVar.h0);
                ArrayList arrayList5 = g7aVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    g7aVar.O(true);
                    g7aVar.g0++;
                    z5 = false;
                    g7aVar.c0 = false;
                    g7aVar.d0 = false;
                    g7aVar.e0 = false;
                    g7aVar.f0 = 0;
                    if (ch9Var != null) {
                        ch9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    nm.i3(fd3Var, 1000L);
                    g7aVar.c0 = true;
                    g7aVar.d0 = true;
                    g7aVar.O(true);
                    if (ch9Var != null) {
                        z5 = false;
                        ch9Var.B0(0);
                    }
                }
                this.m0.b(this.T0, z5);
                return;
            }
            z5 = false;
            this.m0.b(this.T0, z5);
            return;
        }
        if (view == this.q0) {
            z6a z6aVar = this.u0;
            ch9 ch9Var2 = z6aVar.d;
            on3 on3Var = z6aVar.l0;
            if (TextUtils.equals(str, z6aVar.k0)) {
                z4 = false;
            } else {
                z6aVar.k0 = str;
                nm.r(on3Var);
                boolean isEmpty3 = TextUtils.isEmpty(z6aVar.k0);
                ArrayList arrayList6 = z6aVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    z6aVar.O(true);
                    z6aVar.j0++;
                    z4 = false;
                    z6aVar.f0 = false;
                    z6aVar.g0 = false;
                    z6aVar.h0 = false;
                    z6aVar.i0 = 0;
                    if (ch9Var2 != null) {
                        ch9Var2.B0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    nm.i3(on3Var, 1000L);
                    z6aVar.f0 = true;
                    z6aVar.g0 = true;
                    z6aVar.O(true);
                    if (ch9Var2 != null) {
                        ch9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z4);
            if (TextUtils.isEmpty(str)) {
                z6aVar.W();
                return;
            }
            return;
        }
        rt8 rt8Var = this.v0;
        if (view == rt8Var) {
            l8f l8fVar = rt8Var.c;
            ArrayList arrayList7 = rt8Var.n;
            if (TextUtils.equals(rt8Var.x, str)) {
                return;
            }
            if (rt8Var.O >= 0) {
                ConnectionsManager.getInstance(rt8Var.b).cancelRequest(rt8Var.O, true);
                rt8Var.O = -1;
            }
            rt8Var.w = false;
            rt8Var.L.setLoading(false);
            rt8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                rt8Var.r = 0;
                z3 = true;
                rt8Var.P++;
                rt8Var.s = false;
                arrayList7.clear();
                rt8Var.a(false);
            } else {
                z3 = true;
                rt8Var.b(str);
                rt8Var.r = 0;
                rt8Var.P++;
                rt8Var.s = false;
                arrayList7.clear();
            }
            rt8Var.d();
            l8fVar.B0(0);
            l8fVar.j3.O(z3);
            return;
        }
        if (view == this.x0) {
            if (ul5.Y(str, null) != null) {
                if (z) {
                    this.z0.g1(0, 0);
                }
                c7aVar.Z(str);
                this.y0.b(this.T0, false);
                return;
            }
            return;
        }
        if (view != this.d0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof vl4) {
                vl4 vl4Var = (vl4) view;
                vl4Var.setUseFromUserAsAvatar(a != 0);
                vl4Var.c.b(this.T0, false);
                vl4Var.h(j2, this.Y0, j6, j7, nm4.n3[((k7a) ((ArrayList) this.c0.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof z5a) {
                z5a z5aVar = (z5a) view;
                z5aVar.a.b(this.T0, false);
                z5aVar.O = str;
                z5aVar.d(false);
                return;
            }
            return;
        }
        vl4 vl4Var2 = this.S0;
        if (!(j2 == 0 && this.Y0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            vl4Var2.setTag(1);
            vl4Var2.i(this.R0, false);
            vl4Var2.animate().setListener(null).cancel();
            if (z) {
                vl4Var2.setVisibility(0);
                vl4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (vl4Var2.getVisibility() != 0) {
                    vl4Var2.setVisibility(0);
                    vl4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                vl4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            y6aVar = y6aVar2;
            this.S0.h(j2, this.Y0, j3, j4, null, i3, str, z2);
            y6aVar.setVisibility(8);
        } else {
            this.O0 = false;
            e7aVar.T(i3, str);
            e7aVar.E0 = this.R0;
            vl4Var2.animate().setListener(null).cancel();
            vl4Var2.i(null, false);
            if (z) {
                y6aVar2.e(!(e7aVar.H0 > 0), false);
                y6aVar2.e(e7aVar.H0 > 0, false);
            } else if (!e7aVar.M()) {
                y6aVar2.e(e7aVar.H0 > 0, true);
            }
            if (z) {
                vl4Var2.setVisibility(8);
            } else if (vl4Var2.getVisibility() != 8) {
                vl4Var2.animate().alpha(0.0f).setListener(new by8((Object) this, (byte) 16)).setDuration(150L).start();
            }
            vl4Var2.setTag(null);
            y6aVar = y6aVar2;
        }
        y6aVar.b(this.T0, false);
        vl4Var2.c.b(this.T0, false);
    }

    public final void R(boolean z) {
        bh9 bh9Var;
        bh9 bh9Var2;
        bh9 bh9Var3;
        el3 el3Var;
        if (this.E0 != z) {
            an3 an3Var = this.P0;
            if (z) {
                if (an3Var.getActionBar().D()) {
                    return;
                }
                if (!an3Var.getActionBar().e("search_view_pager")) {
                    this.L0 = an3Var.getActionBar().v("search_view_pager");
                    if (an3Var.a0) {
                        ImageView imageView = new ImageView(getContext());
                        this.C0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.C0.setImageDrawable(new ff0(true));
                        ane.s(this.C0, yle.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.C0;
                        int i = yle.t8;
                        ane.R(imageView2, yle.d0(yle.v0(null, i, false), 1, -1), null, ane.M(i), null);
                        this.C0.setOnClickListener(new xs8(this, (byte) 24));
                        this.L0.addView(this.C0, euh.p(54, 54, 0.0f, 16));
                    }
                    i7a i7aVar = new i7a(this.L0.getContext());
                    this.D0 = i7aVar;
                    i7aVar.setTextSize(18);
                    this.D0.setTypeface(nm.o());
                    i7a i7aVar2 = this.D0;
                    int i2 = yle.s8;
                    yu9 yu9Var = new yu9((byte) 27);
                    yu9 yu9Var2 = new yu9((byte) 28);
                    int P = ane.P(i2, -1, 0, 0.0f, null);
                    yu9Var2.a(P, i7aVar2);
                    ume w = ane.w(101, i7aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = yu9Var;
                    w.o = yu9Var2;
                    w.m = false;
                    w.g = P;
                    this.L0.addView(this.D0, euh.m(1.0f, 0, -1, an3Var.a0 ? 18 : 72, 0, 0));
                    this.D0.setOnTouchListener(new r52((byte) 19));
                    r7 g = this.L0.g(203, R.drawable.avd_speed, nm.M(54.0f), fj6.M0(2131754796, null));
                    this.H0 = g;
                    if (g.getIconView() != null) {
                        ane.s(this.H0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.I0 = this.L0.g(ex7.d3, R.drawable.msg_message, nm.M(54.0f), fj6.M0(2131754873, null));
                    this.J0 = this.L0.g(ex7.e3, R.drawable.msg_forward, nm.M(54.0f), fj6.M0(2131750505, null));
                    this.K0 = this.L0.g(ex7.f3, R.drawable.msg_delete, nm.M(54.0f), fj6.M0(2131751521, null));
                }
            }
            if (this.D0 != null) {
                e7a e7aVar = this.h0;
                ((ViewGroup.MarginLayoutParams) this.D0.getLayoutParams()).leftMargin = nm.M((an3Var.a0 ? 18 : 72) + (e7aVar != null && (el3Var = e7aVar.Y) != null && (el3Var.a() > 0L ? 1 : (el3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                i7a i7aVar3 = this.D0;
                i7aVar3.setLayoutParams(i7aVar3.getLayoutParams());
            }
            if (an3Var.getActionBar().getBackButton() != null && (an3Var.getActionBar().getBackButton().getDrawable() instanceof r97)) {
                ff0 ff0Var = new ff0(false);
                an3Var.getActionBar().setBackButtonDrawable(ff0Var);
                ff0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                nm.x1(an3Var.getParentActivity().getCurrentFocus());
                an3Var.getActionBar().X(null, null);
                this.D0.a(hashMap.size(), false);
                this.H0.setVisibility(O() ? 0 : 8);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            an3Var.getActionBar().C();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof vl4) && (bh9Var3 = ((vl4) getChildAt(i3)).d) != null) {
                    bh9Var3.f();
                }
                if (getChildAt(i3) instanceof z5a) {
                    ((z5a) getChildAt(i3)).d(true);
                }
            }
            vl4 vl4Var = this.S0;
            if (vl4Var != null && (bh9Var2 = vl4Var.d) != null) {
                bh9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof vl4) && (bh9Var = ((vl4) view).d) != null) {
                    bh9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        n(false);
        gjf gjfVar = this.Q;
        if (gjfVar != null) {
            gjfVar.b();
        }
    }

    @Override // np5
    public final void a(epb epbVar, RectF rectF) {
        epbVar.b = true;
    }

    @Override // ul4
    public final boolean b(ol4 ol4Var) {
        return this.F0.containsKey(ol4Var);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.l3;
        g7a g7aVar = this.p0;
        if (i == i3) {
            this.m0.e(mk7.w1(this.N0).N0(0L) != null, true);
            g7aVar.X();
            g7aVar.O(true);
            return;
        }
        if (i == ex7.A1 || i == ex7.r) {
            g7aVar.X();
            g7aVar.O(true);
        } else {
            if (i == ex7.X0) {
                this.u0.O(true);
                return;
            }
            if (i == ex7.G5) {
                Object obj = objArr[0];
                c7a c7aVar = this.B0;
                if (obj == c7aVar.W) {
                    c7aVar.O(true);
                }
            }
        }
    }

    @Override // np5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                ch9 ch9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        ch9Var = this.e0;
                    } else if (view == this.l0) {
                        ch9Var = this.o0;
                    } else if (view == this.q0) {
                        ch9Var = this.t0;
                    } else if (view == this.x0) {
                        ch9Var = this.A0;
                    } else {
                        z5a z5aVar = this.M0;
                        if (view == z5aVar) {
                            ch9Var = z5aVar.b;
                        } else {
                            rt8 rt8Var = this.v0;
                            if (view == rt8Var) {
                                ch9Var = rt8Var.c;
                            } else if (view instanceof vl4) {
                                ch9Var = ((vl4) view).b;
                            }
                        }
                    }
                }
                if (ch9Var != null) {
                    vm0.a(ch9Var, canvas, rectF, ch9Var, this);
                }
                if (view == frameLayout) {
                    vl4 vl4Var = this.S0;
                    if (vl4Var.getVisibility() == 0) {
                        ov ovVar = vl4Var.b;
                        vm0.a(ovVar, canvas, rectF, ovVar, this);
                    }
                }
            }
        }
    }

    @Override // ul4
    public final void g() {
        R(true);
    }

    public r6 getActionMode() {
        return this.L0;
    }

    public ArrayList<lm4> getCurrentSearchFilters() {
        return this.G0;
    }

    public z5a getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override // qjf
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.H0;
    }

    public pjf getTabsView() {
        return this.Q;
    }

    @Override // ul4
    public final void i(dc7 dc7Var, View view, int i) {
        boolean z;
        ol4 ol4Var = new ol4(dc7Var.j1(), dc7.E0(dc7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(ol4Var)) {
            hashMap.remove(ol4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(ol4Var, dc7Var);
        }
        if (hashMap.size() == 0) {
            R(false);
        } else {
            this.D0.a(hashMap.size(), true);
            r7 r7Var = this.I0;
            if (r7Var != null) {
                r7Var.setVisibility(hashMap.size() == 1 ? 0 : 8);
            }
            if (this.H0 != null) {
                boolean O = O();
                int i2 = O ? 0 : 8;
                if (this.H0.getVisibility() != i2) {
                    this.H0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.H0.getIconView().getDrawable();
                    ane.x(this, animatedVectorDrawable, yle.s8, null, PorterDuff.Mode.SRC_IN);
                    if (O) {
                        animatedVectorDrawable.start();
                    } else {
                        animatedVectorDrawable.reset();
                    }
                }
            }
            if (this.K0 != null) {
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    } else if (!((dc7) hashMap.get((ol4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.K0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof cpa) {
            ((cpa) view).b(hashMap.containsKey(ol4Var), true);
            return;
        }
        if (view instanceof rsa) {
            ((rsa) view).b(i, hashMap.containsKey(ol4Var), true);
            return;
        }
        if (view instanceof fpa) {
            ((fpa) view).f(hashMap.containsKey(ol4Var), true);
            return;
        }
        if (view instanceof yoa) {
            ((yoa) view).e(hashMap.containsKey(ol4Var), true);
        } else if (view instanceof sy2) {
            ((sy2) view).c(hashMap.containsKey(ol4Var), true);
        } else if (view instanceof yi3) {
            ((yi3) view).c0(hashMap.containsKey(ol4Var), true);
        }
    }

    @Override // ul4
    public final void m(dc7 dc7Var) {
        this.P0.presentFragment(M(this.N0, dc7Var));
        R(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zia ziaVar = this.b1;
        if (ziaVar != null) {
            ziaVar.a();
            this.b1 = null;
        }
        zia ziaVar2 = new zia(ex7.f(this.N0), this);
        ziaVar2.b(ex7.l3);
        ziaVar2.b(ex7.A1);
        ziaVar2.b(ex7.r);
        ziaVar2.b(ex7.X0);
        ziaVar2.b(ex7.G5);
        this.b1 = ziaVar2;
        this.k0 = true;
        g7a g7aVar = this.p0;
        if (g7aVar != null) {
            g7aVar.O(false);
        }
        z6a z6aVar = this.u0;
        if (z6aVar != null) {
            z6aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        zia ziaVar = this.b1;
        if (ziaVar != null) {
            ziaVar.a();
            this.b1 = null;
        }
    }

    @Override // ul4
    public final boolean q() {
        return this.E0;
    }

    @Override // qjf
    public final void r() {
        this.P0.L3();
    }

    public void setBlurredBackgroundDrawableFactory(kn0 kn0Var) {
        this.c1 = kn0Var;
    }

    public void setFilteredSearchViewDelegate(ml4 ml4Var) {
        this.R0 = ml4Var;
    }

    public void setKeyboardHeight(int i) {
        this.T0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof vl4) {
                ((vl4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof z5a) {
                ((z5a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.l0) {
                this.m0.b(i, z);
            }
        }
    }

    @Override // qjf
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        gjf gjfVar = this.Q;
        if (gjfVar != null) {
            gjfVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // qjf
    public final void t(View view, View view2, int i, int i2) {
        e7a e7aVar = this.h0;
        vl4 vl4Var = this.S0;
        if (i == 0) {
            if (vl4Var.getVisibility() == 0) {
                vl4Var.i(this.R0, false);
                e7aVar.E0 = null;
            } else {
                vl4Var.i(null, false);
                ml4 ml4Var = this.R0;
                e7aVar.E0 = ml4Var;
                if (ml4Var != null) {
                    ((ik3) ml4Var).h(false, null, e7aVar.C0, e7aVar.D0);
                }
            }
        } else if (view instanceof vl4) {
            ((vl4) view).i(this.R0, i2 == 0 && vl4Var.getVisibility() != 0);
        }
        if (view2 instanceof vl4) {
            ((vl4) view2).i(null, false);
        } else {
            e7aVar.E0 = null;
            vl4Var.i(null, false);
        }
    }
}
