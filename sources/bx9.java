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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class bx9 extends srf implements nh4, fq7, jk5 {
    public final a89 A0;
    public final sw9 B0;
    public ImageView C0;
    public yw9 D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public t7 H0;
    public t7 I0;
    public t7 J0;
    public t7 K0;
    public t6 L0;
    public rv9 M0;
    public final int N0;
    public boolean O0;
    public final dk3 P0;
    public String Q0;
    public hh4 R0;
    public final oh4 S0;
    public int T0;
    public boolean U0;
    public final lj3 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public f8a b1;
    public final qo0 c0;
    public bn0 c1;
    public final FrameLayout d0;
    public final b78 e0;
    public final ow9 f0;
    public final wb3 g0;
    public final uw9 h0;
    public final h66 i0;
    public final f79 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final ow9 m0;
    public final h66 n0;
    public final a89 o0;
    public final ww9 p0;
    public final FrameLayout q0;
    public final ow9 r0;
    public final h66 s0;
    public final a89 t0;
    public final pw9 u0;
    public final ul8 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final ow9 y0;
    public final h66 z0;

    public bx9(Activity activity, dk3 dk3Var, int i, int i2, int i3, long j, lj3 lj3Var) {
        super(activity, null);
        byte b = 0;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i4 = yhf.w0;
        this.N0 = i4;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = dk3Var;
        this.V0 = lj3Var;
        wb3 wb3Var = new wb3();
        this.g0 = wb3Var;
        wb3Var.c = (short) 150;
        wb3Var.e = (short) 350;
        wb3Var.f = (short) 0;
        wb3Var.g = (short) 0;
        wb3Var.d = (short) 0;
        wb3Var.i = new OvershootInterpolator(1.1f);
        wb3Var.o = q33.h;
        mj3 mj3Var = (mj3) this;
        this.h0 = new uw9(mj3Var, activity, dk3Var, i, i2, wb3Var, dk3Var.J, dk3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList v3 = dk3Var.v3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < v3.size(); i5 = zlg.f(i5, 1, ((krb) v3.get(i5)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        b78 b78Var = new b78((byte) 5, activity, mj3Var);
        this.e0 = b78Var;
        b78Var.setItemAnimator(this.g0);
        b78Var.setPivotY(0.0f);
        b78Var.setClipToPadding(false);
        b78Var.setAdapter(this.h0);
        b78Var.setVerticalScrollBarEnabled(true);
        b78Var.setInstantClick(true);
        byte b3 = 2;
        b78Var.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        h66 h66Var = new h66(1, false);
        this.i0 = h66Var;
        b78Var.setLayoutManager(h66Var);
        b78Var.a2 = true;
        b78Var.b2 = false;
        b78Var.setOnScrollListener(new qw9(mj3Var, dk3Var, b3));
        byte b4 = 22;
        b78Var.J0(new vf9(mj3Var, b4));
        oh4 oh4Var = new oh4(this.P0);
        this.S0 = oh4Var;
        pv pvVar = oh4Var.b;
        pvVar.setClipToPadding(false);
        pvVar.l(new tw9(mj3Var, b2));
        pvVar.J0(new vf9(mj3Var, b4));
        oh4Var.setUiCallback(this);
        oh4Var.setVisibility(8);
        oh4Var.setChatPreviewDelegate(lj3Var);
        fl4 fl4Var = new fl4(activity, null);
        fl4Var.setViewType(1);
        ow9 ow9Var = new ow9(mj3Var, activity, fl4Var, b3);
        this.f0 = ow9Var;
        ow9Var.d.setText(md6.M0(2131747703, null));
        ow9Var.e.setVisibility(8);
        ow9Var.setVisibility(8);
        ow9Var.addView(fl4Var, 0);
        ow9Var.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(ow9Var);
        frameLayout.addView(b78Var);
        frameLayout.addView(oh4Var);
        b78Var.setEmptyView(ow9Var);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        vw9 vw9Var = new vw9(mj3Var);
        vw9Var.m = false;
        vw9Var.C = false;
        q33 q33Var = q33.h;
        vw9Var.o(q33Var);
        vw9Var.n(350L);
        a89 a89Var = new a89(activity, null);
        this.o0 = a89Var;
        a89Var.setItemAnimator(vw9Var);
        a89Var.setPivotY(0.0f);
        a89Var.setVerticalScrollBarEnabled(true);
        a89Var.setInstantClick(true);
        a89Var.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        h66 h66Var2 = new h66(1, false);
        this.n0 = h66Var2;
        a89Var.setLayoutManager(h66Var2);
        a89Var.a2 = true;
        a89Var.b2 = false;
        a89Var.setClipToPadding(false);
        fl4 fl4Var2 = new fl4(activity, null);
        fl4Var2.setViewType(1);
        ow9 ow9Var2 = new ow9(mj3Var, activity, fl4Var2, (byte) 3);
        this.m0 = ow9Var2;
        ow9Var2.d.setText(md6.M0(2131747703, null));
        ow9Var2.e.setVisibility(8);
        ow9Var2.setVisibility(8);
        ow9Var2.addView(fl4Var2, 0);
        ow9Var2.e(true, false);
        frameLayout2.addView(ow9Var2);
        frameLayout2.addView(a89Var);
        a89Var.setEmptyView(ow9Var2);
        ww9 ww9Var = new ww9(mj3Var, a89Var, activity, this.N0, i3, dk3Var);
        this.p0 = ww9Var;
        a89Var.setAdapter(ww9Var);
        a89Var.setOnScrollListener(new qw9(mj3Var, dk3Var, (byte) 3));
        a89Var.J0(new vf9(mj3Var, (byte) 22));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        nw9 nw9Var = new nw9(mj3Var);
        nw9Var.m = false;
        nw9Var.C = false;
        nw9Var.o(q33Var);
        nw9Var.n(350L);
        a89 a89Var2 = new a89(activity, null);
        this.t0 = a89Var2;
        a89Var2.setItemAnimator(nw9Var);
        a89Var2.setPivotY(0.0f);
        a89Var2.setClipToPadding(false);
        a89Var2.setVerticalScrollBarEnabled(true);
        a89Var2.setInstantClick(true);
        a89Var2.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        h66 h66Var3 = new h66(1, false);
        this.s0 = h66Var3;
        a89Var2.setLayoutManager(h66Var3);
        a89Var2.a2 = true;
        a89Var2.b2 = false;
        fl4 fl4Var3 = new fl4(activity, null);
        fl4Var3.setViewType(1);
        ow9 ow9Var3 = new ow9(mj3Var, activity, fl4Var3, b);
        this.r0 = ow9Var3;
        ow9Var3.d.setText(md6.M0(2131747703, null));
        ow9Var3.e.setVisibility(8);
        ow9Var3.setVisibility(8);
        ow9Var3.addView(fl4Var3, 0);
        ow9Var3.e(true, false);
        frameLayout3.addView(ow9Var3);
        frameLayout3.addView(a89Var2);
        a89Var2.setEmptyView(ow9Var3);
        pw9 pw9Var = new pw9(mj3Var, a89Var2, activity, this.N0, i3);
        this.u0 = pw9Var;
        a89Var2.setAdapter(pw9Var);
        a89Var2.setOnScrollListener(new qw9(mj3Var, dk3Var, b));
        a89Var2.J0(new vf9(mj3Var, (byte) 22));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        rw9 rw9Var = new rw9(mj3Var);
        rw9Var.m = false;
        rw9Var.C = false;
        rw9Var.o(q33Var);
        rw9Var.n(350L);
        a89 a89Var3 = new a89(activity, null);
        this.A0 = a89Var3;
        a89Var3.setItemAnimator(rw9Var);
        a89Var3.setPivotY(0.0f);
        byte b5 = 1;
        a89Var3.setVerticalScrollBarEnabled(true);
        a89Var3.setInstantClick(true);
        a89Var3.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        h66 h66Var4 = new h66(1, false);
        this.z0 = h66Var4;
        a89Var3.setLayoutManager(h66Var4);
        a89Var3.a2 = true;
        a89Var3.b2 = false;
        a89Var3.setClipToPadding(false);
        fl4 fl4Var4 = new fl4(activity, null);
        fl4Var4.setViewType(1);
        ow9 ow9Var4 = new ow9(mj3Var, activity, fl4Var4, b5);
        this.y0 = ow9Var4;
        ow9Var4.d.setText(md6.M0(2131747703, null));
        ow9Var4.e.setVisibility(8);
        ow9Var4.setVisibility(8);
        ow9Var4.addView(fl4Var4, 0);
        ow9Var4.e(true, false);
        frameLayout4.addView(ow9Var4);
        frameLayout4.addView(a89Var3);
        a89Var3.setEmptyView(ow9Var4);
        sw9 sw9Var = new sw9(mj3Var, a89Var3, activity, this.N0);
        this.B0 = sw9Var;
        a89Var3.setAdapter(sw9Var);
        a89Var3.setOnScrollListener(new qw9(mj3Var, dk3Var, b5));
        a89Var3.J0(new vf9(mj3Var, (byte) 22));
        this.j0 = new f79(b78Var, true);
        ul8 ul8Var = new ul8(activity, dk3Var);
        this.v0 = ul8Var;
        ogf ogfVar = ul8Var.c;
        ogfVar.setClipToPadding(false);
        ogfVar.l(new tw9(mj3Var, b));
        ogfVar.J0(new vf9(mj3Var, (byte) 22));
        qo0 qo0Var = new qo0(mj3Var);
        this.c0 = qo0Var;
        setAdapter(qo0Var);
    }

    public static ku1 M(int i, n57 n57Var) {
        Bundle bundle = new Bundle();
        long E0 = n57.E0(n57Var.k);
        if (pth.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (pth.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            jlb O0 = rd7.w1(l5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", n57Var.j1());
        return new ku1(bundle);
    }

    public static void Q(FrameLayout frameLayout, a89 a89Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            a89Var.y1(0, i, 0, i2);
        } else {
            a89Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) a89Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            irf irfVar = this.Q;
            if (irfVar != null && irfVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            uw9 uw9Var = this.h0;
            if (uw9Var != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((ei4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                uw9Var.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            qo0 qo0Var = this.c0;
            ArrayList arrayList = (ArrayList) qo0Var.b;
            ArrayList arrayList2 = (ArrayList) qo0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((ax9) arrayList2.get(i2)).a == 3 && ((ax9) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.N0;
        if (!yhf.h(i).p() && !rd7.w1(i).R3()) {
            for (n57 n57Var : this.F0.values()) {
                if (n57Var.I0() != null && n57Var.I0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        ow9 ow9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        ow9 ow9Var2 = this.f0;
        if (isEmpty) {
            ow9Var2.e.setVisibility(8);
        } else {
            ow9Var2.e.setVisibility(0);
            ow9Var2.e.setText(md6.a0(null, null, 2131747701, str));
        }
        uw9 uw9Var = this.h0;
        ki3 ki3Var = uw9Var.Y;
        long a = ki3Var != null ? ki3Var.a() : 0L;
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
            ei4 ei4Var = (ei4) arrayList.get(i2);
            byte b = ei4Var.d;
            if (b == 4) {
                TLObject tLObject = ei4Var.f;
                if (tLObject instanceof w8d) {
                    j = ((w8d) tLObject).id;
                } else if ((tLObject instanceof jlb) && !lc2.Y((jlb) tLObject)) {
                    j = -((jlb) ei4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                ci4 ci4Var = ei4Var.g;
                long j5 = ci4Var.b;
                j4 = ci4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        sw9 sw9Var = this.B0;
        sw9Var.getClass();
        if (sw9.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            rd7.w1(this.N0).N0(0L);
            ww9 ww9Var = this.p0;
            a89 a89Var = ww9Var.d;
            ArrayList arrayList2 = ww9Var.W;
            ArrayList arrayList3 = ww9Var.X;
            ArrayList arrayList4 = ww9Var.Y;
            la3 la3Var = ww9Var.i0;
            ww9Var.X();
            if (!TextUtils.equals(str, ww9Var.h0)) {
                ww9Var.h0 = str;
                pm.r(la3Var);
                boolean isEmpty2 = TextUtils.isEmpty(ww9Var.h0);
                ArrayList arrayList5 = ww9Var.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    ww9Var.O(true);
                    ww9Var.g0++;
                    z5 = false;
                    ww9Var.c0 = false;
                    ww9Var.d0 = false;
                    ww9Var.e0 = false;
                    ww9Var.f0 = 0;
                    if (a89Var != null) {
                        a89Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    pm.i3(la3Var, 1000L);
                    ww9Var.c0 = true;
                    ww9Var.d0 = true;
                    ww9Var.O(true);
                    if (a89Var != null) {
                        z5 = false;
                        a89Var.B0(0);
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
            pw9 pw9Var = this.u0;
            a89 a89Var2 = pw9Var.d;
            rk3 rk3Var = pw9Var.l0;
            if (TextUtils.equals(str, pw9Var.k0)) {
                z4 = false;
            } else {
                pw9Var.k0 = str;
                pm.r(rk3Var);
                boolean isEmpty3 = TextUtils.isEmpty(pw9Var.k0);
                ArrayList arrayList6 = pw9Var.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    pw9Var.O(true);
                    pw9Var.j0++;
                    z4 = false;
                    pw9Var.f0 = false;
                    pw9Var.g0 = false;
                    pw9Var.h0 = false;
                    pw9Var.i0 = 0;
                    if (a89Var2 != null) {
                        a89Var2.B0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    pm.i3(rk3Var, 1000L);
                    pw9Var.f0 = true;
                    pw9Var.g0 = true;
                    pw9Var.O(true);
                    if (a89Var2 != null) {
                        a89Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z4);
            if (TextUtils.isEmpty(str)) {
                pw9Var.W();
                return;
            }
            return;
        }
        ul8 ul8Var = this.v0;
        if (view == ul8Var) {
            ogf ogfVar = ul8Var.c;
            ArrayList arrayList7 = ul8Var.n;
            if (TextUtils.equals(ul8Var.x, str)) {
                return;
            }
            if (ul8Var.O >= 0) {
                ConnectionsManager.getInstance(ul8Var.b).cancelRequest(ul8Var.O, true);
                ul8Var.O = -1;
            }
            ul8Var.w = false;
            ul8Var.L.setLoading(false);
            ul8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                ul8Var.r = 0;
                z3 = true;
                ul8Var.P++;
                ul8Var.s = false;
                arrayList7.clear();
                ul8Var.a(false);
            } else {
                z3 = true;
                ul8Var.b(str);
                ul8Var.r = 0;
                ul8Var.P++;
                ul8Var.s = false;
                arrayList7.clear();
            }
            ul8Var.d();
            ogfVar.B0(0);
            ogfVar.j3.O(z3);
            return;
        }
        if (view == this.x0) {
            if (sw9.Y(str, null) != null) {
                if (z) {
                    this.z0.g1(0, 0);
                }
                sw9Var.Z(str);
                this.y0.b(this.T0, false);
                return;
            }
            return;
        }
        if (view != this.d0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof oh4) {
                oh4 oh4Var = (oh4) view;
                oh4Var.setUseFromUserAsAvatar(a != 0);
                oh4Var.c.b(this.T0, false);
                oh4Var.h(j2, this.Y0, j6, j7, gi4.n3[((ax9) ((ArrayList) this.c0.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof rv9) {
                rv9 rv9Var = (rv9) view;
                rv9Var.a.b(this.T0, false);
                rv9Var.O = str;
                rv9Var.d(false);
                return;
            }
            return;
        }
        oh4 oh4Var2 = this.S0;
        if (!(j2 == 0 && this.Y0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            oh4Var2.setTag(1);
            oh4Var2.i(this.R0, false);
            oh4Var2.animate().setListener(null).cancel();
            if (z) {
                oh4Var2.setVisibility(0);
                oh4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (oh4Var2.getVisibility() != 0) {
                    oh4Var2.setVisibility(0);
                    oh4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                oh4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            ow9Var = ow9Var2;
            this.S0.h(j2, this.Y0, j3, j4, null, i3, str, z2);
            ow9Var.setVisibility(8);
        } else {
            this.O0 = false;
            uw9Var.T(i3, str);
            uw9Var.E0 = this.R0;
            oh4Var2.animate().setListener(null).cancel();
            oh4Var2.i(null, false);
            if (z) {
                ow9Var2.e(!(uw9Var.H0 > 0), false);
                ow9Var2.e(uw9Var.H0 > 0, false);
            } else if (!uw9Var.M()) {
                ow9Var2.e(uw9Var.H0 > 0, true);
            }
            if (z) {
                oh4Var2.setVisibility(8);
            } else if (oh4Var2.getVisibility() != 8) {
                oh4Var2.animate().alpha(0.0f).setListener(new yp8((Object) this, (byte) 16)).setDuration(150L).start();
            }
            oh4Var2.setTag(null);
            ow9Var = ow9Var2;
        }
        ow9Var.b(this.T0, false);
        oh4Var2.c.b(this.T0, false);
    }

    public final void R(boolean z) {
        z79 z79Var;
        z79 z79Var2;
        z79 z79Var3;
        ki3 ki3Var;
        if (this.E0 != z) {
            dk3 dk3Var = this.P0;
            if (z) {
                if (dk3Var.getActionBar().D()) {
                    return;
                }
                if (!dk3Var.getActionBar().e("search_view_pager")) {
                    this.L0 = dk3Var.getActionBar().v("search_view_pager");
                    if (dk3Var.a0) {
                        ImageView imageView = new ImageView(getContext());
                        this.C0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.C0.setImageDrawable(new ye0(true));
                        fwe.s(this.C0, eve.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.C0;
                        int i = eve.t8;
                        fwe.R(imageView2, eve.d0(eve.v0(null, i, false), 1, -1), null, fwe.M(i), null);
                        this.C0.setOnClickListener(new cl8(this, (byte) 24));
                        this.L0.addView(this.C0, f2i.p(54, 54, 0.0f, 16));
                    }
                    yw9 yw9Var = new yw9(this.L0.getContext());
                    this.D0 = yw9Var;
                    yw9Var.setTextSize(18);
                    this.D0.setTypeface(pm.o());
                    yw9 yw9Var2 = this.D0;
                    int i2 = eve.s8;
                    bl9 bl9Var = new bl9((byte) 27);
                    bl9 bl9Var2 = new bl9((byte) 28);
                    int P = fwe.P(i2, -1, 0, 0.0f, null);
                    bl9Var2.a(P, yw9Var2);
                    zve w = fwe.w(101, yw9Var2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = bl9Var;
                    w.o = bl9Var2;
                    w.m = false;
                    w.g = P;
                    this.L0.addView(this.D0, f2i.m(1.0f, 0, -1, dk3Var.a0 ? 18 : 72, 0, 0));
                    this.D0.setOnTouchListener(new a42((byte) 19));
                    t7 g = this.L0.g(203, R.drawable.avd_speed, pm.M(54.0f), md6.M0(2131754796, null));
                    this.H0 = g;
                    if (g.getIconView() != null) {
                        fwe.s(this.H0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.I0 = this.L0.g(jq7.d3, R.drawable.msg_message, pm.M(54.0f), md6.M0(2131754873, null));
                    this.J0 = this.L0.g(jq7.e3, R.drawable.msg_forward, pm.M(54.0f), md6.M0(2131750505, null));
                    this.K0 = this.L0.g(jq7.f3, R.drawable.msg_delete, pm.M(54.0f), md6.M0(2131751521, null));
                }
            }
            if (this.D0 != null) {
                uw9 uw9Var = this.h0;
                ((ViewGroup.MarginLayoutParams) this.D0.getLayoutParams()).leftMargin = pm.M((dk3Var.a0 ? 18 : 72) + (uw9Var != null && (ki3Var = uw9Var.Y) != null && (ki3Var.a() > 0L ? 1 : (ki3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                yw9 yw9Var3 = this.D0;
                yw9Var3.setLayoutParams(yw9Var3.getLayoutParams());
            }
            if (dk3Var.getActionBar().getBackButton() != null && (dk3Var.getActionBar().getBackButton().getDrawable() instanceof h37)) {
                ye0 ye0Var = new ye0(false);
                dk3Var.getActionBar().setBackButtonDrawable(ye0Var);
                ye0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                pm.x1(dk3Var.getParentActivity().getCurrentFocus());
                dk3Var.getActionBar().W(null, null);
                this.D0.a(hashMap.size(), false);
                this.H0.setVisibility(O() ? 0 : 8);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            dk3Var.getActionBar().C();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof oh4) && (z79Var3 = ((oh4) getChildAt(i3)).d) != null) {
                    z79Var3.f();
                }
                if (getChildAt(i3) instanceof rv9) {
                    ((rv9) getChildAt(i3)).d(true);
                }
            }
            oh4 oh4Var = this.S0;
            if (oh4Var != null && (z79Var2 = oh4Var.d) != null) {
                z79Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof oh4) && (z79Var = ((oh4) view).d) != null) {
                    z79Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        n(false);
        irf irfVar = this.Q;
        if (irfVar != null) {
            irfVar.b();
        }
    }

    @Override // nh4
    public final boolean a(jh4 jh4Var) {
        return this.F0.containsKey(jh4Var);
    }

    @Override // jk5
    public final void b(lcb lcbVar, RectF rectF) {
        lcbVar.b = true;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.l3;
        ww9 ww9Var = this.p0;
        if (i == i3) {
            this.m0.e(rd7.w1(this.N0).N0(0L) != null, true);
            ww9Var.X();
            ww9Var.O(true);
            return;
        }
        if (i == jq7.A1 || i == jq7.r) {
            ww9Var.X();
            ww9Var.O(true);
        } else {
            if (i == jq7.X0) {
                this.u0.O(true);
                return;
            }
            if (i == jq7.G5) {
                Object obj = objArr[0];
                sw9 sw9Var = this.B0;
                if (obj == sw9Var.W) {
                    sw9Var.O(true);
                }
            }
        }
    }

    @Override // jk5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                a89 a89Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        a89Var = this.e0;
                    } else if (view == this.l0) {
                        a89Var = this.o0;
                    } else if (view == this.q0) {
                        a89Var = this.t0;
                    } else if (view == this.x0) {
                        a89Var = this.A0;
                    } else {
                        rv9 rv9Var = this.M0;
                        if (view == rv9Var) {
                            a89Var = rv9Var.b;
                        } else {
                            ul8 ul8Var = this.v0;
                            if (view == ul8Var) {
                                a89Var = ul8Var.c;
                            } else if (view instanceof oh4) {
                                a89Var = ((oh4) view).b;
                            }
                        }
                    }
                }
                if (a89Var != null) {
                    mm0.a(a89Var, canvas, rectF, a89Var, this);
                }
                if (view == frameLayout) {
                    oh4 oh4Var = this.S0;
                    if (oh4Var.getVisibility() == 0) {
                        pv pvVar = oh4Var.b;
                        mm0.a(pvVar, canvas, rectF, pvVar, this);
                    }
                }
            }
        }
    }

    @Override // nh4
    public final void f() {
        R(true);
    }

    public t6 getActionMode() {
        return this.L0;
    }

    public ArrayList<ei4> getCurrentSearchFilters() {
        return this.G0;
    }

    public rv9 getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override // srf
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.H0;
    }

    public rrf getTabsView() {
        return this.Q;
    }

    @Override // nh4
    public final void h(n57 n57Var, View view, int i) {
        boolean z;
        jh4 jh4Var = new jh4(n57Var.j1(), n57.E0(n57Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(jh4Var)) {
            hashMap.remove(jh4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(jh4Var, n57Var);
        }
        if (hashMap.size() == 0) {
            R(false);
        } else {
            this.D0.a(hashMap.size(), true);
            t7 t7Var = this.I0;
            if (t7Var != null) {
                t7Var.setVisibility(hashMap.size() == 1 ? 0 : 8);
            }
            if (this.H0 != null) {
                boolean O = O();
                int i2 = O ? 0 : 8;
                if (this.H0.getVisibility() != i2) {
                    this.H0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.H0.getIconView().getDrawable();
                    fwe.x(this, animatedVectorDrawable, eve.s8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((n57) hashMap.get((jh4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.K0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof aea) {
            ((aea) view).b(hashMap.containsKey(jh4Var), true);
            return;
        }
        if (view instanceof cha) {
            ((cha) view).b(i, hashMap.containsKey(jh4Var), true);
            return;
        }
        if (view instanceof dea) {
            ((dea) view).f(hashMap.containsKey(jh4Var), true);
            return;
        }
        if (view instanceof wda) {
            ((wda) view).e(hashMap.containsKey(jh4Var), true);
        } else if (view instanceof ew2) {
            ((ew2) view).c(hashMap.containsKey(jh4Var), true);
        } else if (view instanceof fg3) {
            ((fg3) view).Y(hashMap.containsKey(jh4Var), true);
        }
    }

    @Override // nh4
    public final void l(n57 n57Var) {
        this.P0.presentFragment(M(this.N0, n57Var));
        R(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f8a f8aVar = this.b1;
        if (f8aVar != null) {
            f8aVar.c();
            this.b1 = null;
        }
        f8a f8aVar2 = new f8a(jq7.f(this.N0), this);
        f8aVar2.d(jq7.l3);
        f8aVar2.d(jq7.A1);
        f8aVar2.d(jq7.r);
        f8aVar2.d(jq7.X0);
        f8aVar2.d(jq7.G5);
        this.b1 = f8aVar2;
        this.k0 = true;
        ww9 ww9Var = this.p0;
        if (ww9Var != null) {
            ww9Var.O(false);
        }
        pw9 pw9Var = this.u0;
        if (pw9Var != null) {
            pw9Var.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        f8a f8aVar = this.b1;
        if (f8aVar != null) {
            f8aVar.c();
            this.b1 = null;
        }
    }

    @Override // srf
    public final void q() {
        this.P0.L3();
    }

    @Override // nh4
    public final boolean r() {
        return this.E0;
    }

    public void setBlurredBackgroundDrawableFactory(bn0 bn0Var) {
        this.c1 = bn0Var;
    }

    public void setFilteredSearchViewDelegate(hh4 hh4Var) {
        this.R0 = hh4Var;
    }

    public void setKeyboardHeight(int i) {
        this.T0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof oh4) {
                ((oh4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof rv9) {
                ((rv9) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.l0) {
                this.m0.b(i, z);
            }
        }
    }

    @Override // srf
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        irf irfVar = this.Q;
        if (irfVar != null) {
            irfVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // srf
    public final void t(View view, View view2, int i, int i2) {
        uw9 uw9Var = this.h0;
        oh4 oh4Var = this.S0;
        if (i == 0) {
            if (oh4Var.getVisibility() == 0) {
                oh4Var.i(this.R0, false);
                uw9Var.E0 = null;
            } else {
                oh4Var.i(null, false);
                hh4 hh4Var = this.R0;
                uw9Var.E0 = hh4Var;
                if (hh4Var != null) {
                    ((oh3) hh4Var).h(false, null, uw9Var.C0, uw9Var.D0);
                }
            }
        } else if (view instanceof oh4) {
            ((oh4) view).i(this.R0, i2 == 0 && oh4Var.getVisibility() != 0);
        }
        if (view2 instanceof oh4) {
            ((oh4) view2).i(null, false);
        } else {
            uw9Var.E0 = null;
            oh4Var.i(null, false);
        }
    }
}
