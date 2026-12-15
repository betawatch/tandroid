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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class j6a extends dtc implements xk4, nv7, hp5 {
    public g6a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public t7 E0;
    public t7 F0;
    public t7 G0;
    public t7 H0;
    public s6 I0;
    public x4a J0;
    public final int K0;
    public boolean L0;
    public final om3 M0;
    public String N0;
    public ok4 O0;
    public final yk4 P0;
    public int Q0;
    public boolean R0;
    public final xi9 S0;
    public final int T0;
    public int U0;
    public final long V0;
    public final ko0 W;
    public int W0;
    public int X0;
    public o9d Y0;
    public tm0 Z0;
    public final FrameLayout a0;
    public final wc9 b0;
    public final w5a c0;
    public final ve3 d0;
    public final c6a e0;
    public final nb6 f0;
    public final hf9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final w5a j0;
    public final nb6 k0;
    public final dg9 l0;
    public final e6a m0;
    public final FrameLayout n0;
    public final w5a o0;
    public final nb6 p0;
    public final dg9 q0;
    public final x5a r0;
    public final gs8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final w5a v0;
    public final nb6 w0;
    public final dg9 x0;
    public final a6a y0;
    public ImageView z0;

    public j6a(Activity activity, om3 om3Var, int i, int i2, int i3, long j, xi9 xi9Var) {
        super(activity, null);
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i4 = dlc.t0;
        this.K0 = i4;
        this.U0 = 0;
        this.T0 = i3;
        this.V0 = j;
        this.M0 = om3Var;
        this.S0 = xi9Var;
        ve3 ve3Var = new ve3();
        this.d0 = ve3Var;
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 350;
        ve3Var.f = (short) 0;
        ve3Var.g = (short) 0;
        ve3Var.d = (short) 0;
        ve3Var.i = new OvershootInterpolator(1.1f);
        ve3Var.o = f73.h;
        vl3 vl3Var = (vl3) this;
        this.e0 = new c6a(vl3Var, activity, om3Var, i, i2, ve3Var, om3Var.G, om3Var, activity);
        byte b = 1;
        if (i2 == 15) {
            ArrayList o3 = om3Var.o3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < o3.size(); i5 = caf.c(i5, 1, ((TLRPC.Dialog) o3.get(i5)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        wc9 wc9Var = new wc9((byte) 3, activity, vl3Var);
        this.b0 = wc9Var;
        wc9Var.setItemAnimator(this.d0);
        wc9Var.setPivotY(0.0f);
        wc9Var.setClipToPadding(false);
        wc9Var.setAdapter(this.e0);
        wc9Var.setVerticalScrollBarEnabled(true);
        wc9Var.setInstantClick(true);
        byte b2 = 2;
        wc9Var.setVerticalScrollbarPosition(hi6.a0 ? 1 : 2);
        nb6 nb6Var = new nb6(1, false);
        this.f0 = nb6Var;
        wc9Var.setLayoutManager(nb6Var);
        wc9Var.X1 = true;
        wc9Var.Y1 = false;
        wc9Var.setOnScrollListener(new y5a(vl3Var, om3Var, b2));
        wc9Var.I0(new iv9(vl3Var, (byte) 15));
        yk4 yk4Var = new yk4(this.M0);
        this.P0 = yk4Var;
        cv cvVar = yk4Var.b;
        cvVar.setClipToPadding(false);
        cvVar.k(new b6a(vl3Var, b));
        cvVar.I0(new iv9(vl3Var, (byte) 15));
        yk4Var.setUiCallback(this);
        yk4Var.setVisibility(8);
        yk4Var.setChatPreviewDelegate(xi9Var);
        qo4 qo4Var = new qo4(activity, null);
        qo4Var.setViewType(1);
        w5a w5aVar = new w5a(vl3Var, activity, qo4Var, b2);
        this.c0 = w5aVar;
        w5aVar.d.setText(hi6.M0(2131747813, null));
        w5aVar.e.setVisibility(8);
        w5aVar.setVisibility(8);
        w5aVar.addView(qo4Var, 0);
        w5aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(w5aVar);
        frameLayout.addView(wc9Var);
        frameLayout.addView(yk4Var);
        wc9Var.setEmptyView(w5aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        d6a d6aVar = new d6a(vl3Var);
        d6aVar.m = false;
        d6aVar.C = false;
        f73 f73Var = f73.h;
        d6aVar.o(f73Var);
        d6aVar.n(350L);
        dg9 dg9Var = new dg9(activity, null);
        this.l0 = dg9Var;
        dg9Var.setItemAnimator(d6aVar);
        dg9Var.setPivotY(0.0f);
        dg9Var.setVerticalScrollBarEnabled(true);
        dg9Var.setInstantClick(true);
        dg9Var.setVerticalScrollbarPosition(hi6.a0 ? 1 : 2);
        nb6 nb6Var2 = new nb6(1, false);
        this.k0 = nb6Var2;
        dg9Var.setLayoutManager(nb6Var2);
        dg9Var.X1 = true;
        dg9Var.Y1 = false;
        dg9Var.setClipToPadding(false);
        qo4 qo4Var2 = new qo4(activity, null);
        qo4Var2.setViewType(1);
        w5a w5aVar2 = new w5a(vl3Var, activity, qo4Var2, (byte) 3);
        this.j0 = w5aVar2;
        w5aVar2.d.setText(hi6.M0(2131747813, null));
        w5aVar2.e.setVisibility(8);
        w5aVar2.setVisibility(8);
        w5aVar2.addView(qo4Var2, 0);
        w5aVar2.e(true, false);
        frameLayout2.addView(w5aVar2);
        frameLayout2.addView(dg9Var);
        dg9Var.setEmptyView(w5aVar2);
        e6a e6aVar = new e6a(vl3Var, dg9Var, activity, this.K0, i3, om3Var);
        this.m0 = e6aVar;
        dg9Var.setAdapter(e6aVar);
        dg9Var.setOnScrollListener(new y5a(vl3Var, om3Var, (byte) 3));
        dg9Var.I0(new iv9(vl3Var, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        v5a v5aVar = new v5a(vl3Var);
        byte b3 = 0;
        v5aVar.m = false;
        v5aVar.C = false;
        v5aVar.o(f73Var);
        v5aVar.n(350L);
        dg9 dg9Var2 = new dg9(activity, null);
        this.q0 = dg9Var2;
        dg9Var2.setItemAnimator(v5aVar);
        dg9Var2.setPivotY(0.0f);
        dg9Var2.setClipToPadding(false);
        dg9Var2.setVerticalScrollBarEnabled(true);
        dg9Var2.setInstantClick(true);
        dg9Var2.setVerticalScrollbarPosition(hi6.a0 ? 1 : 2);
        nb6 nb6Var3 = new nb6(1, false);
        this.p0 = nb6Var3;
        dg9Var2.setLayoutManager(nb6Var3);
        dg9Var2.X1 = true;
        dg9Var2.Y1 = false;
        qo4 qo4Var3 = new qo4(activity, null);
        qo4Var3.setViewType(1);
        w5a w5aVar3 = new w5a(vl3Var, activity, qo4Var3, b3);
        this.o0 = w5aVar3;
        w5aVar3.d.setText(hi6.M0(2131747813, null));
        w5aVar3.e.setVisibility(8);
        w5aVar3.setVisibility(8);
        w5aVar3.addView(qo4Var3, 0);
        w5aVar3.e(true, false);
        frameLayout3.addView(w5aVar3);
        frameLayout3.addView(dg9Var2);
        dg9Var2.setEmptyView(w5aVar3);
        x5a x5aVar = new x5a(vl3Var, dg9Var2, activity, this.K0, i3);
        this.r0 = x5aVar;
        dg9Var2.setAdapter(x5aVar);
        dg9Var2.setOnScrollListener(new y5a(vl3Var, om3Var, b3));
        dg9Var2.I0(new iv9(vl3Var, (byte) 15));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        z5a z5aVar = new z5a(vl3Var);
        z5aVar.m = false;
        z5aVar.C = false;
        z5aVar.o(f73Var);
        z5aVar.n(350L);
        dg9 dg9Var3 = new dg9(activity, null);
        this.x0 = dg9Var3;
        dg9Var3.setItemAnimator(z5aVar);
        dg9Var3.setPivotY(0.0f);
        byte b4 = 1;
        dg9Var3.setVerticalScrollBarEnabled(true);
        dg9Var3.setInstantClick(true);
        dg9Var3.setVerticalScrollbarPosition(hi6.a0 ? 1 : 2);
        nb6 nb6Var4 = new nb6(1, false);
        this.w0 = nb6Var4;
        dg9Var3.setLayoutManager(nb6Var4);
        dg9Var3.X1 = true;
        dg9Var3.Y1 = false;
        dg9Var3.setClipToPadding(false);
        qo4 qo4Var4 = new qo4(activity, null);
        qo4Var4.setViewType(1);
        w5a w5aVar4 = new w5a(vl3Var, activity, qo4Var4, b4);
        this.v0 = w5aVar4;
        w5aVar4.d.setText(hi6.M0(2131747813, null));
        w5aVar4.e.setVisibility(8);
        w5aVar4.setVisibility(8);
        w5aVar4.addView(qo4Var4, 0);
        w5aVar4.e(true, false);
        frameLayout4.addView(w5aVar4);
        frameLayout4.addView(dg9Var3);
        dg9Var3.setEmptyView(w5aVar4);
        a6a a6aVar = new a6a(vl3Var, dg9Var3, activity, this.K0);
        this.y0 = a6aVar;
        dg9Var3.setAdapter(a6aVar);
        dg9Var3.setOnScrollListener(new y5a(vl3Var, om3Var, b4));
        dg9Var3.I0(new iv9(vl3Var, (byte) 15));
        this.g0 = new hf9(wc9Var, true);
        gs8 gs8Var = new gs8(activity, om3Var);
        this.s0 = gs8Var;
        wjc wjcVar = gs8Var.c;
        wjcVar.setClipToPadding(false);
        wjcVar.k(new b6a(vl3Var, (byte) 0));
        wjcVar.I0(new iv9(vl3Var, (byte) 15));
        ko0 ko0Var = new ko0(vl3Var);
        this.W = ko0Var;
        setAdapter(ko0Var);
    }

    public static gw1 M(int i, ab7 ab7Var) {
        Bundle bundle = new Bundle();
        long B0 = ab7.B0(ab7Var.k);
        if (si3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (si3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = lj7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", ab7Var.f1());
        return new gw1(bundle);
    }

    public static void Q(FrameLayout frameLayout, dg9 dg9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            dg9Var.x1(0, i, 0, i2);
        } else {
            dg9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dg9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            tsc tscVar = this.N;
            if (tscVar != null && tscVar.getCurrentTabId() != 0) {
                this.N.f(0, 0);
            }
            c6a c6aVar = this.e0;
            if (c6aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((pl4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                c6aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            ko0 ko0Var = this.W;
            ArrayList arrayList = (ArrayList) ko0Var.b;
            ArrayList arrayList2 = (ArrayList) ko0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((i6a) arrayList2.get(i2)).a == 3 && ((i6a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.K0;
        if (!dlc.h(i).p() && !lj7.s1(i).N3()) {
            for (ab7 ab7Var : this.C0.values()) {
                if (ab7Var.F0() != null && ab7Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        w5a w5aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        w5a w5aVar2 = this.c0;
        if (isEmpty) {
            w5aVar2.e.setVisibility(8);
        } else {
            w5aVar2.e.setVisibility(0);
            w5aVar2.e.setText(hi6.a0(null, null, 2131747811, str));
        }
        c6a c6aVar = this.e0;
        xl3 xl3Var = c6aVar.V;
        long a = xl3Var != null ? xl3Var.a() : 0L;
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
            pl4 pl4Var = (pl4) arrayList.get(i2);
            byte b = pl4Var.d;
            if (b == 4) {
                TLObject tLObject = pl4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !bf2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) pl4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                nl4 nl4Var = pl4Var.g;
                long j5 = nl4Var.b;
                j4 = nl4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        a6a a6aVar = this.y0;
        a6aVar.getClass();
        if (nl5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            lj7.s1(this.K0).L0(0L);
            e6a e6aVar = this.m0;
            dg9 dg9Var = e6aVar.d;
            ArrayList arrayList2 = e6aVar.T;
            ArrayList arrayList3 = e6aVar.U;
            ArrayList arrayList4 = e6aVar.V;
            xf3 xf3Var = e6aVar.f0;
            e6aVar.X();
            if (!TextUtils.equals(str, e6aVar.e0)) {
                e6aVar.e0 = str;
                bm.r(xf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(e6aVar.e0);
                ArrayList arrayList5 = e6aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    e6aVar.O(true);
                    e6aVar.d0++;
                    z5 = false;
                    e6aVar.Z = false;
                    e6aVar.a0 = false;
                    e6aVar.b0 = false;
                    e6aVar.c0 = 0;
                    if (dg9Var != null) {
                        dg9Var.A0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    bm.g3(xf3Var, 1000L);
                    e6aVar.Z = true;
                    e6aVar.a0 = true;
                    e6aVar.O(true);
                    if (dg9Var != null) {
                        z5 = false;
                        dg9Var.A0(0);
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
            x5a x5aVar = this.r0;
            dg9 dg9Var2 = x5aVar.d;
            an3 an3Var = x5aVar.i0;
            if (TextUtils.equals(str, x5aVar.h0)) {
                z4 = false;
            } else {
                x5aVar.h0 = str;
                bm.r(an3Var);
                boolean isEmpty3 = TextUtils.isEmpty(x5aVar.h0);
                ArrayList arrayList6 = x5aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    x5aVar.O(true);
                    x5aVar.g0++;
                    z4 = false;
                    x5aVar.c0 = false;
                    x5aVar.d0 = false;
                    x5aVar.e0 = false;
                    x5aVar.f0 = 0;
                    if (dg9Var2 != null) {
                        dg9Var2.A0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    bm.g3(an3Var, 1000L);
                    x5aVar.c0 = true;
                    x5aVar.d0 = true;
                    x5aVar.O(true);
                    if (dg9Var2 != null) {
                        dg9Var2.A0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z4);
            if (TextUtils.isEmpty(str)) {
                x5aVar.W();
                return;
            }
            return;
        }
        gs8 gs8Var = this.s0;
        if (view == gs8Var) {
            wjc wjcVar = gs8Var.c;
            ArrayList arrayList7 = gs8Var.n;
            if (TextUtils.equals(gs8Var.x, str)) {
                return;
            }
            if (gs8Var.L >= 0) {
                ConnectionsManager.getInstance(gs8Var.b).cancelRequest(gs8Var.L, true);
                gs8Var.L = -1;
            }
            gs8Var.w = false;
            gs8Var.I.setLoading(false);
            gs8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                gs8Var.r = 0;
                z3 = true;
                gs8Var.M++;
                gs8Var.s = false;
                arrayList7.clear();
                gs8Var.a(false);
            } else {
                z3 = true;
                gs8Var.b(str);
                gs8Var.r = 0;
                gs8Var.M++;
                gs8Var.s = false;
                arrayList7.clear();
            }
            gs8Var.d();
            wjcVar.A0(0);
            wjcVar.h3.O(z3);
            return;
        }
        if (view == this.u0) {
            if (nl5.Y(str, null) != null) {
                if (z) {
                    this.w0.g1(0, 0);
                }
                a6aVar.Z(str);
                this.v0.b(this.Q0, false);
                return;
            }
            return;
        }
        if (view != this.a0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof yk4) {
                yk4 yk4Var = (yk4) view;
                yk4Var.setUseFromUserAsAvatar(a != 0);
                yk4Var.c.b(this.Q0, false);
                yk4Var.h(j2, this.V0, j6, j7, rl4.l3[((i6a) ((ArrayList) this.W.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof x4a) {
                x4a x4aVar = (x4a) view;
                x4aVar.a.b(this.Q0, false);
                x4aVar.L = str;
                x4aVar.d(false);
                return;
            }
            return;
        }
        yk4 yk4Var2 = this.P0;
        if (!(j2 == 0 && this.V0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            yk4Var2.setTag(1);
            yk4Var2.i(this.O0, false);
            yk4Var2.animate().setListener(null).cancel();
            if (z) {
                yk4Var2.setVisibility(0);
                yk4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (yk4Var2.getVisibility() != 0) {
                    yk4Var2.setVisibility(0);
                    yk4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                yk4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            w5aVar = w5aVar2;
            this.P0.h(j2, this.V0, j3, j4, null, i3, str, z2);
            w5aVar.setVisibility(8);
        } else {
            this.L0 = false;
            c6aVar.T(i3, str);
            c6aVar.B0 = this.O0;
            yk4Var2.animate().setListener(null).cancel();
            yk4Var2.i(null, false);
            if (z) {
                w5aVar2.e(!(c6aVar.E0 > 0), false);
                w5aVar2.e(c6aVar.E0 > 0, false);
            } else if (!c6aVar.M()) {
                w5aVar2.e(c6aVar.E0 > 0, true);
            }
            if (z) {
                yk4Var2.setVisibility(8);
            } else if (yk4Var2.getVisibility() != 8) {
                yk4Var2.animate().alpha(0.0f).setListener(new z09((Object) this, (byte) 12)).setDuration(150L).start();
            }
            yk4Var2.setTag(null);
            w5aVar = w5aVar2;
        }
        w5aVar.b(this.Q0, false);
        yk4Var2.c.b(this.Q0, false);
    }

    public final void R(boolean z) {
        cg9 cg9Var;
        cg9 cg9Var2;
        cg9 cg9Var3;
        xl3 xl3Var;
        if (this.B0 != z) {
            om3 om3Var = this.M0;
            if (z) {
                if (om3Var.getActionBar().C()) {
                    return;
                }
                if (!om3Var.getActionBar().d("search_view_pager")) {
                    this.I0 = om3Var.getActionBar().t("search_view_pager");
                    if (om3Var.X) {
                        ImageView imageView = new ImageView(getContext());
                        this.z0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.z0.setImageDrawable(new pe0(true));
                        ezb.s(this.z0, cyb.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.z0;
                        int i = cyb.t8;
                        ezb.R(imageView2, cyb.c0(cyb.v0(null, i, false), 1, -1), null, ezb.M(i), null);
                        this.z0.setOnClickListener(new pu8(this, (byte) 21));
                        this.I0.addView(this.z0, h3f.p(54, 54, 0.0f, 16));
                    }
                    g6a g6aVar = new g6a(this.I0.getContext());
                    this.A0 = g6aVar;
                    g6aVar.setTextSize(18);
                    this.A0.setTypeface(bm.o());
                    g6a g6aVar2 = this.A0;
                    int i2 = cyb.s8;
                    gy9 gy9Var = new gy9((byte) 23);
                    gy9 gy9Var2 = new gy9((byte) 24);
                    int P = ezb.P(i2, -1, 0, 0.0f, null);
                    gy9Var2.e(P, g6aVar2);
                    yyb w = ezb.w(101, g6aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = gy9Var;
                    w.o = gy9Var2;
                    w.m = false;
                    w.g = P;
                    this.I0.addView(this.A0, h3f.m(1.0f, 0, -1, om3Var.X ? 18 : 72, 0, 0));
                    this.A0.setOnTouchListener(new y52((byte) 19));
                    t7 g = this.I0.g(203, R.drawable.avd_speed, bm.M(54.0f), hi6.M0(2131754796, null));
                    this.E0 = g;
                    if (g.getIconView() != null) {
                        ezb.s(this.E0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.F0 = this.I0.g(rv7.d3, R.drawable.msg_message, bm.M(54.0f), hi6.M0(2131754873, null));
                    this.G0 = this.I0.g(rv7.e3, R.drawable.msg_forward, bm.M(54.0f), hi6.M0(2131750541, null));
                    this.H0 = this.I0.g(rv7.f3, R.drawable.msg_delete, bm.M(54.0f), hi6.M0(2131751557, null));
                }
            }
            if (this.A0 != null) {
                c6a c6aVar = this.e0;
                ((ViewGroup.MarginLayoutParams) this.A0.getLayoutParams()).leftMargin = bm.M((om3Var.X ? 18 : 72) + (c6aVar != null && (xl3Var = c6aVar.V) != null && (xl3Var.a() > 0L ? 1 : (xl3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                g6a g6aVar3 = this.A0;
                g6aVar3.setLayoutParams(g6aVar3.getLayoutParams());
            }
            if (om3Var.getActionBar().getBackButton() != null && (om3Var.getActionBar().getBackButton().getDrawable() instanceof m87)) {
                pe0 pe0Var = new pe0(false);
                om3Var.getActionBar().setBackButtonDrawable(pe0Var);
                pe0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                bm.w1(om3Var.getParentActivity().getCurrentFocus());
                om3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                this.E0.setVisibility(O() ? 0 : 8);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            om3Var.getActionBar().B();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof yk4) && (cg9Var3 = ((yk4) getChildAt(i3)).d) != null) {
                    cg9Var3.f();
                }
                if (getChildAt(i3) instanceof x4a) {
                    ((x4a) getChildAt(i3)).d(true);
                }
            }
            yk4 yk4Var = this.P0;
            if (yk4Var != null && (cg9Var2 = yk4Var.d) != null) {
                cg9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof yk4) && (cg9Var = ((yk4) view).d) != null) {
                    cg9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        m(false);
        tsc tscVar = this.N;
        if (tscVar != null) {
            tscVar.b();
        }
    }

    @Override // hp5
    public final void a(sob sobVar, RectF rectF) {
        sobVar.b = true;
    }

    @Override // xk4
    public final boolean b(qk4 qk4Var) {
        return this.C0.containsKey(qk4Var);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.i3;
        e6a e6aVar = this.m0;
        if (i == i3) {
            this.j0.e(lj7.s1(this.K0).L0(0L) != null, true);
            e6aVar.X();
            e6aVar.O(true);
            return;
        }
        if (i == rv7.A1 || i == rv7.r) {
            e6aVar.X();
            e6aVar.O(true);
        } else {
            if (i == rv7.X0) {
                this.r0.O(true);
                return;
            }
            if (i == rv7.C5) {
                Object obj = objArr[0];
                a6a a6aVar = this.y0;
                if (obj == a6aVar.T) {
                    a6aVar.O(true);
                }
            }
        }
    }

    @Override // hp5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                dg9 dg9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        dg9Var = this.b0;
                    } else if (view == this.i0) {
                        dg9Var = this.l0;
                    } else if (view == this.n0) {
                        dg9Var = this.q0;
                    } else if (view == this.u0) {
                        dg9Var = this.x0;
                    } else {
                        x4a x4aVar = this.J0;
                        if (view == x4aVar) {
                            dg9Var = x4aVar.b;
                        } else {
                            gs8 gs8Var = this.s0;
                            if (view == gs8Var) {
                                dg9Var = gs8Var.c;
                            } else if (view instanceof yk4) {
                                dg9Var = ((yk4) view).b;
                            }
                        }
                    }
                }
                if (dg9Var != null) {
                    em0.a(dg9Var, canvas, rectF, dg9Var, this);
                }
                if (view == frameLayout) {
                    yk4 yk4Var = this.P0;
                    if (yk4Var.getVisibility() == 0) {
                        cv cvVar = yk4Var.b;
                        em0.a(cvVar, canvas, rectF, cvVar, this);
                    }
                }
            }
        }
    }

    public s6 getActionMode() {
        return this.I0;
    }

    public ArrayList<pl4> getCurrentSearchFilters() {
        return this.D0;
    }

    public x4a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.T0;
    }

    @Override // dtc
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.E0;
    }

    public ctc getTabsView() {
        return this.N;
    }

    @Override // xk4
    public final void h() {
        R(true);
    }

    @Override // xk4
    public final void i(ab7 ab7Var, View view, int i) {
        boolean z;
        qk4 qk4Var = new qk4(ab7Var.f1(), ab7.B0(ab7Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(qk4Var)) {
            hashMap.remove(qk4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(qk4Var, ab7Var);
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
                    ezb.x(this, animatedVectorDrawable, cyb.s8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((ab7) hashMap.get((qk4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.H0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof ioa) {
            ((ioa) view).b(hashMap.containsKey(qk4Var), true);
            return;
        }
        if (view instanceof usa) {
            ((usa) view).b(i, hashMap.containsKey(qk4Var), true);
            return;
        }
        if (view instanceof loa) {
            ((loa) view).f(hashMap.containsKey(qk4Var), true);
            return;
        }
        if (view instanceof eoa) {
            ((eoa) view).e(hashMap.containsKey(qk4Var), true);
        } else if (view instanceof mz2) {
            ((mz2) view).c(hashMap.containsKey(qk4Var), true);
        } else if (view instanceof ki3) {
            ((ki3) view).c0(hashMap.containsKey(qk4Var), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o9d o9dVar = this.Y0;
        if (o9dVar != null) {
            o9dVar.a();
            this.Y0 = null;
        }
        o9d o9dVar2 = new o9d(rv7.f(this.K0), this);
        o9dVar2.b(rv7.i3);
        o9dVar2.b(rv7.A1);
        o9dVar2.b(rv7.r);
        o9dVar2.b(rv7.X0);
        o9dVar2.b(rv7.C5);
        this.Y0 = o9dVar2;
        this.h0 = true;
        e6a e6aVar = this.m0;
        if (e6aVar != null) {
            e6aVar.O(false);
        }
        x5a x5aVar = this.r0;
        if (x5aVar != null) {
            x5aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        o9d o9dVar = this.Y0;
        if (o9dVar != null) {
            o9dVar.a();
            this.Y0 = null;
        }
    }

    @Override // xk4
    public final void p(ab7 ab7Var) {
        this.M0.presentFragment(M(this.K0, ab7Var));
        R(false);
    }

    @Override // dtc
    public final void q() {
        this.M0.E3();
    }

    @Override // dtc
    public final void s(View view, View view2, int i, int i2) {
        c6a c6aVar = this.e0;
        yk4 yk4Var = this.P0;
        if (i == 0) {
            if (yk4Var.getVisibility() == 0) {
                yk4Var.i(this.O0, false);
                c6aVar.B0 = null;
            } else {
                yk4Var.i(null, false);
                ok4 ok4Var = this.O0;
                c6aVar.B0 = ok4Var;
                if (ok4Var != null) {
                    ((tj3) ok4Var).i(false, null, c6aVar.z0, c6aVar.A0);
                }
            }
        } else if (view instanceof yk4) {
            ((yk4) view).i(this.O0, i2 == 0 && yk4Var.getVisibility() != 0);
        }
        if (view2 instanceof yk4) {
            ((yk4) view2).i(null, false);
        } else {
            c6aVar.B0 = null;
            yk4Var.i(null, false);
        }
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        this.Z0 = tm0Var;
    }

    public void setFilteredSearchViewDelegate(ok4 ok4Var) {
        this.O0 = ok4Var;
    }

    public void setKeyboardHeight(int i) {
        this.Q0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof yk4) {
                ((yk4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof x4a) {
                ((x4a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override // dtc
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        tsc tscVar = this.N;
        if (tscVar != null) {
            tscVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // xk4
    public final boolean u() {
        return this.B0;
    }
}
