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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class g1a extends umc implements bi4, hq7, bl5 {
    public d1a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public rz9 J0;
    public final int K0;
    public boolean L0;
    public final gk3 M0;
    public String N0;
    public rh4 O0;
    public final ci4 P0;
    public int Q0;
    public boolean R0;
    public final pdd S0;
    public final rqa T0;
    public final int U0;
    public int V0;
    public final bn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public nca Z0;
    public final FrameLayout a0;
    public ll0 a1;
    public final yz9 b0;
    public final t0a c0;
    public final lc3 d0;
    public final z0a e0;
    public final e76 f0;
    public final w99 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final t0a j0;
    public final e76 k0;
    public final ra9 l0;
    public final b1a m0;
    public final FrameLayout n0;
    public final t0a o0;
    public final e76 p0;
    public final ra9 q0;
    public final u0a r0;
    public final xm8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final t0a v0;
    public final e76 w0;
    public final ra9 x0;
    public final x0a y0;
    public ImageView z0;

    public g1a(Activity activity, gk3 gk3Var, int i, int i2, int i3, long j, pdd pddVar) {
        super(activity, null);
        byte b = 0;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i4 = wec.t0;
        this.K0 = i4;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = gk3Var;
        this.S0 = pddVar;
        lc3 lc3Var = new lc3();
        this.d0 = lc3Var;
        lc3Var.c = (short) 150;
        lc3Var.e = (short) 350;
        lc3Var.f = (short) 0;
        lc3Var.g = (short) 0;
        lc3Var.d = (short) 0;
        lc3Var.i = new OvershootInterpolator(1.1f);
        lc3Var.o = v43.h;
        mj3 mj3Var = (mj3) this;
        this.e0 = new z0a(mj3Var, activity, gk3Var, i, i2, lc3Var, gk3Var.G, gk3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList n3 = gk3Var.n3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < n3.size(); i5 = rse.c(i5, 1, ((TLRPC.Dialog) n3.get(i5)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (rqa) gk3Var.getFragmentView();
        yz9 yz9Var = new yz9(b2, activity, mj3Var);
        this.b0 = yz9Var;
        yz9Var.setItemAnimator(this.d0);
        yz9Var.setPivotY(0.0f);
        yz9Var.setClipToPadding(false);
        yz9Var.setAdapter(this.e0);
        yz9Var.setVerticalScrollBarEnabled(true);
        yz9Var.setInstantClick(true);
        byte b3 = 2;
        yz9Var.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        e76 e76Var = new e76(1, false);
        this.f0 = e76Var;
        yz9Var.setLayoutManager(e76Var);
        yz9Var.X1 = true;
        yz9Var.Y1 = false;
        yz9Var.setOnScrollListener(new v0a(mj3Var, gk3Var, b3));
        yz9Var.G0(new q0a(mj3Var, b));
        ci4 ci4Var = new ci4(this.M0);
        this.P0 = ci4Var;
        fu fuVar = ci4Var.b;
        fuVar.setClipToPadding(false);
        fuVar.j(new y0a(mj3Var, b2));
        fuVar.G0(new q0a(mj3Var, b));
        ci4Var.setUiCallback(this);
        ci4Var.setVisibility(8);
        ci4Var.setChatPreviewDelegate(pddVar);
        ul4 ul4Var = new ul4(activity, null);
        ul4Var.setViewType(1);
        t0a t0aVar = new t0a(mj3Var, activity, ul4Var, b3);
        this.c0 = t0aVar;
        t0aVar.d.setText(xd6.M0(2131747890, null));
        t0aVar.e.setVisibility(8);
        t0aVar.setVisibility(8);
        t0aVar.addView(ul4Var, 0);
        t0aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(t0aVar);
        frameLayout.addView(yz9Var);
        frameLayout.addView(ci4Var);
        yz9Var.setEmptyView(t0aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        a1a a1aVar = new a1a(mj3Var);
        a1aVar.m = false;
        a1aVar.C = false;
        v43 v43Var = v43.h;
        a1aVar.o(v43Var);
        a1aVar.n(350L);
        ra9 ra9Var = new ra9(activity, null);
        this.l0 = ra9Var;
        ra9Var.setItemAnimator(a1aVar);
        ra9Var.setPivotY(0.0f);
        ra9Var.setVerticalScrollBarEnabled(true);
        ra9Var.setInstantClick(true);
        ra9Var.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        e76 e76Var2 = new e76(1, false);
        this.k0 = e76Var2;
        ra9Var.setLayoutManager(e76Var2);
        ra9Var.X1 = true;
        ra9Var.Y1 = false;
        ra9Var.setClipToPadding(false);
        ul4 ul4Var2 = new ul4(activity, null);
        ul4Var2.setViewType(1);
        t0a t0aVar2 = new t0a(mj3Var, activity, ul4Var2, (byte) 3);
        this.j0 = t0aVar2;
        t0aVar2.d.setText(xd6.M0(2131747890, null));
        t0aVar2.e.setVisibility(8);
        t0aVar2.setVisibility(8);
        t0aVar2.addView(ul4Var2, 0);
        t0aVar2.e(true, false);
        frameLayout2.addView(t0aVar2);
        frameLayout2.addView(ra9Var);
        ra9Var.setEmptyView(t0aVar2);
        b1a b1aVar = new b1a(mj3Var, ra9Var, activity, this.K0, i3, gk3Var);
        this.m0 = b1aVar;
        ra9Var.setAdapter(b1aVar);
        ra9Var.setOnScrollListener(new v0a(mj3Var, gk3Var, (byte) 3));
        byte b4 = 0;
        ra9Var.G0(new q0a(mj3Var, b4));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        s0a s0aVar = new s0a(mj3Var);
        s0aVar.m = false;
        s0aVar.C = false;
        s0aVar.o(v43Var);
        s0aVar.n(350L);
        ra9 ra9Var2 = new ra9(activity, null);
        this.q0 = ra9Var2;
        ra9Var2.setItemAnimator(s0aVar);
        ra9Var2.setPivotY(0.0f);
        ra9Var2.setClipToPadding(false);
        ra9Var2.setVerticalScrollBarEnabled(true);
        ra9Var2.setInstantClick(true);
        ra9Var2.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        e76 e76Var3 = new e76(1, false);
        this.p0 = e76Var3;
        ra9Var2.setLayoutManager(e76Var3);
        ra9Var2.X1 = true;
        ra9Var2.Y1 = false;
        ul4 ul4Var3 = new ul4(activity, null);
        ul4Var3.setViewType(1);
        t0a t0aVar3 = new t0a(mj3Var, activity, ul4Var3, b4);
        this.o0 = t0aVar3;
        t0aVar3.d.setText(xd6.M0(2131747890, null));
        t0aVar3.e.setVisibility(8);
        t0aVar3.setVisibility(8);
        t0aVar3.addView(ul4Var3, 0);
        t0aVar3.e(true, false);
        frameLayout3.addView(t0aVar3);
        frameLayout3.addView(ra9Var2);
        ra9Var2.setEmptyView(t0aVar3);
        u0a u0aVar = new u0a(mj3Var, ra9Var2, activity, this.K0, i3);
        this.r0 = u0aVar;
        ra9Var2.setAdapter(u0aVar);
        ra9Var2.setOnScrollListener(new v0a(mj3Var, gk3Var, b4));
        ra9Var2.G0(new q0a(mj3Var, b4));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        w0a w0aVar = new w0a(mj3Var);
        w0aVar.m = false;
        w0aVar.C = false;
        w0aVar.o(v43Var);
        w0aVar.n(350L);
        ra9 ra9Var3 = new ra9(activity, null);
        this.x0 = ra9Var3;
        ra9Var3.setItemAnimator(w0aVar);
        ra9Var3.setPivotY(0.0f);
        byte b5 = 1;
        ra9Var3.setVerticalScrollBarEnabled(true);
        ra9Var3.setInstantClick(true);
        ra9Var3.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        e76 e76Var4 = new e76(1, false);
        this.w0 = e76Var4;
        ra9Var3.setLayoutManager(e76Var4);
        ra9Var3.X1 = true;
        ra9Var3.Y1 = false;
        ra9Var3.setClipToPadding(false);
        ul4 ul4Var4 = new ul4(activity, null);
        ul4Var4.setViewType(1);
        t0a t0aVar4 = new t0a(mj3Var, activity, ul4Var4, b5);
        this.v0 = t0aVar4;
        t0aVar4.d.setText(xd6.M0(2131747890, null));
        t0aVar4.e.setVisibility(8);
        t0aVar4.setVisibility(8);
        t0aVar4.addView(ul4Var4, 0);
        t0aVar4.e(true, false);
        frameLayout4.addView(t0aVar4);
        frameLayout4.addView(ra9Var3);
        ra9Var3.setEmptyView(t0aVar4);
        x0a x0aVar = new x0a(mj3Var, ra9Var3, activity, this.K0);
        this.y0 = x0aVar;
        ra9Var3.setAdapter(x0aVar);
        ra9Var3.setOnScrollListener(new v0a(mj3Var, gk3Var, b5));
        byte b6 = 0;
        ra9Var3.G0(new q0a(mj3Var, b6));
        this.g0 = new w99(yz9Var, true);
        xm8 xm8Var = new xm8(activity, gk3Var);
        this.s0 = xm8Var;
        odc odcVar = xm8Var.c;
        odcVar.setClipToPadding(false);
        odcVar.j(new y0a(mj3Var, b6));
        odcVar.G0(new q0a(mj3Var, b6));
        bn0 bn0Var = new bn0(mj3Var);
        this.W = bn0Var;
        setAdapter(bn0Var);
    }

    public static cv1 N(int i, a77 a77Var) {
        Bundle bundle = new Bundle();
        long B0 = a77.B0(a77Var.k);
        if (ig3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (ig3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ef7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", a77Var.e1());
        return new cv1(bundle);
    }

    public static void R(FrameLayout frameLayout, ra9 ra9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            ra9Var.t1(0, i, 0, i2);
        } else {
            ra9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ra9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void M() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            T();
            kmc kmcVar = this.N;
            if (kmcVar != null && kmcVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            z0a z0aVar = this.e0;
            if (z0aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((ti4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                z0aVar.T(i, str);
            }
        }
    }

    public final int O(int i) {
        int i2 = 0;
        while (true) {
            bn0 bn0Var = this.W;
            ArrayList arrayList = (ArrayList) bn0Var.b;
            ArrayList arrayList2 = (ArrayList) bn0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((f1a) arrayList2.get(i2)).a == 3 && ((f1a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean P() {
        int i = this.K0;
        if (!wec.h(i).p() && !ef7.s1(i).M3()) {
            for (a77 a77Var : this.C0.values()) {
                if (a77Var.F0() != null && a77Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q(View view, int i, String str, boolean z) {
        boolean z2;
        t0a t0aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        t0a t0aVar2 = this.c0;
        if (isEmpty) {
            t0aVar2.e.setVisibility(8);
        } else {
            t0aVar2.e.setVisibility(0);
            t0aVar2.e.setText(xd6.a0(null, null, 2131747888, str));
        }
        z0a z0aVar = this.e0;
        oj3 oj3Var = z0aVar.V;
        long a = oj3Var != null ? oj3Var.a() : 0L;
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
            ti4 ti4Var = (ti4) arrayList.get(i2);
            byte b = ti4Var.d;
            if (b == 4) {
                TLObject tLObject = ti4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !gd2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) ti4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                ri4 ri4Var = ti4Var.g;
                long j5 = ri4Var.b;
                j4 = ri4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        x0a x0aVar = this.y0;
        x0aVar.getClass();
        if (gh5.Y(str, null) == null) {
            M();
        }
        if (view == this.i0) {
            ef7.s1(this.K0).L0(0L);
            b1a b1aVar = this.m0;
            ra9 ra9Var = b1aVar.d;
            ArrayList arrayList2 = b1aVar.T;
            ArrayList arrayList3 = b1aVar.U;
            ArrayList arrayList4 = b1aVar.V;
            lh3 lh3Var = b1aVar.f0;
            b1aVar.X();
            if (!TextUtils.equals(str, b1aVar.e0)) {
                b1aVar.e0 = str;
                hl.r(lh3Var);
                boolean isEmpty2 = TextUtils.isEmpty(b1aVar.e0);
                ArrayList arrayList5 = b1aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    b1aVar.O(true);
                    b1aVar.d0++;
                    z5 = false;
                    b1aVar.Z = false;
                    b1aVar.a0 = false;
                    b1aVar.b0 = false;
                    b1aVar.c0 = 0;
                    if (ra9Var != null) {
                        ra9Var.y0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    hl.e3(lh3Var, 1000L);
                    b1aVar.Z = true;
                    b1aVar.a0 = true;
                    b1aVar.O(true);
                    if (ra9Var != null) {
                        z5 = false;
                        ra9Var.y0(0);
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
            u0a u0aVar = this.r0;
            ra9 ra9Var2 = u0aVar.d;
            tk3 tk3Var = u0aVar.i0;
            if (TextUtils.equals(str, u0aVar.h0)) {
                z4 = false;
            } else {
                u0aVar.h0 = str;
                hl.r(tk3Var);
                boolean isEmpty3 = TextUtils.isEmpty(u0aVar.h0);
                ArrayList arrayList6 = u0aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    u0aVar.O(true);
                    u0aVar.g0++;
                    z4 = false;
                    u0aVar.c0 = false;
                    u0aVar.d0 = false;
                    u0aVar.e0 = false;
                    u0aVar.f0 = 0;
                    if (ra9Var2 != null) {
                        ra9Var2.y0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    hl.e3(tk3Var, 1000L);
                    u0aVar.c0 = true;
                    u0aVar.d0 = true;
                    u0aVar.O(true);
                    if (ra9Var2 != null) {
                        ra9Var2.y0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z4);
            if (TextUtils.isEmpty(str)) {
                u0aVar.W();
                return;
            }
            return;
        }
        xm8 xm8Var = this.s0;
        if (view == xm8Var) {
            odc odcVar = xm8Var.c;
            ArrayList arrayList7 = xm8Var.n;
            if (TextUtils.equals(xm8Var.x, str)) {
                return;
            }
            if (xm8Var.L >= 0) {
                ConnectionsManager.getInstance(xm8Var.b).cancelRequest(xm8Var.L, true);
                xm8Var.L = -1;
            }
            xm8Var.w = false;
            xm8Var.I.setLoading(false);
            xm8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                xm8Var.r = 0;
                z3 = true;
                xm8Var.M++;
                xm8Var.s = false;
                arrayList7.clear();
                xm8Var.a(false);
            } else {
                z3 = true;
                xm8Var.b(str);
                xm8Var.r = 0;
                xm8Var.M++;
                xm8Var.s = false;
                arrayList7.clear();
            }
            xm8Var.d();
            odcVar.y0(0);
            odcVar.g3.O(z3);
            return;
        }
        if (view == this.u0) {
            if (gh5.Y(str, null) != null) {
                if (z) {
                    this.w0.g1(0, 0);
                }
                x0aVar.Z(str);
                this.v0.b(this.Q0, false);
                return;
            }
            return;
        }
        if (view != this.a0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof ci4) {
                ci4 ci4Var = (ci4) view;
                ci4Var.setUseFromUserAsAvatar(a != 0);
                ci4Var.c.b(this.Q0, false);
                ci4Var.h(j2, this.W0, j6, j7, vi4.k3[((f1a) ((ArrayList) this.W.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof rz9) {
                rz9 rz9Var = (rz9) view;
                rz9Var.a.b(this.Q0, false);
                rz9Var.L = str;
                rz9Var.d(false);
                return;
            }
            return;
        }
        ci4 ci4Var2 = this.P0;
        if (!(j2 == 0 && this.W0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            ci4Var2.setTag(1);
            ci4Var2.i(this.O0, false);
            ci4Var2.animate().setListener(null).cancel();
            if (z) {
                ci4Var2.setVisibility(0);
                ci4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (ci4Var2.getVisibility() != 0) {
                    ci4Var2.setVisibility(0);
                    ci4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                ci4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            t0aVar = t0aVar2;
            this.P0.h(j2, this.W0, j3, j4, null, i3, str, z2);
            t0aVar.setVisibility(8);
        } else {
            this.L0 = false;
            z0aVar.T(i3, str);
            z0aVar.B0 = this.O0;
            ci4Var2.animate().setListener(null).cancel();
            ci4Var2.i(null, false);
            if (z) {
                t0aVar2.e(!(z0aVar.E0 > 0), false);
                t0aVar2.e(z0aVar.E0 > 0, false);
            } else if (!z0aVar.M()) {
                t0aVar2.e(z0aVar.E0 > 0, true);
            }
            if (z) {
                ci4Var2.setVisibility(8);
            } else if (ci4Var2.getVisibility() != 8) {
                ci4Var2.animate().alpha(0.0f).setListener(new gs9((Object) this, (byte) 3)).setDuration(150L).start();
            }
            ci4Var2.setTag(null);
            t0aVar = t0aVar2;
        }
        t0aVar.b(this.Q0, false);
        ci4Var2.c.b(this.Q0, false);
    }

    public final void S(boolean z) {
        qa9 qa9Var;
        qa9 qa9Var2;
        qa9 qa9Var3;
        oj3 oj3Var;
        if (this.B0 != z) {
            byte b = 18;
            gk3 gk3Var = this.M0;
            if (z) {
                if (gk3Var.getActionBar().y()) {
                    return;
                }
                if (!gk3Var.getActionBar().e("search_view_pager")) {
                    this.I0 = gk3Var.getActionBar().q("search_view_pager");
                    if (gk3Var.X) {
                        ImageView imageView = new ImageView(getContext());
                        this.z0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.z0.setImageDrawable(new gd0(true));
                        vsb.s(this.z0, xrb.y8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.z0;
                        int i = xrb.z8;
                        vsb.R(imageView2, xrb.f0(xrb.w0(null, i, false), 1, -1), null, vsb.M(i), null);
                        this.z0.setOnClickListener(new cr8(this, b));
                        this.I0.addView(this.z0, rwe.p(54, 54, 0.0f, 16));
                    }
                    d1a d1aVar = new d1a(this.I0.getContext());
                    this.A0 = d1aVar;
                    d1aVar.setTextSize(18);
                    this.A0.setTypeface(hl.o());
                    d1a d1aVar2 = this.A0;
                    int i2 = xrb.y8;
                    bv9 bv9Var = new bv9((byte) 19);
                    bv9 bv9Var2 = new bv9((byte) 20);
                    int P = vsb.P(i2, -1, 0, 0.0f, null);
                    bv9Var2.a(P, d1aVar2);
                    psb w = vsb.w(101, d1aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = bv9Var;
                    w.o = bv9Var2;
                    w.m = false;
                    w.g = P;
                    this.I0.addView(this.A0, rwe.m(1.0f, 0, -1, gk3Var.X ? 18 : 72, 0, 0));
                    this.A0.setOnTouchListener(new e02((byte) 23));
                    r7 h = this.I0.h(203, R.drawable.avd_speed, hl.M(54.0f), xd6.M0(2131754796, null));
                    this.E0 = h;
                    if (h.getIconView() != null) {
                        vsb.s(this.E0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.F0 = this.I0.h(lq7.d3, R.drawable.msg_message, hl.M(54.0f), xd6.M0(2131754873, null));
                    this.G0 = this.I0.h(lq7.e3, R.drawable.msg_forward, hl.M(54.0f), xd6.M0(2131750539, null));
                    this.H0 = this.I0.h(lq7.f3, R.drawable.msg_delete, hl.M(54.0f), xd6.M0(2131751555, null));
                }
            }
            if (this.A0 != null) {
                z0a z0aVar = this.e0;
                ((ViewGroup.MarginLayoutParams) this.A0.getLayoutParams()).leftMargin = hl.M((gk3Var.X ? 18 : 72) + (z0aVar != null && (oj3Var = z0aVar.V) != null && (oj3Var.a() > 0L ? 1 : (oj3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                d1a d1aVar3 = this.A0;
                d1aVar3.setLayoutParams(d1aVar3.getLayoutParams());
            }
            if (gk3Var.getActionBar().getBackButton() != null && (gk3Var.getActionBar().getBackButton().getDrawable() instanceof n47)) {
                gd0 gd0Var = new gd0(false);
                gk3Var.getActionBar().setBackButtonDrawable(gd0Var);
                gd0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                gk3Var.getActionBar().R(null, null);
                this.A0.a(hashMap.size(), false);
                this.E0.setVisibility(P() ? 0 : 8);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            gk3Var.getActionBar().x();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof ci4) && (qa9Var3 = ((ci4) getChildAt(i3)).d) != null) {
                    qa9Var3.f();
                }
                if (getChildAt(i3) instanceof rz9) {
                    ((rz9) getChildAt(i3)).d(true);
                }
            }
            ci4 ci4Var = this.P0;
            if (ci4Var != null && (qa9Var2 = ci4Var.d) != null) {
                qa9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof ci4) && (qa9Var = ((ci4) view).d) != null) {
                    qa9Var.f();
                }
            }
        }
    }

    public final void T() {
        this.W.l();
        m(false);
        kmc kmcVar = this.N;
        if (kmcVar != null) {
            kmcVar.y.f();
        }
    }

    @Override // bl5
    public final void a(oib oibVar, RectF rectF) {
        oibVar.b = true;
    }

    @Override // bi4
    public final boolean d(th4 th4Var) {
        return this.C0.containsKey(th4Var);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.g3;
        b1a b1aVar = this.m0;
        if (i == i3) {
            this.j0.e(ef7.s1(this.K0).L0(0L) != null, true);
            b1aVar.X();
            b1aVar.O(true);
            return;
        }
        if (i == lq7.y1 || i == lq7.r) {
            b1aVar.X();
            b1aVar.O(true);
        } else {
            if (i == lq7.V0) {
                this.r0.O(true);
                return;
            }
            if (i == lq7.A5) {
                Object obj = objArr[0];
                x0a x0aVar = this.y0;
                if (obj == x0aVar.T) {
                    x0aVar.O(true);
                }
            }
        }
    }

    @Override // bi4
    public final void e() {
        S(true);
    }

    @Override // bl5
    public final void f(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                ra9 ra9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        ra9Var = this.b0;
                    } else if (view == this.i0) {
                        ra9Var = this.l0;
                    } else if (view == this.n0) {
                        ra9Var = this.q0;
                    } else if (view == this.u0) {
                        ra9Var = this.x0;
                    } else {
                        rz9 rz9Var = this.J0;
                        if (view == rz9Var) {
                            ra9Var = rz9Var.b;
                        } else {
                            xm8 xm8Var = this.s0;
                            if (view == xm8Var) {
                                ra9Var = xm8Var.c;
                            } else if (view instanceof ci4) {
                                ra9Var = ((ci4) view).b;
                            }
                        }
                    }
                }
                if (ra9Var != null) {
                    uk0.a(ra9Var, canvas, rectF, ra9Var, this);
                }
                if (view == frameLayout) {
                    ci4 ci4Var = this.P0;
                    if (ci4Var.getVisibility() == 0) {
                        fu fuVar = ci4Var.b;
                        uk0.a(fuVar, canvas, rectF, fuVar, this);
                    }
                }
            }
        }
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<ti4> getCurrentSearchFilters() {
        return this.D0;
    }

    public rz9 getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.U0;
    }

    @Override // umc
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.E0;
    }

    public tmc getTabsView() {
        return this.N;
    }

    @Override // bi4
    public final void h(a77 a77Var, View view, int i) {
        boolean z;
        th4 th4Var = new th4(a77Var.e1(), a77.B0(a77Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(th4Var)) {
            hashMap.remove(th4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(th4Var, a77Var);
        }
        if (hashMap.size() == 0) {
            S(false);
        } else {
            this.A0.a(hashMap.size(), true);
            r7 r7Var = this.F0;
            if (r7Var != null) {
                r7Var.setVisibility(hashMap.size() == 1 ? 0 : 8);
            }
            if (this.E0 != null) {
                boolean P = P();
                int i2 = P ? 0 : 8;
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    vsb.x(this, animatedVectorDrawable, xrb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (P) {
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
                    } else if (!((a77) hashMap.get((th4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.H0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof sia) {
            ((sia) view).b(hashMap.containsKey(th4Var), true);
            return;
        }
        if (view instanceof dna) {
            ((dna) view).b(i, hashMap.containsKey(th4Var), true);
            return;
        }
        if (view instanceof via) {
            ((via) view).f(hashMap.containsKey(th4Var), true);
            return;
        }
        if (view instanceof oia) {
            ((oia) view).e(hashMap.containsKey(th4Var), true);
        } else if (view instanceof gx2) {
            ((gx2) view).c(hashMap.containsKey(th4Var), true);
        } else if (view instanceof ag3) {
            ((ag3) view).e0(hashMap.containsKey(th4Var), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nca ncaVar = this.Z0;
        if (ncaVar != null) {
            ncaVar.a();
            this.Z0 = null;
        }
        nca ncaVar2 = new nca(lq7.f(this.K0), this);
        ncaVar2.b(lq7.g3);
        ncaVar2.b(lq7.y1);
        ncaVar2.b(lq7.r);
        ncaVar2.b(lq7.V0);
        ncaVar2.b(lq7.A5);
        this.Z0 = ncaVar2;
        this.h0 = true;
        b1a b1aVar = this.m0;
        if (b1aVar != null) {
            b1aVar.O(false);
        }
        u0a u0aVar = this.r0;
        if (u0aVar != null) {
            u0aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        nca ncaVar = this.Z0;
        if (ncaVar != null) {
            ncaVar.a();
            this.Z0 = null;
        }
    }

    @Override // umc
    public final void q() {
        this.T0.L();
    }

    @Override // bi4
    public final void r(a77 a77Var) {
        this.M0.presentFragment(N(this.K0, a77Var));
        S(false);
    }

    public void setBlurredBackgroundDrawableFactory(ll0 ll0Var) {
        this.a1 = ll0Var;
    }

    public void setFilteredSearchViewDelegate(rh4 rh4Var) {
        this.O0 = rh4Var;
    }

    public void setKeyboardHeight(int i) {
        this.Q0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof ci4) {
                ((ci4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof rz9) {
                ((rz9) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override // umc
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        kmc kmcVar = this.N;
        if (kmcVar != null) {
            kmcVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override // umc
    public final void t(View view, View view2, int i, int i2) {
        z0a z0aVar = this.e0;
        ci4 ci4Var = this.P0;
        if (i == 0) {
            if (ci4Var.getVisibility() == 0) {
                ci4Var.i(this.O0, false);
                z0aVar.B0 = null;
            } else {
                ci4Var.i(null, false);
                rh4 rh4Var = this.O0;
                z0aVar.B0 = rh4Var;
                if (rh4Var != null) {
                    ((jh3) rh4Var).i(false, null, z0aVar.z0, z0aVar.A0);
                }
            }
        } else if (view instanceof ci4) {
            ((ci4) view).i(this.O0, i2 == 0 && ci4Var.getVisibility() != 0);
        }
        if (view2 instanceof ci4) {
            ((ci4) view2).i(null, false);
        } else {
            z0aVar.B0 = null;
            ci4Var.i(null, false);
        }
    }

    @Override // bi4
    public final boolean u() {
        return this.B0;
    }
}
