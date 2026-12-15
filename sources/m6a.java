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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class m6a extends htc implements yk4, qv7, kp5 {
    public j6a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public t7 E0;
    public t7 F0;
    public t7 G0;
    public t7 H0;
    public s6 I0;
    public a5a J0;
    public final int K0;
    public boolean L0;
    public final om3 M0;
    public String N0;
    public pk4 O0;
    public final zk4 P0;
    public int Q0;
    public boolean R0;
    public final aj9 S0;
    public final int T0;
    public int U0;
    public final long V0;
    public final ko0 W;
    public int W0;
    public int X0;
    public s9d Y0;
    public tm0 Z0;
    public final FrameLayout a0;
    public final zc9 b0;
    public final z5a c0;
    public final ve3 d0;
    public final f6a e0;
    public final qb6 f0;
    public final kf9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final z5a j0;
    public final qb6 k0;
    public final gg9 l0;
    public final h6a m0;
    public final FrameLayout n0;
    public final z5a o0;
    public final qb6 p0;
    public final gg9 q0;
    public final a6a r0;
    public final js8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final z5a v0;
    public final qb6 w0;
    public final gg9 x0;
    public final d6a y0;
    public ImageView z0;

    public m6a(Activity activity, om3 om3Var, int i, int i2, int i3, long j, aj9 aj9Var) {
        super(activity, null);
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i4 = ilc.t0;
        this.K0 = i4;
        this.U0 = 0;
        this.T0 = i3;
        this.V0 = j;
        this.M0 = om3Var;
        this.S0 = aj9Var;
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
        this.e0 = new f6a(vl3Var, activity, om3Var, i, i2, ve3Var, om3Var.G, om3Var, activity);
        byte b = 1;
        if (i2 == 15) {
            ArrayList o3 = om3Var.o3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < o3.size(); i5 = gaf.c(i5, 1, ((TLRPC.Dialog) o3.get(i5)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        zc9 zc9Var = new zc9((byte) 3, activity, vl3Var);
        this.b0 = zc9Var;
        zc9Var.setItemAnimator(this.d0);
        zc9Var.setPivotY(0.0f);
        zc9Var.setClipToPadding(false);
        zc9Var.setAdapter(this.e0);
        zc9Var.setVerticalScrollBarEnabled(true);
        zc9Var.setInstantClick(true);
        byte b2 = 2;
        zc9Var.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        qb6 qb6Var = new qb6(1, false);
        this.f0 = qb6Var;
        zc9Var.setLayoutManager(qb6Var);
        zc9Var.X1 = true;
        zc9Var.Y1 = false;
        zc9Var.setOnScrollListener(new b6a(vl3Var, om3Var, b2));
        byte b3 = 16;
        zc9Var.I0(new du9(vl3Var, b3));
        zk4 zk4Var = new zk4(this.M0);
        this.P0 = zk4Var;
        cv cvVar = zk4Var.b;
        cvVar.setClipToPadding(false);
        cvVar.k(new e6a(vl3Var, b));
        cvVar.I0(new du9(vl3Var, b3));
        zk4Var.setUiCallback(this);
        zk4Var.setVisibility(8);
        zk4Var.setChatPreviewDelegate(aj9Var);
        ro4 ro4Var = new ro4(activity, null);
        ro4Var.setViewType(1);
        z5a z5aVar = new z5a(vl3Var, activity, ro4Var, b2);
        this.c0 = z5aVar;
        z5aVar.d.setText(ki6.M0(2131747813, null));
        z5aVar.e.setVisibility(8);
        z5aVar.setVisibility(8);
        z5aVar.addView(ro4Var, 0);
        z5aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(z5aVar);
        frameLayout.addView(zc9Var);
        frameLayout.addView(zk4Var);
        zc9Var.setEmptyView(z5aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        g6a g6aVar = new g6a(vl3Var);
        g6aVar.m = false;
        g6aVar.C = false;
        f73 f73Var = f73.h;
        g6aVar.o(f73Var);
        g6aVar.n(350L);
        gg9 gg9Var = new gg9(activity, null);
        this.l0 = gg9Var;
        gg9Var.setItemAnimator(g6aVar);
        gg9Var.setPivotY(0.0f);
        gg9Var.setVerticalScrollBarEnabled(true);
        gg9Var.setInstantClick(true);
        gg9Var.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        qb6 qb6Var2 = new qb6(1, false);
        this.k0 = qb6Var2;
        gg9Var.setLayoutManager(qb6Var2);
        gg9Var.X1 = true;
        gg9Var.Y1 = false;
        gg9Var.setClipToPadding(false);
        ro4 ro4Var2 = new ro4(activity, null);
        ro4Var2.setViewType(1);
        z5a z5aVar2 = new z5a(vl3Var, activity, ro4Var2, (byte) 3);
        this.j0 = z5aVar2;
        z5aVar2.d.setText(ki6.M0(2131747813, null));
        z5aVar2.e.setVisibility(8);
        z5aVar2.setVisibility(8);
        z5aVar2.addView(ro4Var2, 0);
        z5aVar2.e(true, false);
        frameLayout2.addView(z5aVar2);
        frameLayout2.addView(gg9Var);
        gg9Var.setEmptyView(z5aVar2);
        h6a h6aVar = new h6a(vl3Var, gg9Var, activity, this.K0, i3, om3Var);
        this.m0 = h6aVar;
        gg9Var.setAdapter(h6aVar);
        gg9Var.setOnScrollListener(new b6a(vl3Var, om3Var, (byte) 3));
        gg9Var.I0(new du9(vl3Var, (byte) 16));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        y5a y5aVar = new y5a(vl3Var);
        byte b4 = 0;
        y5aVar.m = false;
        y5aVar.C = false;
        y5aVar.o(f73Var);
        y5aVar.n(350L);
        gg9 gg9Var2 = new gg9(activity, null);
        this.q0 = gg9Var2;
        gg9Var2.setItemAnimator(y5aVar);
        gg9Var2.setPivotY(0.0f);
        gg9Var2.setClipToPadding(false);
        gg9Var2.setVerticalScrollBarEnabled(true);
        gg9Var2.setInstantClick(true);
        gg9Var2.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        qb6 qb6Var3 = new qb6(1, false);
        this.p0 = qb6Var3;
        gg9Var2.setLayoutManager(qb6Var3);
        gg9Var2.X1 = true;
        gg9Var2.Y1 = false;
        ro4 ro4Var3 = new ro4(activity, null);
        ro4Var3.setViewType(1);
        z5a z5aVar3 = new z5a(vl3Var, activity, ro4Var3, b4);
        this.o0 = z5aVar3;
        z5aVar3.d.setText(ki6.M0(2131747813, null));
        z5aVar3.e.setVisibility(8);
        z5aVar3.setVisibility(8);
        z5aVar3.addView(ro4Var3, 0);
        z5aVar3.e(true, false);
        frameLayout3.addView(z5aVar3);
        frameLayout3.addView(gg9Var2);
        gg9Var2.setEmptyView(z5aVar3);
        a6a a6aVar = new a6a(vl3Var, gg9Var2, activity, this.K0, i3);
        this.r0 = a6aVar;
        gg9Var2.setAdapter(a6aVar);
        gg9Var2.setOnScrollListener(new b6a(vl3Var, om3Var, b4));
        gg9Var2.I0(new du9(vl3Var, (byte) 16));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        c6a c6aVar = new c6a(vl3Var);
        c6aVar.m = false;
        c6aVar.C = false;
        c6aVar.o(f73Var);
        c6aVar.n(350L);
        gg9 gg9Var3 = new gg9(activity, null);
        this.x0 = gg9Var3;
        gg9Var3.setItemAnimator(c6aVar);
        gg9Var3.setPivotY(0.0f);
        byte b5 = 1;
        gg9Var3.setVerticalScrollBarEnabled(true);
        gg9Var3.setInstantClick(true);
        gg9Var3.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        qb6 qb6Var4 = new qb6(1, false);
        this.w0 = qb6Var4;
        gg9Var3.setLayoutManager(qb6Var4);
        gg9Var3.X1 = true;
        gg9Var3.Y1 = false;
        gg9Var3.setClipToPadding(false);
        ro4 ro4Var4 = new ro4(activity, null);
        ro4Var4.setViewType(1);
        z5a z5aVar4 = new z5a(vl3Var, activity, ro4Var4, b5);
        this.v0 = z5aVar4;
        z5aVar4.d.setText(ki6.M0(2131747813, null));
        z5aVar4.e.setVisibility(8);
        z5aVar4.setVisibility(8);
        z5aVar4.addView(ro4Var4, 0);
        z5aVar4.e(true, false);
        frameLayout4.addView(z5aVar4);
        frameLayout4.addView(gg9Var3);
        gg9Var3.setEmptyView(z5aVar4);
        d6a d6aVar = new d6a(vl3Var, gg9Var3, activity, this.K0);
        this.y0 = d6aVar;
        gg9Var3.setAdapter(d6aVar);
        gg9Var3.setOnScrollListener(new b6a(vl3Var, om3Var, b5));
        gg9Var3.I0(new du9(vl3Var, (byte) 16));
        this.g0 = new kf9(zc9Var, true);
        js8 js8Var = new js8(activity, om3Var);
        this.s0 = js8Var;
        akc akcVar = js8Var.c;
        akcVar.setClipToPadding(false);
        akcVar.k(new e6a(vl3Var, (byte) 0));
        akcVar.I0(new du9(vl3Var, (byte) 16));
        ko0 ko0Var = new ko0(vl3Var);
        this.W = ko0Var;
        setAdapter(ko0Var);
    }

    public static gw1 M(int i, db7 db7Var) {
        Bundle bundle = new Bundle();
        long B0 = db7.B0(db7Var.k);
        if (si3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (si3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = oj7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", db7Var.f1());
        return new gw1(bundle);
    }

    public static void Q(FrameLayout frameLayout, gg9 gg9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            gg9Var.x1(0, i, 0, i2);
        } else {
            gg9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gg9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            xsc xscVar = this.N;
            if (xscVar != null && xscVar.getCurrentTabId() != 0) {
                this.N.f(0, 0);
            }
            f6a f6aVar = this.e0;
            if (f6aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((ql4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                f6aVar.T(i, str);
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
            if (((l6a) arrayList2.get(i2)).a == 3 && ((l6a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.K0;
        if (!ilc.h(i).p() && !oj7.s1(i).N3()) {
            for (db7 db7Var : this.C0.values()) {
                if (db7Var.F0() != null && db7Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        z5a z5aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        z5a z5aVar2 = this.c0;
        if (isEmpty) {
            z5aVar2.e.setVisibility(8);
        } else {
            z5aVar2.e.setVisibility(0);
            z5aVar2.e.setText(ki6.a0(null, null, 2131747811, str));
        }
        f6a f6aVar = this.e0;
        xl3 xl3Var = f6aVar.V;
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
            ql4 ql4Var = (ql4) arrayList.get(i2);
            byte b = ql4Var.d;
            if (b == 4) {
                TLObject tLObject = ql4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !bf2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) ql4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                ol4 ol4Var = ql4Var.g;
                long j5 = ol4Var.b;
                j4 = ol4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        d6a d6aVar = this.y0;
        d6aVar.getClass();
        if (ql5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            oj7.s1(this.K0).L0(0L);
            h6a h6aVar = this.m0;
            gg9 gg9Var = h6aVar.d;
            ArrayList arrayList2 = h6aVar.T;
            ArrayList arrayList3 = h6aVar.U;
            ArrayList arrayList4 = h6aVar.V;
            xf3 xf3Var = h6aVar.f0;
            h6aVar.X();
            if (!TextUtils.equals(str, h6aVar.e0)) {
                h6aVar.e0 = str;
                bm.r(xf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(h6aVar.e0);
                ArrayList arrayList5 = h6aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    h6aVar.O(true);
                    h6aVar.d0++;
                    z5 = false;
                    h6aVar.Z = false;
                    h6aVar.a0 = false;
                    h6aVar.b0 = false;
                    h6aVar.c0 = 0;
                    if (gg9Var != null) {
                        gg9Var.A0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    bm.g3(xf3Var, 1000L);
                    h6aVar.Z = true;
                    h6aVar.a0 = true;
                    h6aVar.O(true);
                    if (gg9Var != null) {
                        z5 = false;
                        gg9Var.A0(0);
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
            a6a a6aVar = this.r0;
            gg9 gg9Var2 = a6aVar.d;
            an3 an3Var = a6aVar.i0;
            if (TextUtils.equals(str, a6aVar.h0)) {
                z4 = false;
            } else {
                a6aVar.h0 = str;
                bm.r(an3Var);
                boolean isEmpty3 = TextUtils.isEmpty(a6aVar.h0);
                ArrayList arrayList6 = a6aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    a6aVar.O(true);
                    a6aVar.g0++;
                    z4 = false;
                    a6aVar.c0 = false;
                    a6aVar.d0 = false;
                    a6aVar.e0 = false;
                    a6aVar.f0 = 0;
                    if (gg9Var2 != null) {
                        gg9Var2.A0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    bm.g3(an3Var, 1000L);
                    a6aVar.c0 = true;
                    a6aVar.d0 = true;
                    a6aVar.O(true);
                    if (gg9Var2 != null) {
                        gg9Var2.A0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z4);
            if (TextUtils.isEmpty(str)) {
                a6aVar.W();
                return;
            }
            return;
        }
        js8 js8Var = this.s0;
        if (view == js8Var) {
            akc akcVar = js8Var.c;
            ArrayList arrayList7 = js8Var.n;
            if (TextUtils.equals(js8Var.x, str)) {
                return;
            }
            if (js8Var.L >= 0) {
                ConnectionsManager.getInstance(js8Var.b).cancelRequest(js8Var.L, true);
                js8Var.L = -1;
            }
            js8Var.w = false;
            js8Var.I.setLoading(false);
            js8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                js8Var.r = 0;
                z3 = true;
                js8Var.M++;
                js8Var.s = false;
                arrayList7.clear();
                js8Var.a(false);
            } else {
                z3 = true;
                js8Var.b(str);
                js8Var.r = 0;
                js8Var.M++;
                js8Var.s = false;
                arrayList7.clear();
            }
            js8Var.d();
            akcVar.A0(0);
            akcVar.h3.O(z3);
            return;
        }
        if (view == this.u0) {
            if (ql5.Y(str, null) != null) {
                if (z) {
                    this.w0.g1(0, 0);
                }
                d6aVar.Z(str);
                this.v0.b(this.Q0, false);
                return;
            }
            return;
        }
        if (view != this.a0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof zk4) {
                zk4 zk4Var = (zk4) view;
                zk4Var.setUseFromUserAsAvatar(a != 0);
                zk4Var.c.b(this.Q0, false);
                zk4Var.h(j2, this.V0, j6, j7, sl4.l3[((l6a) ((ArrayList) this.W.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof a5a) {
                a5a a5aVar = (a5a) view;
                a5aVar.a.b(this.Q0, false);
                a5aVar.L = str;
                a5aVar.d(false);
                return;
            }
            return;
        }
        zk4 zk4Var2 = this.P0;
        if (!(j2 == 0 && this.V0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            zk4Var2.setTag(1);
            zk4Var2.i(this.O0, false);
            zk4Var2.animate().setListener(null).cancel();
            if (z) {
                zk4Var2.setVisibility(0);
                zk4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (zk4Var2.getVisibility() != 0) {
                    zk4Var2.setVisibility(0);
                    zk4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                zk4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            z5aVar = z5aVar2;
            this.P0.h(j2, this.V0, j3, j4, null, i3, str, z2);
            z5aVar.setVisibility(8);
        } else {
            this.L0 = false;
            f6aVar.T(i3, str);
            f6aVar.B0 = this.O0;
            zk4Var2.animate().setListener(null).cancel();
            zk4Var2.i(null, false);
            if (z) {
                z5aVar2.e(!(f6aVar.E0 > 0), false);
                z5aVar2.e(f6aVar.E0 > 0, false);
            } else if (!f6aVar.M()) {
                z5aVar2.e(f6aVar.E0 > 0, true);
            }
            if (z) {
                zk4Var2.setVisibility(8);
            } else if (zk4Var2.getVisibility() != 8) {
                zk4Var2.animate().alpha(0.0f).setListener(new c19((Object) this, (byte) 12)).setDuration(150L).start();
            }
            zk4Var2.setTag(null);
            z5aVar = z5aVar2;
        }
        z5aVar.b(this.Q0, false);
        zk4Var2.c.b(this.Q0, false);
    }

    public final void R(boolean z) {
        fg9 fg9Var;
        fg9 fg9Var2;
        fg9 fg9Var3;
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
                        izb.s(this.z0, gyb.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.z0;
                        int i = gyb.t8;
                        izb.R(imageView2, gyb.c0(gyb.v0(null, i, false), 1, -1), null, izb.M(i), null);
                        this.z0.setOnClickListener(new su8(this, (byte) 21));
                        this.I0.addView(this.z0, l3f.p(54, 54, 0.0f, 16));
                    }
                    j6a j6aVar = new j6a(this.I0.getContext());
                    this.A0 = j6aVar;
                    j6aVar.setTextSize(18);
                    this.A0.setTypeface(bm.o());
                    j6a j6aVar2 = this.A0;
                    int i2 = gyb.s8;
                    jy9 jy9Var = new jy9((byte) 23);
                    jy9 jy9Var2 = new jy9((byte) 24);
                    int P = izb.P(i2, -1, 0, 0.0f, null);
                    jy9Var2.e(P, j6aVar2);
                    czb w = izb.w(101, j6aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = jy9Var;
                    w.o = jy9Var2;
                    w.m = false;
                    w.g = P;
                    this.I0.addView(this.A0, l3f.m(1.0f, 0, -1, om3Var.X ? 18 : 72, 0, 0));
                    this.A0.setOnTouchListener(new y52((byte) 19));
                    t7 g = this.I0.g(203, R.drawable.avd_speed, bm.M(54.0f), ki6.M0(2131754796, null));
                    this.E0 = g;
                    if (g.getIconView() != null) {
                        izb.s(this.E0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.F0 = this.I0.g(uv7.d3, R.drawable.msg_message, bm.M(54.0f), ki6.M0(2131754873, null));
                    this.G0 = this.I0.g(uv7.e3, R.drawable.msg_forward, bm.M(54.0f), ki6.M0(2131750541, null));
                    this.H0 = this.I0.g(uv7.f3, R.drawable.msg_delete, bm.M(54.0f), ki6.M0(2131751557, null));
                }
            }
            if (this.A0 != null) {
                f6a f6aVar = this.e0;
                ((ViewGroup.MarginLayoutParams) this.A0.getLayoutParams()).leftMargin = bm.M((om3Var.X ? 18 : 72) + (f6aVar != null && (xl3Var = f6aVar.V) != null && (xl3Var.a() > 0L ? 1 : (xl3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                j6a j6aVar3 = this.A0;
                j6aVar3.setLayoutParams(j6aVar3.getLayoutParams());
            }
            if (om3Var.getActionBar().getBackButton() != null && (om3Var.getActionBar().getBackButton().getDrawable() instanceof p87)) {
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
                if ((getChildAt(i3) instanceof zk4) && (fg9Var3 = ((zk4) getChildAt(i3)).d) != null) {
                    fg9Var3.f();
                }
                if (getChildAt(i3) instanceof a5a) {
                    ((a5a) getChildAt(i3)).d(true);
                }
            }
            zk4 zk4Var = this.P0;
            if (zk4Var != null && (fg9Var2 = zk4Var.d) != null) {
                fg9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof zk4) && (fg9Var = ((zk4) view).d) != null) {
                    fg9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        m(false);
        xsc xscVar = this.N;
        if (xscVar != null) {
            xscVar.b();
        }
    }

    @Override // kp5
    public final void a(xob xobVar, RectF rectF) {
        xobVar.b = true;
    }

    @Override // yk4
    public final boolean b(rk4 rk4Var) {
        return this.C0.containsKey(rk4Var);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.i3;
        h6a h6aVar = this.m0;
        if (i == i3) {
            this.j0.e(oj7.s1(this.K0).L0(0L) != null, true);
            h6aVar.X();
            h6aVar.O(true);
            return;
        }
        if (i == uv7.A1 || i == uv7.r) {
            h6aVar.X();
            h6aVar.O(true);
        } else {
            if (i == uv7.X0) {
                this.r0.O(true);
                return;
            }
            if (i == uv7.C5) {
                Object obj = objArr[0];
                d6a d6aVar = this.y0;
                if (obj == d6aVar.T) {
                    d6aVar.O(true);
                }
            }
        }
    }

    @Override // kp5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                gg9 gg9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        gg9Var = this.b0;
                    } else if (view == this.i0) {
                        gg9Var = this.l0;
                    } else if (view == this.n0) {
                        gg9Var = this.q0;
                    } else if (view == this.u0) {
                        gg9Var = this.x0;
                    } else {
                        a5a a5aVar = this.J0;
                        if (view == a5aVar) {
                            gg9Var = a5aVar.b;
                        } else {
                            js8 js8Var = this.s0;
                            if (view == js8Var) {
                                gg9Var = js8Var.c;
                            } else if (view instanceof zk4) {
                                gg9Var = ((zk4) view).b;
                            }
                        }
                    }
                }
                if (gg9Var != null) {
                    em0.a(gg9Var, canvas, rectF, gg9Var, this);
                }
                if (view == frameLayout) {
                    zk4 zk4Var = this.P0;
                    if (zk4Var.getVisibility() == 0) {
                        cv cvVar = zk4Var.b;
                        em0.a(cvVar, canvas, rectF, cvVar, this);
                    }
                }
            }
        }
    }

    public s6 getActionMode() {
        return this.I0;
    }

    public ArrayList<ql4> getCurrentSearchFilters() {
        return this.D0;
    }

    public a5a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.T0;
    }

    @Override // htc
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.E0;
    }

    public gtc getTabsView() {
        return this.N;
    }

    @Override // yk4
    public final void h() {
        R(true);
    }

    @Override // yk4
    public final void i(db7 db7Var, View view, int i) {
        boolean z;
        rk4 rk4Var = new rk4(db7Var.f1(), db7.B0(db7Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(rk4Var)) {
            hashMap.remove(rk4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(rk4Var, db7Var);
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
                    izb.x(this, animatedVectorDrawable, gyb.s8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((db7) hashMap.get((rk4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.H0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof loa) {
            ((loa) view).b(hashMap.containsKey(rk4Var), true);
            return;
        }
        if (view instanceof xsa) {
            ((xsa) view).b(i, hashMap.containsKey(rk4Var), true);
            return;
        }
        if (view instanceof ooa) {
            ((ooa) view).f(hashMap.containsKey(rk4Var), true);
            return;
        }
        if (view instanceof hoa) {
            ((hoa) view).e(hashMap.containsKey(rk4Var), true);
        } else if (view instanceof mz2) {
            ((mz2) view).c(hashMap.containsKey(rk4Var), true);
        } else if (view instanceof ki3) {
            ((ki3) view).c0(hashMap.containsKey(rk4Var), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s9d s9dVar = this.Y0;
        if (s9dVar != null) {
            s9dVar.a();
            this.Y0 = null;
        }
        s9d s9dVar2 = new s9d(uv7.f(this.K0), this);
        s9dVar2.b(uv7.i3);
        s9dVar2.b(uv7.A1);
        s9dVar2.b(uv7.r);
        s9dVar2.b(uv7.X0);
        s9dVar2.b(uv7.C5);
        this.Y0 = s9dVar2;
        this.h0 = true;
        h6a h6aVar = this.m0;
        if (h6aVar != null) {
            h6aVar.O(false);
        }
        a6a a6aVar = this.r0;
        if (a6aVar != null) {
            a6aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        s9d s9dVar = this.Y0;
        if (s9dVar != null) {
            s9dVar.a();
            this.Y0 = null;
        }
    }

    @Override // yk4
    public final void p(db7 db7Var) {
        this.M0.presentFragment(M(this.K0, db7Var));
        R(false);
    }

    @Override // htc
    public final void q() {
        this.M0.E3();
    }

    @Override // htc
    public final void s(View view, View view2, int i, int i2) {
        f6a f6aVar = this.e0;
        zk4 zk4Var = this.P0;
        if (i == 0) {
            if (zk4Var.getVisibility() == 0) {
                zk4Var.i(this.O0, false);
                f6aVar.B0 = null;
            } else {
                zk4Var.i(null, false);
                pk4 pk4Var = this.O0;
                f6aVar.B0 = pk4Var;
                if (pk4Var != null) {
                    ((tj3) pk4Var).i(false, null, f6aVar.z0, f6aVar.A0);
                }
            }
        } else if (view instanceof zk4) {
            ((zk4) view).i(this.O0, i2 == 0 && zk4Var.getVisibility() != 0);
        }
        if (view2 instanceof zk4) {
            ((zk4) view2).i(null, false);
        } else {
            f6aVar.B0 = null;
            zk4Var.i(null, false);
        }
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        this.Z0 = tm0Var;
    }

    public void setFilteredSearchViewDelegate(pk4 pk4Var) {
        this.O0 = pk4Var;
    }

    public void setKeyboardHeight(int i) {
        this.Q0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof zk4) {
                ((zk4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof a5a) {
                ((a5a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override // htc
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        xsc xscVar = this.N;
        if (xscVar != null) {
            xscVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // yk4
    public final boolean u() {
        return this.B0;
    }
}
