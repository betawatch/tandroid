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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class q4a extends tqc implements fk4, ut7, hn5 {
    public n4a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public t7 E0;
    public t7 F0;
    public t7 G0;
    public t7 H0;
    public s6 I0;
    public c3a J0;
    public final int K0;
    public boolean L0;
    public final xl3 M0;
    public String N0;
    public wj4 O0;
    public final gk4 P0;
    public int Q0;
    public boolean R0;
    public final bu9 S0;
    public final int T0;
    public int U0;
    public final long V0;
    public final eo0 W;
    public int W0;
    public int X0;
    public zfa Y0;
    public nm0 Z0;
    public final FrameLayout a0;
    public final j3a b0;
    public final d4a c0;
    public final ee3 d0;
    public final j4a e0;
    public final l96 f0;
    public final gd9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final d4a j0;
    public final l96 k0;
    public final ce9 l0;
    public final l4a m0;
    public final FrameLayout n0;
    public final d4a o0;
    public final l96 p0;
    public final ce9 q0;
    public final e4a r0;
    public final iq8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final d4a v0;
    public final l96 w0;
    public final ce9 x0;
    public final h4a y0;
    public ImageView z0;

    public q4a(Activity activity, xl3 xl3Var, int i, int i2, int i3, long j, bu9 bu9Var) {
        super(activity, null);
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i4 = uic.t0;
        this.K0 = i4;
        this.U0 = 0;
        this.T0 = i3;
        this.V0 = j;
        this.M0 = xl3Var;
        this.S0 = bu9Var;
        ee3 ee3Var = new ee3();
        this.d0 = ee3Var;
        ee3Var.c = (short) 150;
        ee3Var.e = (short) 350;
        ee3Var.f = (short) 0;
        ee3Var.g = (short) 0;
        ee3Var.d = (short) 0;
        ee3Var.i = new OvershootInterpolator(1.1f);
        ee3Var.o = n63.h;
        el3 el3Var = (el3) this;
        this.e0 = new j4a(el3Var, activity, xl3Var, i, i2, ee3Var, xl3Var.G, xl3Var, activity);
        byte b = 1;
        if (i2 == 15) {
            ArrayList n3 = xl3Var.n3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < n3.size(); i5 = o7f.c(i5, 1, ((TLRPC.Dialog) n3.get(i5)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        j3a j3aVar = new j3a(b, activity, el3Var);
        this.b0 = j3aVar;
        j3aVar.setItemAnimator(this.d0);
        j3aVar.setPivotY(0.0f);
        j3aVar.setClipToPadding(false);
        j3aVar.setAdapter(this.e0);
        j3aVar.setVerticalScrollBarEnabled(true);
        j3aVar.setInstantClick(true);
        byte b2 = 2;
        j3aVar.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        l96 l96Var = new l96(1, false);
        this.f0 = l96Var;
        j3aVar.setLayoutManager(l96Var);
        j3aVar.X1 = true;
        j3aVar.Y1 = false;
        j3aVar.setOnScrollListener(new f4a(el3Var, xl3Var, b2));
        byte b3 = 8;
        j3aVar.H0(new lx9(el3Var, b3));
        gk4 gk4Var = new gk4(this.M0);
        this.P0 = gk4Var;
        xu xuVar = gk4Var.b;
        xuVar.setClipToPadding(false);
        xuVar.j(new i4a(el3Var, b));
        xuVar.H0(new lx9(el3Var, b3));
        gk4Var.setUiCallback(this);
        gk4Var.setVisibility(8);
        gk4Var.setChatPreviewDelegate(bu9Var);
        wn4 wn4Var = new wn4(activity, null);
        wn4Var.setViewType(1);
        d4a d4aVar = new d4a(el3Var, activity, wn4Var, b2);
        this.c0 = d4aVar;
        d4aVar.d.setText(fg6.M0(2131747846, null));
        d4aVar.e.setVisibility(8);
        d4aVar.setVisibility(8);
        d4aVar.addView(wn4Var, 0);
        d4aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(d4aVar);
        frameLayout.addView(j3aVar);
        frameLayout.addView(gk4Var);
        j3aVar.setEmptyView(d4aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        k4a k4aVar = new k4a(el3Var);
        k4aVar.m = false;
        k4aVar.C = false;
        n63 n63Var = n63.h;
        k4aVar.o(n63Var);
        k4aVar.n(350L);
        ce9 ce9Var = new ce9(activity, null);
        this.l0 = ce9Var;
        ce9Var.setItemAnimator(k4aVar);
        ce9Var.setPivotY(0.0f);
        ce9Var.setVerticalScrollBarEnabled(true);
        ce9Var.setInstantClick(true);
        ce9Var.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        l96 l96Var2 = new l96(1, false);
        this.k0 = l96Var2;
        ce9Var.setLayoutManager(l96Var2);
        ce9Var.X1 = true;
        ce9Var.Y1 = false;
        ce9Var.setClipToPadding(false);
        wn4 wn4Var2 = new wn4(activity, null);
        wn4Var2.setViewType(1);
        d4a d4aVar2 = new d4a(el3Var, activity, wn4Var2, (byte) 3);
        this.j0 = d4aVar2;
        d4aVar2.d.setText(fg6.M0(2131747846, null));
        d4aVar2.e.setVisibility(8);
        d4aVar2.setVisibility(8);
        d4aVar2.addView(wn4Var2, 0);
        d4aVar2.e(true, false);
        frameLayout2.addView(d4aVar2);
        frameLayout2.addView(ce9Var);
        ce9Var.setEmptyView(d4aVar2);
        l4a l4aVar = new l4a(el3Var, ce9Var, activity, this.K0, i3, xl3Var);
        this.m0 = l4aVar;
        ce9Var.setAdapter(l4aVar);
        ce9Var.setOnScrollListener(new f4a(el3Var, xl3Var, (byte) 3));
        ce9Var.H0(new lx9(el3Var, b3));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        c4a c4aVar = new c4a(el3Var);
        byte b4 = 0;
        c4aVar.m = false;
        c4aVar.C = false;
        c4aVar.o(n63Var);
        c4aVar.n(350L);
        ce9 ce9Var2 = new ce9(activity, null);
        this.q0 = ce9Var2;
        ce9Var2.setItemAnimator(c4aVar);
        ce9Var2.setPivotY(0.0f);
        ce9Var2.setClipToPadding(false);
        ce9Var2.setVerticalScrollBarEnabled(true);
        ce9Var2.setInstantClick(true);
        ce9Var2.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        l96 l96Var3 = new l96(1, false);
        this.p0 = l96Var3;
        ce9Var2.setLayoutManager(l96Var3);
        ce9Var2.X1 = true;
        ce9Var2.Y1 = false;
        wn4 wn4Var3 = new wn4(activity, null);
        wn4Var3.setViewType(1);
        d4a d4aVar3 = new d4a(el3Var, activity, wn4Var3, b4);
        this.o0 = d4aVar3;
        d4aVar3.d.setText(fg6.M0(2131747846, null));
        d4aVar3.e.setVisibility(8);
        d4aVar3.setVisibility(8);
        d4aVar3.addView(wn4Var3, 0);
        d4aVar3.e(true, false);
        frameLayout3.addView(d4aVar3);
        frameLayout3.addView(ce9Var2);
        ce9Var2.setEmptyView(d4aVar3);
        e4a e4aVar = new e4a(el3Var, ce9Var2, activity, this.K0, i3);
        this.r0 = e4aVar;
        ce9Var2.setAdapter(e4aVar);
        ce9Var2.setOnScrollListener(new f4a(el3Var, xl3Var, b4));
        ce9Var2.H0(new lx9(el3Var, b3));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        g4a g4aVar = new g4a(el3Var);
        g4aVar.m = false;
        g4aVar.C = false;
        g4aVar.o(n63Var);
        g4aVar.n(350L);
        ce9 ce9Var3 = new ce9(activity, null);
        this.x0 = ce9Var3;
        ce9Var3.setItemAnimator(g4aVar);
        ce9Var3.setPivotY(0.0f);
        byte b5 = 1;
        ce9Var3.setVerticalScrollBarEnabled(true);
        ce9Var3.setInstantClick(true);
        ce9Var3.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        l96 l96Var4 = new l96(1, false);
        this.w0 = l96Var4;
        ce9Var3.setLayoutManager(l96Var4);
        ce9Var3.X1 = true;
        ce9Var3.Y1 = false;
        ce9Var3.setClipToPadding(false);
        wn4 wn4Var4 = new wn4(activity, null);
        wn4Var4.setViewType(1);
        d4a d4aVar4 = new d4a(el3Var, activity, wn4Var4, b5);
        this.v0 = d4aVar4;
        d4aVar4.d.setText(fg6.M0(2131747846, null));
        d4aVar4.e.setVisibility(8);
        d4aVar4.setVisibility(8);
        d4aVar4.addView(wn4Var4, 0);
        d4aVar4.e(true, false);
        frameLayout4.addView(d4aVar4);
        frameLayout4.addView(ce9Var3);
        ce9Var3.setEmptyView(d4aVar4);
        h4a h4aVar = new h4a(el3Var, ce9Var3, activity, this.K0);
        this.y0 = h4aVar;
        ce9Var3.setAdapter(h4aVar);
        ce9Var3.setOnScrollListener(new f4a(el3Var, xl3Var, b5));
        ce9Var3.H0(new lx9(el3Var, b3));
        this.g0 = new gd9(j3aVar, true);
        iq8 iq8Var = new iq8(activity, xl3Var);
        this.s0 = iq8Var;
        mhc mhcVar = iq8Var.c;
        mhcVar.setClipToPadding(false);
        mhcVar.j(new i4a(el3Var, (byte) 0));
        mhcVar.H0(new lx9(el3Var, b3));
        eo0 eo0Var = new eo0(el3Var);
        this.W = eo0Var;
        setAdapter(eo0Var);
    }

    public static gw1 M(int i, k97 k97Var) {
        Bundle bundle = new Bundle();
        long B0 = k97.B0(k97Var.k);
        if (ai3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (ai3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = qh7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", k97Var.f1());
        return new gw1(bundle);
    }

    public static void Q(FrameLayout frameLayout, ce9 ce9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            ce9Var.x1(0, i, 0, i2);
        } else {
            ce9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ce9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            iqc iqcVar = this.N;
            if (iqcVar != null && iqcVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            j4a j4aVar = this.e0;
            if (j4aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((xk4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                j4aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            eo0 eo0Var = this.W;
            ArrayList arrayList = (ArrayList) eo0Var.b;
            ArrayList arrayList2 = (ArrayList) eo0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((p4a) arrayList2.get(i2)).a == 3 && ((p4a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.K0;
        if (!uic.h(i).p() && !qh7.s1(i).N3()) {
            for (k97 k97Var : this.C0.values()) {
                if (k97Var.F0() != null && k97Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        d4a d4aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        d4a d4aVar2 = this.c0;
        if (isEmpty) {
            d4aVar2.e.setVisibility(8);
        } else {
            d4aVar2.e.setVisibility(0);
            d4aVar2.e.setText(fg6.a0(null, null, 2131747844, str));
        }
        j4a j4aVar = this.e0;
        gl3 gl3Var = j4aVar.V;
        long a = gl3Var != null ? gl3Var.a() : 0L;
        long j2 = i == 0 ? 0L : a;
        int i2 = 0;
        int i3 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i2 >= arrayList.size()) {
                break;
            }
            xk4 xk4Var = (xk4) arrayList.get(i2);
            byte b = xk4Var.d;
            if (b == 4) {
                TLObject tLObject = xk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !se2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) xk4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                vk4 vk4Var = xk4Var.g;
                long j5 = vk4Var.b;
                j4 = vk4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        h4a h4aVar = this.y0;
        h4aVar.getClass();
        if (nj5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            qh7.s1(this.K0).L0(0L);
            l4a l4aVar = this.m0;
            ce9 ce9Var = l4aVar.d;
            ArrayList arrayList2 = l4aVar.T;
            ArrayList arrayList3 = l4aVar.U;
            ArrayList arrayList4 = l4aVar.V;
            hf3 hf3Var = l4aVar.f0;
            l4aVar.X();
            if (!TextUtils.equals(str, l4aVar.e0)) {
                l4aVar.e0 = str;
                ul.r(hf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(l4aVar.e0);
                ArrayList arrayList5 = l4aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    l4aVar.O(true);
                    l4aVar.d0++;
                    z5 = false;
                    l4aVar.Z = false;
                    l4aVar.a0 = false;
                    l4aVar.b0 = false;
                    l4aVar.c0 = 0;
                    if (ce9Var != null) {
                        ce9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    ul.f3(hf3Var, 1000L);
                    l4aVar.Z = true;
                    l4aVar.a0 = true;
                    l4aVar.O(true);
                    if (ce9Var != null) {
                        z5 = false;
                        ce9Var.z0(0);
                    }
                }
                this.j0.b(this.Q0, z5);
                return;
            }
            z5 = false;
            this.j0.b(this.Q0, z5);
            return;
        }
        if (view == this.n0) {
            e4a e4aVar = this.r0;
            ce9 ce9Var2 = e4aVar.d;
            km3 km3Var = e4aVar.i0;
            if (TextUtils.equals(str, e4aVar.h0)) {
                z4 = false;
            } else {
                e4aVar.h0 = str;
                ul.r(km3Var);
                boolean isEmpty3 = TextUtils.isEmpty(e4aVar.h0);
                ArrayList arrayList6 = e4aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    e4aVar.O(true);
                    e4aVar.g0++;
                    z4 = false;
                    e4aVar.c0 = false;
                    e4aVar.d0 = false;
                    e4aVar.e0 = false;
                    e4aVar.f0 = 0;
                    if (ce9Var2 != null) {
                        ce9Var2.z0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    ul.f3(km3Var, 1000L);
                    e4aVar.c0 = true;
                    e4aVar.d0 = true;
                    e4aVar.O(true);
                    if (ce9Var2 != null) {
                        ce9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z4);
            if (TextUtils.isEmpty(str)) {
                e4aVar.W();
                return;
            }
            return;
        }
        iq8 iq8Var = this.s0;
        if (view == iq8Var) {
            mhc mhcVar = iq8Var.c;
            ArrayList arrayList7 = iq8Var.n;
            if (TextUtils.equals(iq8Var.x, str)) {
                return;
            }
            if (iq8Var.L >= 0) {
                ConnectionsManager.getInstance(iq8Var.b).cancelRequest(iq8Var.L, true);
                iq8Var.L = -1;
            }
            iq8Var.w = false;
            iq8Var.I.setLoading(false);
            iq8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                iq8Var.r = 0;
                z3 = true;
                iq8Var.M++;
                iq8Var.s = false;
                arrayList7.clear();
                iq8Var.a(false);
            } else {
                z3 = true;
                iq8Var.b(str);
                iq8Var.r = 0;
                iq8Var.M++;
                iq8Var.s = false;
                arrayList7.clear();
            }
            iq8Var.d();
            mhcVar.z0(0);
            mhcVar.h3.O(z3);
            return;
        }
        if (view == this.u0) {
            if (nj5.Y(str, null) != null) {
                if (z) {
                    this.w0.g1(0, 0);
                }
                h4aVar.Z(str);
                this.v0.b(this.Q0, false);
                return;
            }
            return;
        }
        if (view != this.a0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof gk4) {
                gk4 gk4Var = (gk4) view;
                gk4Var.setUseFromUserAsAvatar(a != 0);
                gk4Var.c.b(this.Q0, false);
                gk4Var.h(j2, this.V0, j6, j7, zk4.l3[((p4a) ((ArrayList) this.W.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof c3a) {
                c3a c3aVar = (c3a) view;
                c3aVar.a.b(this.Q0, false);
                c3aVar.L = str;
                c3aVar.d(false);
                return;
            }
            return;
        }
        gk4 gk4Var2 = this.P0;
        if (!(j2 == 0 && this.V0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            gk4Var2.setTag(1);
            gk4Var2.i(this.O0, false);
            gk4Var2.animate().setListener(null).cancel();
            if (z) {
                gk4Var2.setVisibility(0);
                gk4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (gk4Var2.getVisibility() != 0) {
                    gk4Var2.setVisibility(0);
                    gk4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                gk4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            d4aVar = d4aVar2;
            this.P0.h(j2, this.V0, j3, j4, null, i3, str, z2);
            d4aVar.setVisibility(8);
        } else {
            this.L0 = false;
            j4aVar.T(i3, str);
            j4aVar.B0 = this.O0;
            gk4Var2.animate().setListener(null).cancel();
            gk4Var2.i(null, false);
            if (z) {
                d4aVar2.e(!(j4aVar.E0 > 0), false);
                d4aVar2.e(j4aVar.E0 > 0, false);
            } else if (!j4aVar.M()) {
                d4aVar2.e(j4aVar.E0 > 0, true);
            }
            if (z) {
                gk4Var2.setVisibility(8);
            } else if (gk4Var2.getVisibility() != 8) {
                gk4Var2.animate().alpha(0.0f).setListener(new g59((Object) this, (byte) 9)).setDuration(150L).start();
            }
            gk4Var2.setTag(null);
            d4aVar = d4aVar2;
        }
        d4aVar.b(this.Q0, false);
        gk4Var2.c.b(this.Q0, false);
    }

    public final void R(boolean z) {
        be9 be9Var;
        be9 be9Var2;
        be9 be9Var3;
        gl3 gl3Var;
        if (this.B0 != z) {
            xl3 xl3Var = this.M0;
            if (z) {
                if (xl3Var.getActionBar().C()) {
                    return;
                }
                if (!xl3Var.getActionBar().f("search_view_pager")) {
                    this.I0 = xl3Var.getActionBar().u("search_view_pager");
                    if (xl3Var.X) {
                        ImageView imageView = new ImageView(getContext());
                        this.z0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.z0.setImageDrawable(new je0(true));
                        qwb.s(this.z0, svb.y8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.z0;
                        int i = svb.z8;
                        qwb.R(imageView2, svb.f0(svb.x0(null, i, false), 1, -1), null, qwb.M(i), null);
                        this.z0.setOnClickListener(new gu8(this, (byte) 19));
                        this.I0.addView(this.z0, n0f.p(54, 54, 0.0f, 16));
                    }
                    n4a n4aVar = new n4a(this.I0.getContext());
                    this.A0 = n4aVar;
                    n4aVar.setTextSize(18);
                    this.A0.setTypeface(ul.o());
                    n4a n4aVar2 = this.A0;
                    int i2 = svb.y8;
                    kw9 kw9Var = new kw9((byte) 22);
                    kw9 kw9Var2 = new kw9((byte) 23);
                    int P = qwb.P(i2, -1, 0, 0.0f, null);
                    kw9Var2.e(P, n4aVar2);
                    kwb w = qwb.w(101, n4aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = kw9Var;
                    w.o = kw9Var2;
                    w.m = false;
                    w.g = P;
                    this.I0.addView(this.A0, n0f.m(1.0f, 0, -1, xl3Var.X ? 18 : 72, 0, 0));
                    this.A0.setOnTouchListener(new i12((byte) 23));
                    t7 h = this.I0.h(203, R.drawable.avd_speed, ul.M(54.0f), fg6.M0(2131754796, null));
                    this.E0 = h;
                    if (h.getIconView() != null) {
                        qwb.s(this.E0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.F0 = this.I0.h(yt7.d3, R.drawable.msg_message, ul.M(54.0f), fg6.M0(2131754873, null));
                    this.G0 = this.I0.h(yt7.e3, R.drawable.msg_forward, ul.M(54.0f), fg6.M0(2131750540, null));
                    this.H0 = this.I0.h(yt7.f3, R.drawable.msg_delete, ul.M(54.0f), fg6.M0(2131751556, null));
                }
            }
            if (this.A0 != null) {
                j4a j4aVar = this.e0;
                ((ViewGroup.MarginLayoutParams) this.A0.getLayoutParams()).leftMargin = ul.M((xl3Var.X ? 18 : 72) + (j4aVar != null && (gl3Var = j4aVar.V) != null && (gl3Var.a() > 0L ? 1 : (gl3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                n4a n4aVar3 = this.A0;
                n4aVar3.setLayoutParams(n4aVar3.getLayoutParams());
            }
            if (xl3Var.getActionBar().getBackButton() != null && (xl3Var.getActionBar().getBackButton().getDrawable() instanceof w67)) {
                je0 je0Var = new je0(false);
                xl3Var.getActionBar().setBackButtonDrawable(je0Var);
                je0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                ul.v1(xl3Var.getParentActivity().getCurrentFocus());
                xl3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                this.E0.setVisibility(O() ? 0 : 8);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            xl3Var.getActionBar().B();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof gk4) && (be9Var3 = ((gk4) getChildAt(i3)).d) != null) {
                    be9Var3.f();
                }
                if (getChildAt(i3) instanceof c3a) {
                    ((c3a) getChildAt(i3)).d(true);
                }
            }
            gk4 gk4Var = this.P0;
            if (gk4Var != null && (be9Var2 = gk4Var.d) != null) {
                be9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof gk4) && (be9Var = ((gk4) view).d) != null) {
                    be9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        l(false);
        iqc iqcVar = this.N;
        if (iqcVar != null) {
            iqcVar.y.f();
        }
    }

    @Override // hn5
    public final void a(imb imbVar, RectF rectF) {
        imbVar.b = true;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.i3;
        l4a l4aVar = this.m0;
        if (i == i3) {
            this.j0.e(qh7.s1(this.K0).L0(0L) != null, true);
            l4aVar.X();
            l4aVar.O(true);
            return;
        }
        if (i == yt7.A1 || i == yt7.r) {
            l4aVar.X();
            l4aVar.O(true);
        } else {
            if (i == yt7.X0) {
                this.r0.O(true);
                return;
            }
            if (i == yt7.C5) {
                Object obj = objArr[0];
                h4a h4aVar = this.y0;
                if (obj == h4aVar.T) {
                    h4aVar.O(true);
                }
            }
        }
    }

    @Override // fk4
    public final boolean e(yj4 yj4Var) {
        return this.C0.containsKey(yj4Var);
    }

    @Override // hn5
    public final void f(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                ce9 ce9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        ce9Var = this.b0;
                    } else if (view == this.i0) {
                        ce9Var = this.l0;
                    } else if (view == this.n0) {
                        ce9Var = this.q0;
                    } else if (view == this.u0) {
                        ce9Var = this.x0;
                    } else {
                        c3a c3aVar = this.J0;
                        if (view == c3aVar) {
                            ce9Var = c3aVar.b;
                        } else {
                            iq8 iq8Var = this.s0;
                            if (view == iq8Var) {
                                ce9Var = iq8Var.c;
                            } else if (view instanceof gk4) {
                                ce9Var = ((gk4) view).b;
                            }
                        }
                    }
                }
                if (ce9Var != null) {
                    yl0.a(ce9Var, canvas, rectF, ce9Var, this);
                }
                if (view == frameLayout) {
                    gk4 gk4Var = this.P0;
                    if (gk4Var.getVisibility() == 0) {
                        xu xuVar = gk4Var.b;
                        yl0.a(xuVar, canvas, rectF, xuVar, this);
                    }
                }
            }
        }
    }

    public s6 getActionMode() {
        return this.I0;
    }

    public ArrayList<xk4> getCurrentSearchFilters() {
        return this.D0;
    }

    public c3a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.T0;
    }

    @Override // tqc
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.E0;
    }

    public sqc getTabsView() {
        return this.N;
    }

    @Override // fk4
    public final void i() {
        R(true);
    }

    @Override // fk4
    public final void o(k97 k97Var, View view, int i) {
        boolean z;
        yj4 yj4Var = new yj4(k97Var.f1(), k97.B0(k97Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(yj4Var)) {
            hashMap.remove(yj4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(yj4Var, k97Var);
        }
        if (hashMap.size() == 0) {
            R(false);
        } else {
            this.A0.a(hashMap.size(), true);
            t7 t7Var = this.F0;
            if (t7Var != null) {
                t7Var.setVisibility(hashMap.size() == 1 ? 0 : 8);
            }
            if (this.E0 != null) {
                boolean O = O();
                int i2 = O ? 0 : 8;
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    qwb.x(this, animatedVectorDrawable, svb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (O) {
                        animatedVectorDrawable.start();
                    } else {
                        animatedVectorDrawable.reset();
                    }
                }
            }
            if (this.H0 != null) {
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    } else if (!((k97) hashMap.get((yj4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.H0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof hma) {
            ((hma) view).b(hashMap.containsKey(yj4Var), true);
            return;
        }
        if (view instanceof tqa) {
            ((tqa) view).b(i, hashMap.containsKey(yj4Var), true);
            return;
        }
        if (view instanceof kma) {
            ((kma) view).f(hashMap.containsKey(yj4Var), true);
            return;
        }
        if (view instanceof cma) {
            ((cma) view).e(hashMap.containsKey(yj4Var), true);
        } else if (view instanceof xy2) {
            ((xy2) view).c(hashMap.containsKey(yj4Var), true);
        } else if (view instanceof sh3) {
            ((sh3) view).d0(hashMap.containsKey(yj4Var), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zfa zfaVar = this.Y0;
        if (zfaVar != null) {
            zfaVar.a();
            this.Y0 = null;
        }
        zfa zfaVar2 = new zfa(yt7.f(this.K0), this);
        zfaVar2.b(yt7.i3);
        zfaVar2.b(yt7.A1);
        zfaVar2.b(yt7.r);
        zfaVar2.b(yt7.X0);
        zfaVar2.b(yt7.C5);
        this.Y0 = zfaVar2;
        this.h0 = true;
        l4a l4aVar = this.m0;
        if (l4aVar != null) {
            l4aVar.O(false);
        }
        e4a e4aVar = this.r0;
        if (e4aVar != null) {
            e4aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        zfa zfaVar = this.Y0;
        if (zfaVar != null) {
            zfaVar.a();
            this.Y0 = null;
        }
    }

    @Override // fk4
    public final void p(k97 k97Var) {
        this.M0.presentFragment(M(this.K0, k97Var));
        R(false);
    }

    @Override // tqc
    public final void q() {
        this.M0.D3();
    }

    @Override // tqc
    public final void s(View view, View view2, int i, int i2) {
        j4a j4aVar = this.e0;
        gk4 gk4Var = this.P0;
        if (i == 0) {
            if (gk4Var.getVisibility() == 0) {
                gk4Var.i(this.O0, false);
                j4aVar.B0 = null;
            } else {
                gk4Var.i(null, false);
                wj4 wj4Var = this.O0;
                j4aVar.B0 = wj4Var;
                if (wj4Var != null) {
                    ((cj3) wj4Var).h(false, null, j4aVar.z0, j4aVar.A0);
                }
            }
        } else if (view instanceof gk4) {
            ((gk4) view).i(this.O0, i2 == 0 && gk4Var.getVisibility() != 0);
        }
        if (view2 instanceof gk4) {
            ((gk4) view2).i(null, false);
        } else {
            j4aVar.B0 = null;
            gk4Var.i(null, false);
        }
    }

    public void setBlurredBackgroundDrawableFactory(nm0 nm0Var) {
        this.Z0 = nm0Var;
    }

    public void setFilteredSearchViewDelegate(wj4 wj4Var) {
        this.O0 = wj4Var;
    }

    public void setKeyboardHeight(int i) {
        this.Q0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof gk4) {
                ((gk4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof c3a) {
                ((c3a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override // tqc
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        iqc iqcVar = this.N;
        if (iqcVar != null) {
            iqcVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override // fk4
    public final boolean v() {
        return this.B0;
    }
}
