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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class c5a extends crc implements jk4, nu7, ko5 {
    public z4a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public t7 E0;
    public t7 F0;
    public t7 G0;
    public t7 H0;
    public s6 I0;
    public p3a J0;
    public final int K0;
    public boolean L0;
    public final am3 M0;
    public String N0;
    public ak4 O0;
    public final kk4 P0;
    public int Q0;
    public boolean R0;
    public final a55 S0;
    public final int T0;
    public int U0;
    public final long V0;
    public final ko0 W;
    public int W0;
    public int X0;
    public k7d Y0;
    public tm0 Z0;
    public final FrameLayout a0;
    public final k3a b0;
    public final p4a c0;
    public final he3 d0;
    public final v4a e0;
    public final pa6 f0;
    public final ce9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final p4a j0;
    public final pa6 k0;
    public final ye9 l0;
    public final x4a m0;
    public final FrameLayout n0;
    public final p4a o0;
    public final pa6 p0;
    public final ye9 q0;
    public final q4a r0;
    public final dr8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final p4a v0;
    public final pa6 w0;
    public final ye9 x0;
    public final t4a y0;
    public ImageView z0;

    public c5a(Activity activity, am3 am3Var, int i, int i2, int i3, long j, a55 a55Var) {
        super(activity, null);
        byte b = 0;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i4 = djc.t0;
        this.K0 = i4;
        this.U0 = 0;
        this.T0 = i3;
        this.V0 = j;
        this.M0 = am3Var;
        this.S0 = a55Var;
        he3 he3Var = new he3();
        this.d0 = he3Var;
        he3Var.c = (short) 150;
        he3Var.e = (short) 350;
        he3Var.f = (short) 0;
        he3Var.g = (short) 0;
        he3Var.d = (short) 0;
        he3Var.i = new OvershootInterpolator(1.1f);
        he3Var.o = r63.h;
        hl3 hl3Var = (hl3) this;
        this.e0 = new v4a(hl3Var, activity, am3Var, i, i2, he3Var, am3Var.G, am3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList o3 = am3Var.o3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < o3.size(); i5 = z7f.c(i5, 1, ((TLRPC.Dialog) o3.get(i5)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        byte b3 = 2;
        k3a k3aVar = new k3a(b3, activity, hl3Var);
        this.b0 = k3aVar;
        k3aVar.setItemAnimator(this.d0);
        k3aVar.setPivotY(0.0f);
        k3aVar.setClipToPadding(false);
        k3aVar.setAdapter(this.e0);
        k3aVar.setVerticalScrollBarEnabled(true);
        k3aVar.setInstantClick(true);
        k3aVar.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        pa6 pa6Var = new pa6(1, false);
        this.f0 = pa6Var;
        k3aVar.setLayoutManager(pa6Var);
        k3aVar.X1 = true;
        k3aVar.Y1 = false;
        k3aVar.setOnScrollListener(new r4a(hl3Var, am3Var, b3));
        byte b4 = 12;
        k3aVar.H0(new mw9(hl3Var, b4));
        kk4 kk4Var = new kk4(this.M0);
        this.P0 = kk4Var;
        bv bvVar = kk4Var.b;
        bvVar.setClipToPadding(false);
        bvVar.j(new u4a(hl3Var, b2));
        bvVar.H0(new mw9(hl3Var, b4));
        kk4Var.setUiCallback(this);
        kk4Var.setVisibility(8);
        kk4Var.setChatPreviewDelegate(a55Var);
        ao4 ao4Var = new ao4(activity, null);
        ao4Var.setViewType(1);
        p4a p4aVar = new p4a(hl3Var, activity, ao4Var, b3);
        this.c0 = p4aVar;
        p4aVar.d.setText(jh6.M0(2131747829, null));
        p4aVar.e.setVisibility(8);
        p4aVar.setVisibility(8);
        p4aVar.addView(ao4Var, 0);
        p4aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(p4aVar);
        frameLayout.addView(k3aVar);
        frameLayout.addView(kk4Var);
        k3aVar.setEmptyView(p4aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        w4a w4aVar = new w4a(hl3Var);
        w4aVar.m = false;
        w4aVar.C = false;
        r63 r63Var = r63.h;
        w4aVar.o(r63Var);
        w4aVar.n(350L);
        ye9 ye9Var = new ye9(activity, null);
        this.l0 = ye9Var;
        ye9Var.setItemAnimator(w4aVar);
        ye9Var.setPivotY(0.0f);
        ye9Var.setVerticalScrollBarEnabled(true);
        ye9Var.setInstantClick(true);
        ye9Var.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        pa6 pa6Var2 = new pa6(1, false);
        this.k0 = pa6Var2;
        ye9Var.setLayoutManager(pa6Var2);
        ye9Var.X1 = true;
        ye9Var.Y1 = false;
        ye9Var.setClipToPadding(false);
        ao4 ao4Var2 = new ao4(activity, null);
        ao4Var2.setViewType(1);
        p4a p4aVar2 = new p4a(hl3Var, activity, ao4Var2, (byte) 3);
        this.j0 = p4aVar2;
        p4aVar2.d.setText(jh6.M0(2131747829, null));
        p4aVar2.e.setVisibility(8);
        p4aVar2.setVisibility(8);
        p4aVar2.addView(ao4Var2, 0);
        p4aVar2.e(true, false);
        frameLayout2.addView(p4aVar2);
        frameLayout2.addView(ye9Var);
        ye9Var.setEmptyView(p4aVar2);
        x4a x4aVar = new x4a(hl3Var, ye9Var, activity, this.K0, i3, am3Var);
        this.m0 = x4aVar;
        ye9Var.setAdapter(x4aVar);
        ye9Var.setOnScrollListener(new r4a(hl3Var, am3Var, (byte) 3));
        ye9Var.H0(new mw9(hl3Var, (byte) 12));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        o4a o4aVar = new o4a(hl3Var);
        o4aVar.m = false;
        o4aVar.C = false;
        o4aVar.o(r63Var);
        o4aVar.n(350L);
        ye9 ye9Var2 = new ye9(activity, null);
        this.q0 = ye9Var2;
        ye9Var2.setItemAnimator(o4aVar);
        ye9Var2.setPivotY(0.0f);
        ye9Var2.setClipToPadding(false);
        ye9Var2.setVerticalScrollBarEnabled(true);
        ye9Var2.setInstantClick(true);
        ye9Var2.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        pa6 pa6Var3 = new pa6(1, false);
        this.p0 = pa6Var3;
        ye9Var2.setLayoutManager(pa6Var3);
        ye9Var2.X1 = true;
        ye9Var2.Y1 = false;
        ao4 ao4Var3 = new ao4(activity, null);
        ao4Var3.setViewType(1);
        p4a p4aVar3 = new p4a(hl3Var, activity, ao4Var3, b);
        this.o0 = p4aVar3;
        p4aVar3.d.setText(jh6.M0(2131747829, null));
        p4aVar3.e.setVisibility(8);
        p4aVar3.setVisibility(8);
        p4aVar3.addView(ao4Var3, 0);
        p4aVar3.e(true, false);
        frameLayout3.addView(p4aVar3);
        frameLayout3.addView(ye9Var2);
        ye9Var2.setEmptyView(p4aVar3);
        q4a q4aVar = new q4a(hl3Var, ye9Var2, activity, this.K0, i3);
        this.r0 = q4aVar;
        ye9Var2.setAdapter(q4aVar);
        ye9Var2.setOnScrollListener(new r4a(hl3Var, am3Var, b));
        ye9Var2.H0(new mw9(hl3Var, (byte) 12));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        s4a s4aVar = new s4a(hl3Var);
        s4aVar.m = false;
        s4aVar.C = false;
        s4aVar.o(r63Var);
        s4aVar.n(350L);
        ye9 ye9Var3 = new ye9(activity, null);
        this.x0 = ye9Var3;
        ye9Var3.setItemAnimator(s4aVar);
        ye9Var3.setPivotY(0.0f);
        byte b5 = 1;
        ye9Var3.setVerticalScrollBarEnabled(true);
        ye9Var3.setInstantClick(true);
        ye9Var3.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        pa6 pa6Var4 = new pa6(1, false);
        this.w0 = pa6Var4;
        ye9Var3.setLayoutManager(pa6Var4);
        ye9Var3.X1 = true;
        ye9Var3.Y1 = false;
        ye9Var3.setClipToPadding(false);
        ao4 ao4Var4 = new ao4(activity, null);
        ao4Var4.setViewType(1);
        p4a p4aVar4 = new p4a(hl3Var, activity, ao4Var4, b5);
        this.v0 = p4aVar4;
        p4aVar4.d.setText(jh6.M0(2131747829, null));
        p4aVar4.e.setVisibility(8);
        p4aVar4.setVisibility(8);
        p4aVar4.addView(ao4Var4, 0);
        p4aVar4.e(true, false);
        frameLayout4.addView(p4aVar4);
        frameLayout4.addView(ye9Var3);
        ye9Var3.setEmptyView(p4aVar4);
        t4a t4aVar = new t4a(hl3Var, ye9Var3, activity, this.K0);
        this.y0 = t4aVar;
        ye9Var3.setAdapter(t4aVar);
        ye9Var3.setOnScrollListener(new r4a(hl3Var, am3Var, b5));
        ye9Var3.H0(new mw9(hl3Var, (byte) 12));
        this.g0 = new ce9(k3aVar, true);
        dr8 dr8Var = new dr8(activity, am3Var);
        this.s0 = dr8Var;
        whc whcVar = dr8Var.c;
        whcVar.setClipToPadding(false);
        whcVar.j(new u4a(hl3Var, b));
        whcVar.H0(new mw9(hl3Var, (byte) 12));
        ko0 ko0Var = new ko0(hl3Var);
        this.W = ko0Var;
        setAdapter(ko0Var);
    }

    public static hw1 L(int i, ca7 ca7Var) {
        Bundle bundle = new Bundle();
        long B0 = ca7.B0(ca7Var.k);
        if (fi3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (fi3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = li7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", ca7Var.f1());
        return new hw1(bundle);
    }

    public static void P(FrameLayout frameLayout, ye9 ye9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            ye9Var.x1(0, i, 0, i2);
        } else {
            ye9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ye9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    @Override // jk4
    public final void H(ca7 ca7Var) {
        this.M0.presentFragment(L(this.K0, ca7Var));
        Q(false);
    }

    public final void K() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            R();
            sqc sqcVar = this.N;
            if (sqcVar != null && sqcVar.getCurrentTabId() != 0) {
                this.N.f(0, 0);
            }
            v4a v4aVar = this.e0;
            if (v4aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((bl4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                v4aVar.T(i, str);
            }
        }
    }

    public final int M(int i) {
        int i2 = 0;
        while (true) {
            ko0 ko0Var = this.W;
            ArrayList arrayList = (ArrayList) ko0Var.b;
            ArrayList arrayList2 = (ArrayList) ko0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((b5a) arrayList2.get(i2)).a == 3 && ((b5a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean N() {
        int i = this.K0;
        if (!djc.h(i).p() && !li7.s1(i).N3()) {
            for (ca7 ca7Var : this.C0.values()) {
                if (ca7Var.F0() != null && ca7Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(View view, int i, String str, boolean z) {
        boolean z2;
        p4a p4aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        p4a p4aVar2 = this.c0;
        if (isEmpty) {
            p4aVar2.e.setVisibility(8);
        } else {
            p4aVar2.e.setVisibility(0);
            p4aVar2.e.setText(jh6.a0(null, null, 2131747827, str));
        }
        v4a v4aVar = this.e0;
        jl3 jl3Var = v4aVar.V;
        long a = jl3Var != null ? jl3Var.a() : 0L;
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
            bl4 bl4Var = (bl4) arrayList.get(i2);
            byte b = bl4Var.d;
            if (b == 4) {
                TLObject tLObject = bl4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !ve2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) bl4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                zk4 zk4Var = bl4Var.g;
                long j5 = zk4Var.b;
                j4 = zk4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        t4a t4aVar = this.y0;
        t4aVar.getClass();
        if (qk5.Y(str, null) == null) {
            K();
        }
        if (view == this.i0) {
            li7.s1(this.K0).L0(0L);
            x4a x4aVar = this.m0;
            ye9 ye9Var = x4aVar.d;
            ArrayList arrayList2 = x4aVar.T;
            ArrayList arrayList3 = x4aVar.U;
            ArrayList arrayList4 = x4aVar.V;
            kf3 kf3Var = x4aVar.f0;
            x4aVar.X();
            if (!TextUtils.equals(str, x4aVar.e0)) {
                x4aVar.e0 = str;
                am.r(kf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(x4aVar.e0);
                ArrayList arrayList5 = x4aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    x4aVar.O(true);
                    x4aVar.d0++;
                    z5 = false;
                    x4aVar.Z = false;
                    x4aVar.a0 = false;
                    x4aVar.b0 = false;
                    x4aVar.c0 = 0;
                    if (ye9Var != null) {
                        ye9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    am.g3(kf3Var, 1000L);
                    x4aVar.Z = true;
                    x4aVar.a0 = true;
                    x4aVar.O(true);
                    if (ye9Var != null) {
                        z5 = false;
                        ye9Var.z0(0);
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
            q4a q4aVar = this.r0;
            ye9 ye9Var2 = q4aVar.d;
            nm3 nm3Var = q4aVar.i0;
            if (TextUtils.equals(str, q4aVar.h0)) {
                z4 = false;
            } else {
                q4aVar.h0 = str;
                am.r(nm3Var);
                boolean isEmpty3 = TextUtils.isEmpty(q4aVar.h0);
                ArrayList arrayList6 = q4aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    q4aVar.O(true);
                    q4aVar.g0++;
                    z4 = false;
                    q4aVar.c0 = false;
                    q4aVar.d0 = false;
                    q4aVar.e0 = false;
                    q4aVar.f0 = 0;
                    if (ye9Var2 != null) {
                        ye9Var2.z0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    am.g3(nm3Var, 1000L);
                    q4aVar.c0 = true;
                    q4aVar.d0 = true;
                    q4aVar.O(true);
                    if (ye9Var2 != null) {
                        ye9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z4);
            if (TextUtils.isEmpty(str)) {
                q4aVar.W();
                return;
            }
            return;
        }
        dr8 dr8Var = this.s0;
        if (view == dr8Var) {
            whc whcVar = dr8Var.c;
            ArrayList arrayList7 = dr8Var.n;
            if (TextUtils.equals(dr8Var.x, str)) {
                return;
            }
            if (dr8Var.L >= 0) {
                ConnectionsManager.getInstance(dr8Var.b).cancelRequest(dr8Var.L, true);
                dr8Var.L = -1;
            }
            dr8Var.w = false;
            dr8Var.I.setLoading(false);
            dr8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                dr8Var.r = 0;
                z3 = true;
                dr8Var.M++;
                dr8Var.s = false;
                arrayList7.clear();
                dr8Var.a(false);
            } else {
                z3 = true;
                dr8Var.b(str);
                dr8Var.r = 0;
                dr8Var.M++;
                dr8Var.s = false;
                arrayList7.clear();
            }
            dr8Var.d();
            whcVar.z0(0);
            whcVar.h3.O(z3);
            return;
        }
        if (view == this.u0) {
            if (qk5.Y(str, null) != null) {
                if (z) {
                    this.w0.g1(0, 0);
                }
                t4aVar.Z(str);
                this.v0.b(this.Q0, false);
                return;
            }
            return;
        }
        if (view != this.a0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof kk4) {
                kk4 kk4Var = (kk4) view;
                kk4Var.setUseFromUserAsAvatar(a != 0);
                kk4Var.c.b(this.Q0, false);
                kk4Var.h(j2, this.V0, j6, j7, dl4.l3[((b5a) ((ArrayList) this.W.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof p3a) {
                p3a p3aVar = (p3a) view;
                p3aVar.a.b(this.Q0, false);
                p3aVar.L = str;
                p3aVar.d(false);
                return;
            }
            return;
        }
        kk4 kk4Var2 = this.P0;
        if (!(j2 == 0 && this.V0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            kk4Var2.setTag(1);
            kk4Var2.i(this.O0, false);
            kk4Var2.animate().setListener(null).cancel();
            if (z) {
                kk4Var2.setVisibility(0);
                kk4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (kk4Var2.getVisibility() != 0) {
                    kk4Var2.setVisibility(0);
                    kk4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                kk4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            p4aVar = p4aVar2;
            this.P0.h(j2, this.V0, j3, j4, null, i3, str, z2);
            p4aVar.setVisibility(8);
        } else {
            this.L0 = false;
            v4aVar.T(i3, str);
            v4aVar.B0 = this.O0;
            kk4Var2.animate().setListener(null).cancel();
            kk4Var2.i(null, false);
            if (z) {
                p4aVar2.e(!(v4aVar.E0 > 0), false);
                p4aVar2.e(v4aVar.E0 > 0, false);
            } else if (!v4aVar.M()) {
                p4aVar2.e(v4aVar.E0 > 0, true);
            }
            if (z) {
                kk4Var2.setVisibility(8);
            } else if (kk4Var2.getVisibility() != 8) {
                kk4Var2.animate().alpha(0.0f).setListener(new w29((Object) this, (byte) 11)).setDuration(150L).start();
            }
            kk4Var2.setTag(null);
            p4aVar = p4aVar2;
        }
        p4aVar.b(this.Q0, false);
        kk4Var2.c.b(this.Q0, false);
    }

    public final void Q(boolean z) {
        xe9 xe9Var;
        xe9 xe9Var2;
        xe9 xe9Var3;
        jl3 jl3Var;
        if (this.B0 != z) {
            am3 am3Var = this.M0;
            if (z) {
                if (am3Var.getActionBar().C()) {
                    return;
                }
                if (!am3Var.getActionBar().d("search_view_pager")) {
                    this.I0 = am3Var.getActionBar().u("search_view_pager");
                    byte b = 22;
                    if (am3Var.X) {
                        ImageView imageView = new ImageView(getContext());
                        this.z0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.z0.setImageDrawable(new oe0(true));
                        hxb.s(this.z0, jwb.y8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.z0;
                        int i = jwb.z8;
                        hxb.R(imageView2, jwb.f0(jwb.x0(null, i, false), 1, -1), null, hxb.M(i), null);
                        this.z0.setOnClickListener(new mt8(this, b));
                        this.I0.addView(this.z0, b1f.p(54, 54, 0.0f, 16));
                    }
                    z4a z4aVar = new z4a(this.I0.getContext());
                    this.A0 = z4aVar;
                    z4aVar.setTextSize(18);
                    this.A0.setTypeface(am.o());
                    z4a z4aVar2 = this.A0;
                    int i2 = jwb.y8;
                    xw9 xw9Var = new xw9((byte) 22);
                    xw9 xw9Var2 = new xw9((byte) 23);
                    int P = hxb.P(i2, -1, 0, 0.0f, null);
                    xw9Var2.c(P, z4aVar2);
                    bxb w = hxb.w(101, z4aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = xw9Var;
                    w.o = xw9Var2;
                    w.m = false;
                    w.g = P;
                    this.I0.addView(this.A0, b1f.m(1.0f, 0, -1, am3Var.X ? 18 : 72, 0, 0));
                    this.A0.setOnTouchListener(new y52((byte) 19));
                    t7 g = this.I0.g(203, R.drawable.avd_speed, am.M(54.0f), jh6.M0(2131754796, null));
                    this.E0 = g;
                    if (g.getIconView() != null) {
                        hxb.s(this.E0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.F0 = this.I0.g(ru7.d3, R.drawable.msg_message, am.M(54.0f), jh6.M0(2131754873, null));
                    this.G0 = this.I0.g(ru7.e3, R.drawable.msg_forward, am.M(54.0f), jh6.M0(2131750541, null));
                    this.H0 = this.I0.g(ru7.f3, R.drawable.msg_delete, am.M(54.0f), jh6.M0(2131751557, null));
                }
            }
            if (this.A0 != null) {
                v4a v4aVar = this.e0;
                ((ViewGroup.MarginLayoutParams) this.A0.getLayoutParams()).leftMargin = am.M((am3Var.X ? 18 : 72) + (v4aVar != null && (jl3Var = v4aVar.V) != null && (jl3Var.a() > 0L ? 1 : (jl3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                z4a z4aVar3 = this.A0;
                z4aVar3.setLayoutParams(z4aVar3.getLayoutParams());
            }
            if (am3Var.getActionBar().getBackButton() != null && (am3Var.getActionBar().getBackButton().getDrawable() instanceof o77)) {
                oe0 oe0Var = new oe0(false);
                am3Var.getActionBar().setBackButtonDrawable(oe0Var);
                oe0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                am.w1(am3Var.getParentActivity().getCurrentFocus());
                am3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                this.E0.setVisibility(N() ? 0 : 8);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            am3Var.getActionBar().B();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof kk4) && (xe9Var3 = ((kk4) getChildAt(i3)).d) != null) {
                    xe9Var3.f();
                }
                if (getChildAt(i3) instanceof p3a) {
                    ((p3a) getChildAt(i3)).d(true);
                }
            }
            kk4 kk4Var = this.P0;
            if (kk4Var != null && (xe9Var2 = kk4Var.d) != null) {
                xe9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof kk4) && (xe9Var = ((kk4) view).d) != null) {
                    xe9Var.f();
                }
            }
        }
    }

    public final void R() {
        this.W.l();
        l(false);
        sqc sqcVar = this.N;
        if (sqcVar != null) {
            sqcVar.b();
        }
    }

    @Override // jk4
    public final boolean U() {
        return this.B0;
    }

    @Override // ko5
    public final void a(anb anbVar, RectF rectF) {
        anbVar.b = true;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.i3;
        x4a x4aVar = this.m0;
        if (i == i3) {
            this.j0.e(li7.s1(this.K0).L0(0L) != null, true);
            x4aVar.X();
            x4aVar.O(true);
            return;
        }
        if (i == ru7.A1 || i == ru7.r) {
            x4aVar.X();
            x4aVar.O(true);
        } else {
            if (i == ru7.X0) {
                this.r0.O(true);
                return;
            }
            if (i == ru7.C5) {
                Object obj = objArr[0];
                t4a t4aVar = this.y0;
                if (obj == t4aVar.T) {
                    t4aVar.O(true);
                }
            }
        }
    }

    @Override // jk4
    public final boolean e(ck4 ck4Var) {
        return this.C0.containsKey(ck4Var);
    }

    @Override // ko5
    public final void f(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                ye9 ye9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        ye9Var = this.b0;
                    } else if (view == this.i0) {
                        ye9Var = this.l0;
                    } else if (view == this.n0) {
                        ye9Var = this.q0;
                    } else if (view == this.u0) {
                        ye9Var = this.x0;
                    } else {
                        p3a p3aVar = this.J0;
                        if (view == p3aVar) {
                            ye9Var = p3aVar.b;
                        } else {
                            dr8 dr8Var = this.s0;
                            if (view == dr8Var) {
                                ye9Var = dr8Var.c;
                            } else if (view instanceof kk4) {
                                ye9Var = ((kk4) view).b;
                            }
                        }
                    }
                }
                if (ye9Var != null) {
                    em0.a(ye9Var, canvas, rectF, ye9Var, this);
                }
                if (view == frameLayout) {
                    kk4 kk4Var = this.P0;
                    if (kk4Var.getVisibility() == 0) {
                        bv bvVar = kk4Var.b;
                        em0.a(bvVar, canvas, rectF, bvVar, this);
                    }
                }
            }
        }
    }

    public s6 getActionMode() {
        return this.I0;
    }

    public ArrayList<bl4> getCurrentSearchFilters() {
        return this.D0;
    }

    public p3a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.T0;
    }

    @Override // crc
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.E0;
    }

    public brc getTabsView() {
        return this.N;
    }

    @Override // jk4
    public final void j() {
        Q(true);
    }

    @Override // crc
    public final void o() {
        this.M0.E3();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k7d k7dVar = this.Y0;
        if (k7dVar != null) {
            k7dVar.a();
            this.Y0 = null;
        }
        k7d k7dVar2 = new k7d(ru7.f(this.K0), this);
        k7dVar2.b(ru7.i3);
        k7dVar2.b(ru7.A1);
        k7dVar2.b(ru7.r);
        k7dVar2.b(ru7.X0);
        k7dVar2.b(ru7.C5);
        this.Y0 = k7dVar2;
        this.h0 = true;
        x4a x4aVar = this.m0;
        if (x4aVar != null) {
            x4aVar.O(false);
        }
        q4a q4aVar = this.r0;
        if (q4aVar != null) {
            q4aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        k7d k7dVar = this.Y0;
        if (k7dVar != null) {
            k7dVar.a();
            this.Y0 = null;
        }
    }

    @Override // crc
    public final void q(View view, View view2, int i, int i2) {
        v4a v4aVar = this.e0;
        kk4 kk4Var = this.P0;
        if (i == 0) {
            if (kk4Var.getVisibility() == 0) {
                kk4Var.i(this.O0, false);
                v4aVar.B0 = null;
            } else {
                kk4Var.i(null, false);
                ak4 ak4Var = this.O0;
                v4aVar.B0 = ak4Var;
                if (ak4Var != null) {
                    ((gj3) ak4Var).i(false, null, v4aVar.z0, v4aVar.A0);
                }
            }
        } else if (view instanceof kk4) {
            ((kk4) view).i(this.O0, i2 == 0 && kk4Var.getVisibility() != 0);
        }
        if (view2 instanceof kk4) {
            ((kk4) view2).i(null, false);
        } else {
            v4aVar.B0 = null;
            kk4Var.i(null, false);
        }
    }

    @Override // jk4
    public final void r(ca7 ca7Var, View view, int i) {
        boolean z;
        ck4 ck4Var = new ck4(ca7Var.f1(), ca7.B0(ca7Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(ck4Var)) {
            hashMap.remove(ck4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(ck4Var, ca7Var);
        }
        if (hashMap.size() == 0) {
            Q(false);
        } else {
            this.A0.a(hashMap.size(), true);
            t7 t7Var = this.F0;
            if (t7Var != null) {
                t7Var.setVisibility(hashMap.size() == 1 ? 0 : 8);
            }
            if (this.E0 != null) {
                boolean N = N();
                int i2 = N ? 0 : 8;
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    hxb.x(this, animatedVectorDrawable, jwb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (N) {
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
                    } else if (!((ca7) hashMap.get((ck4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.H0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof wma) {
            ((wma) view).b(hashMap.containsKey(ck4Var), true);
            return;
        }
        if (view instanceof ira) {
            ((ira) view).b(i, hashMap.containsKey(ck4Var), true);
            return;
        }
        if (view instanceof zma) {
            ((zma) view).f(hashMap.containsKey(ck4Var), true);
            return;
        }
        if (view instanceof rma) {
            ((rma) view).e(hashMap.containsKey(ck4Var), true);
        } else if (view instanceof zy2) {
            ((zy2) view).c(hashMap.containsKey(ck4Var), true);
        } else if (view instanceof xh3) {
            ((xh3) view).c0(hashMap.containsKey(ck4Var), true);
        }
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        this.Z0 = tm0Var;
    }

    public void setFilteredSearchViewDelegate(ak4 ak4Var) {
        this.O0 = ak4Var;
    }

    public void setKeyboardHeight(int i) {
        this.Q0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof kk4) {
                ((kk4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof p3a) {
                ((p3a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override // crc
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        sqc sqcVar = this.N;
        if (sqcVar != null) {
            sqcVar.h(1.0f, i);
        }
        invalidate();
    }
}
