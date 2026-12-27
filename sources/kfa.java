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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class kfa extends fpe implements np4, a38, av5 {
    public final oo9 A0;
    public final bfa B0;
    public ImageView C0;
    public hfa D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public t7 H0;
    public t7 I0;
    public t7 J0;
    public t7 K0;
    public s6 L0;
    public yda M0;
    public final int N0;
    public boolean O0;
    public final zp3 P0;
    public String Q0;
    public ep4 R0;
    public final op4 S0;
    public int T0;
    public boolean U0;
    public final hk3 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public t5f b1;
    public final wp0 c0;
    public go0 c1;
    public final FrameLayout d0;
    public final tda e0;
    public final xea f0;
    public final lh3 g0;
    public final dfa h0;
    public final xh6 i0;
    public final tn9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final xea m0;
    public final xh6 n0;
    public final oo9 o0;
    public final ffa p0;
    public final FrameLayout q0;
    public final xea r0;
    public final xh6 s0;
    public final oo9 t0;
    public final yea u0;
    public final k09 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final xea y0;
    public final xh6 z0;

    public kfa(Activity activity, zp3 zp3Var, int i, int i2, int i3, long j, hk3 hk3Var) {
        super(activity, null);
        byte b = 0;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i4 = mfe.w0;
        this.N0 = i4;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = zp3Var;
        this.V0 = hk3Var;
        lh3 lh3Var = new lh3();
        this.g0 = lh3Var;
        lh3Var.c = (short) 150;
        lh3Var.e = (short) 350;
        lh3Var.f = (short) 0;
        lh3Var.g = (short) 0;
        lh3Var.d = (short) 0;
        lh3Var.i = new OvershootInterpolator(1.1f);
        lh3Var.o = d93.h;
        gp3 gp3Var = (gp3) this;
        this.h0 = new dfa(gp3Var, activity, zp3Var, i, i2, lh3Var, zp3Var.J, zp3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList v3 = zp3Var.v3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < v3.size(); i5 = kuf.f(i5, 1, ((TLRPC.Dialog) v3.get(i5)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        byte b3 = 2;
        tda tdaVar = new tda(b3, activity, gp3Var);
        this.e0 = tdaVar;
        tdaVar.setItemAnimator(this.g0);
        tdaVar.setPivotY(0.0f);
        tdaVar.setClipToPadding(false);
        tdaVar.setAdapter(this.h0);
        tdaVar.setVerticalScrollBarEnabled(true);
        tdaVar.setInstantClick(true);
        tdaVar.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        xh6 xh6Var = new xh6(1, false);
        this.i0 = xh6Var;
        tdaVar.setLayoutManager(xh6Var);
        tdaVar.a2 = true;
        tdaVar.b2 = false;
        tdaVar.setOnScrollListener(new zea(gp3Var, zp3Var, b3));
        byte b4 = 21;
        tdaVar.J0(new ay9(gp3Var, b4));
        op4 op4Var = new op4(this.P0);
        this.S0 = op4Var;
        cw cwVar = op4Var.b;
        cwVar.setClipToPadding(false);
        cwVar.l(new cfa(gp3Var, b2));
        cwVar.J0(new ay9(gp3Var, b4));
        op4Var.setUiCallback(this);
        op4Var.setVisibility(8);
        op4Var.setChatPreviewDelegate(hk3Var);
        it4 it4Var = new it4(activity, null);
        it4Var.setViewType(1);
        xea xeaVar = new xea(gp3Var, activity, it4Var, b3);
        this.f0 = xeaVar;
        xeaVar.d.setText(qo6.M0(2131747736, null));
        xeaVar.e.setVisibility(8);
        xeaVar.setVisibility(8);
        xeaVar.addView(it4Var, 0);
        xeaVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(xeaVar);
        frameLayout.addView(tdaVar);
        frameLayout.addView(op4Var);
        tdaVar.setEmptyView(xeaVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        efa efaVar = new efa(gp3Var);
        efaVar.m = false;
        efaVar.C = false;
        d93 d93Var = d93.h;
        efaVar.o(d93Var);
        efaVar.n(350L);
        oo9 oo9Var = new oo9(activity, null);
        this.o0 = oo9Var;
        oo9Var.setItemAnimator(efaVar);
        oo9Var.setPivotY(0.0f);
        oo9Var.setVerticalScrollBarEnabled(true);
        oo9Var.setInstantClick(true);
        oo9Var.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        xh6 xh6Var2 = new xh6(1, false);
        this.n0 = xh6Var2;
        oo9Var.setLayoutManager(xh6Var2);
        oo9Var.a2 = true;
        oo9Var.b2 = false;
        oo9Var.setClipToPadding(false);
        it4 it4Var2 = new it4(activity, null);
        it4Var2.setViewType(1);
        xea xeaVar2 = new xea(gp3Var, activity, it4Var2, (byte) 3);
        this.m0 = xeaVar2;
        xeaVar2.d.setText(qo6.M0(2131747736, null));
        xeaVar2.e.setVisibility(8);
        xeaVar2.setVisibility(8);
        xeaVar2.addView(it4Var2, 0);
        xeaVar2.e(true, false);
        frameLayout2.addView(xeaVar2);
        frameLayout2.addView(oo9Var);
        oo9Var.setEmptyView(xeaVar2);
        ffa ffaVar = new ffa(gp3Var, oo9Var, activity, this.N0, i3, zp3Var);
        this.p0 = ffaVar;
        oo9Var.setAdapter(ffaVar);
        oo9Var.setOnScrollListener(new zea(gp3Var, zp3Var, (byte) 3));
        oo9Var.J0(new ay9(gp3Var, (byte) 21));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        wea weaVar = new wea(gp3Var);
        weaVar.m = false;
        weaVar.C = false;
        weaVar.o(d93Var);
        weaVar.n(350L);
        oo9 oo9Var2 = new oo9(activity, null);
        this.t0 = oo9Var2;
        oo9Var2.setItemAnimator(weaVar);
        oo9Var2.setPivotY(0.0f);
        oo9Var2.setClipToPadding(false);
        oo9Var2.setVerticalScrollBarEnabled(true);
        oo9Var2.setInstantClick(true);
        oo9Var2.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        xh6 xh6Var3 = new xh6(1, false);
        this.s0 = xh6Var3;
        oo9Var2.setLayoutManager(xh6Var3);
        oo9Var2.a2 = true;
        oo9Var2.b2 = false;
        it4 it4Var3 = new it4(activity, null);
        it4Var3.setViewType(1);
        xea xeaVar3 = new xea(gp3Var, activity, it4Var3, b);
        this.r0 = xeaVar3;
        xeaVar3.d.setText(qo6.M0(2131747736, null));
        xeaVar3.e.setVisibility(8);
        xeaVar3.setVisibility(8);
        xeaVar3.addView(it4Var3, 0);
        xeaVar3.e(true, false);
        frameLayout3.addView(xeaVar3);
        frameLayout3.addView(oo9Var2);
        oo9Var2.setEmptyView(xeaVar3);
        yea yeaVar = new yea(gp3Var, oo9Var2, activity, this.N0, i3);
        this.u0 = yeaVar;
        oo9Var2.setAdapter(yeaVar);
        oo9Var2.setOnScrollListener(new zea(gp3Var, zp3Var, b));
        oo9Var2.J0(new ay9(gp3Var, (byte) 21));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        afa afaVar = new afa(gp3Var);
        afaVar.m = false;
        afaVar.C = false;
        afaVar.o(d93Var);
        afaVar.n(350L);
        oo9 oo9Var3 = new oo9(activity, null);
        this.A0 = oo9Var3;
        oo9Var3.setItemAnimator(afaVar);
        oo9Var3.setPivotY(0.0f);
        byte b5 = 1;
        oo9Var3.setVerticalScrollBarEnabled(true);
        oo9Var3.setInstantClick(true);
        oo9Var3.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        xh6 xh6Var4 = new xh6(1, false);
        this.z0 = xh6Var4;
        oo9Var3.setLayoutManager(xh6Var4);
        oo9Var3.a2 = true;
        oo9Var3.b2 = false;
        oo9Var3.setClipToPadding(false);
        it4 it4Var4 = new it4(activity, null);
        it4Var4.setViewType(1);
        xea xeaVar4 = new xea(gp3Var, activity, it4Var4, b5);
        this.y0 = xeaVar4;
        xeaVar4.d.setText(qo6.M0(2131747736, null));
        xeaVar4.e.setVisibility(8);
        xeaVar4.setVisibility(8);
        xeaVar4.addView(it4Var4, 0);
        xeaVar4.e(true, false);
        frameLayout4.addView(xeaVar4);
        frameLayout4.addView(oo9Var3);
        oo9Var3.setEmptyView(xeaVar4);
        bfa bfaVar = new bfa(gp3Var, oo9Var3, activity, this.N0);
        this.B0 = bfaVar;
        oo9Var3.setAdapter(bfaVar);
        oo9Var3.setOnScrollListener(new zea(gp3Var, zp3Var, b5));
        oo9Var3.J0(new ay9(gp3Var, (byte) 21));
        this.j0 = new tn9(tdaVar, true);
        k09 k09Var = new k09(activity, zp3Var);
        this.v0 = k09Var;
        cee ceeVar = k09Var.c;
        ceeVar.setClipToPadding(false);
        ceeVar.l(new cfa(gp3Var, b));
        ceeVar.J0(new ay9(gp3Var, (byte) 21));
        wp0 wp0Var = new wp0(gp3Var);
        this.c0 = wp0Var;
        setAdapter(wp0Var);
    }

    public static rx1 M(int i, vh7 vh7Var) {
        Bundle bundle = new Bundle();
        long E0 = vh7.E0(vh7Var.k);
        if (dm3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (dm3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat O0 = kq7.w1(k5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", vh7Var.i1());
        return new rx1(bundle);
    }

    public static void Q(FrameLayout frameLayout, oo9 oo9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            oo9Var.y1(0, i, 0, i2);
        } else {
            oo9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) oo9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            voe voeVar = this.Q;
            if (voeVar != null && voeVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            dfa dfaVar = this.h0;
            if (dfaVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((eq4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                dfaVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            wp0 wp0Var = this.c0;
            ArrayList arrayList = (ArrayList) wp0Var.b;
            ArrayList arrayList2 = (ArrayList) wp0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((jfa) arrayList2.get(i2)).a == 3 && ((jfa) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.N0;
        if (!mfe.h(i).p() && !kq7.w1(i).T3()) {
            for (vh7 vh7Var : this.F0.values()) {
                if (vh7Var.I0() != null && vh7Var.I0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        xea xeaVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        xea xeaVar2 = this.f0;
        if (isEmpty) {
            xeaVar2.e.setVisibility(8);
        } else {
            xeaVar2.e.setVisibility(0);
            xeaVar2.e.setText(qo6.a0(null, null, 2131747734, str));
        }
        dfa dfaVar = this.h0;
        ip3 ip3Var = dfaVar.Y;
        long a = ip3Var != null ? ip3Var.a() : 0L;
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
            eq4 eq4Var = (eq4) arrayList.get(i2);
            byte b = eq4Var.d;
            if (b == 4) {
                TLObject tLObject = eq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !yg2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) eq4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                cq4 cq4Var = eq4Var.g;
                long j5 = cq4Var.b;
                j4 = cq4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        bfa bfaVar = this.B0;
        bfaVar.getClass();
        if (gr5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            kq7.w1(this.N0).N0(0L);
            ffa ffaVar = this.p0;
            oo9 oo9Var = ffaVar.d;
            ArrayList arrayList2 = ffaVar.W;
            ArrayList arrayList3 = ffaVar.X;
            ArrayList arrayList4 = ffaVar.Y;
            bg3 bg3Var = ffaVar.i0;
            ffaVar.X();
            if (!TextUtils.equals(str, ffaVar.h0)) {
                ffaVar.h0 = str;
                an.r(bg3Var);
                boolean isEmpty2 = TextUtils.isEmpty(ffaVar.h0);
                ArrayList arrayList5 = ffaVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    ffaVar.O(true);
                    ffaVar.g0++;
                    z5 = false;
                    ffaVar.c0 = false;
                    ffaVar.d0 = false;
                    ffaVar.e0 = false;
                    ffaVar.f0 = 0;
                    if (oo9Var != null) {
                        oo9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    an.i3(bg3Var, 1000L);
                    ffaVar.c0 = true;
                    ffaVar.d0 = true;
                    ffaVar.O(true);
                    if (oo9Var != null) {
                        z5 = false;
                        oo9Var.B0(0);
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
            yea yeaVar = this.u0;
            oo9 oo9Var2 = yeaVar.d;
            nq3 nq3Var = yeaVar.l0;
            if (TextUtils.equals(str, yeaVar.k0)) {
                z4 = false;
            } else {
                yeaVar.k0 = str;
                an.r(nq3Var);
                boolean isEmpty3 = TextUtils.isEmpty(yeaVar.k0);
                ArrayList arrayList6 = yeaVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    yeaVar.O(true);
                    yeaVar.j0++;
                    z4 = false;
                    yeaVar.f0 = false;
                    yeaVar.g0 = false;
                    yeaVar.h0 = false;
                    yeaVar.i0 = 0;
                    if (oo9Var2 != null) {
                        oo9Var2.B0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    an.i3(nq3Var, 1000L);
                    yeaVar.f0 = true;
                    yeaVar.g0 = true;
                    yeaVar.O(true);
                    if (oo9Var2 != null) {
                        oo9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z4);
            if (TextUtils.isEmpty(str)) {
                yeaVar.W();
                return;
            }
            return;
        }
        k09 k09Var = this.v0;
        if (view == k09Var) {
            cee ceeVar = k09Var.c;
            ArrayList arrayList7 = k09Var.n;
            if (TextUtils.equals(k09Var.x, str)) {
                return;
            }
            if (k09Var.O >= 0) {
                ConnectionsManager.getInstance(k09Var.b).cancelRequest(k09Var.O, true);
                k09Var.O = -1;
            }
            k09Var.w = false;
            k09Var.L.setLoading(false);
            k09Var.x = str;
            if (TextUtils.isEmpty(str)) {
                k09Var.r = 0;
                z3 = true;
                k09Var.P++;
                k09Var.s = false;
                arrayList7.clear();
                k09Var.a(false);
            } else {
                z3 = true;
                k09Var.b(str);
                k09Var.r = 0;
                k09Var.P++;
                k09Var.s = false;
                arrayList7.clear();
            }
            k09Var.d();
            ceeVar.B0(0);
            ceeVar.j3.O(z3);
            return;
        }
        if (view == this.x0) {
            if (gr5.Y(str, null) != null) {
                if (z) {
                    this.z0.g1(0, 0);
                }
                bfaVar.Z(str);
                this.y0.b(this.T0, false);
                return;
            }
            return;
        }
        if (view != this.d0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof op4) {
                op4 op4Var = (op4) view;
                op4Var.setUseFromUserAsAvatar(a != 0);
                op4Var.c.b(this.T0, false);
                op4Var.h(j2, this.Y0, j6, j7, gq4.n3[((jfa) ((ArrayList) this.c0.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof yda) {
                yda ydaVar = (yda) view;
                ydaVar.a.b(this.T0, false);
                ydaVar.O = str;
                ydaVar.d(false);
                return;
            }
            return;
        }
        op4 op4Var2 = this.S0;
        if (!(j2 == 0 && this.Y0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            op4Var2.setTag(1);
            op4Var2.i(this.R0, false);
            op4Var2.animate().setListener(null).cancel();
            if (z) {
                op4Var2.setVisibility(0);
                op4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (op4Var2.getVisibility() != 0) {
                    op4Var2.setVisibility(0);
                    op4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                op4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            xeaVar = xeaVar2;
            this.S0.h(j2, this.Y0, j3, j4, null, i3, str, z2);
            xeaVar.setVisibility(8);
        } else {
            this.O0 = false;
            dfaVar.T(i3, str);
            dfaVar.E0 = this.R0;
            op4Var2.animate().setListener(null).cancel();
            op4Var2.i(null, false);
            if (z) {
                xeaVar2.e(!(dfaVar.H0 > 0), false);
                xeaVar2.e(dfaVar.H0 > 0, false);
            } else if (!dfaVar.M()) {
                xeaVar2.e(dfaVar.H0 > 0, true);
            }
            if (z) {
                op4Var2.setVisibility(8);
            } else if (op4Var2.getVisibility() != 8) {
                op4Var2.animate().alpha(0.0f).setListener(new e59((Object) this, (byte) 15)).setDuration(150L).start();
            }
            op4Var2.setTag(null);
            xeaVar = xeaVar2;
        }
        xeaVar.b(this.T0, false);
        op4Var2.c.b(this.T0, false);
    }

    public final void R(boolean z) {
        no9 no9Var;
        no9 no9Var2;
        no9 no9Var3;
        ip3 ip3Var;
        if (this.E0 != z) {
            zp3 zp3Var = this.P0;
            if (z) {
                if (zp3Var.getActionBar().D()) {
                    return;
                }
                if (!zp3Var.getActionBar().e("search_view_pager")) {
                    this.L0 = zp3Var.getActionBar().v("search_view_pager");
                    if (zp3Var.a0) {
                        ImageView imageView = new ImageView(getContext());
                        this.C0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.C0.setImageDrawable(new yf0(true));
                        qsd.s(this.C0, ord.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.C0;
                        int i = ord.t8;
                        qsd.R(imageView2, ord.d0(ord.v0(null, i, false), 1, -1), null, qsd.M(i), null);
                        this.C0.setOnClickListener(new pz8(this, (byte) 24));
                        this.L0.addView(this.C0, tzg.p(54, 54, 0.0f, 16));
                    }
                    hfa hfaVar = new hfa(this.L0.getContext());
                    this.D0 = hfaVar;
                    hfaVar.setTextSize(18);
                    this.D0.setTypeface(an.o());
                    hfa hfaVar2 = this.D0;
                    int i2 = ord.s8;
                    jv9 jv9Var = new jv9((byte) 28);
                    jv9 jv9Var2 = new jv9((byte) 29);
                    int P = qsd.P(i2, -1, 0, 0.0f, null);
                    jv9Var2.d(P, hfaVar2);
                    ksd w = qsd.w(101, hfaVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = jv9Var;
                    w.o = jv9Var2;
                    w.m = false;
                    w.g = P;
                    this.L0.addView(this.D0, tzg.m(1.0f, 0, -1, zp3Var.a0 ? 18 : 72, 0, 0));
                    this.D0.setOnTouchListener(new q72((byte) 19));
                    t7 g = this.L0.g(203, R.drawable.avd_speed, an.M(54.0f), qo6.M0(2131754796, null));
                    this.H0 = g;
                    if (g.getIconView() != null) {
                        qsd.s(this.H0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.I0 = this.L0.g(e38.d3, R.drawable.msg_message, an.M(54.0f), qo6.M0(2131754873, null));
                    this.J0 = this.L0.g(e38.e3, R.drawable.msg_forward, an.M(54.0f), qo6.M0(2131750505, null));
                    this.K0 = this.L0.g(e38.f3, R.drawable.msg_delete, an.M(54.0f), qo6.M0(2131751521, null));
                }
            }
            if (this.D0 != null) {
                dfa dfaVar = this.h0;
                ((ViewGroup.MarginLayoutParams) this.D0.getLayoutParams()).leftMargin = an.M((zp3Var.a0 ? 18 : 72) + (dfaVar != null && (ip3Var = dfaVar.Y) != null && (ip3Var.a() > 0L ? 1 : (ip3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                hfa hfaVar3 = this.D0;
                hfaVar3.setLayoutParams(hfaVar3.getLayoutParams());
            }
            if (zp3Var.getActionBar().getBackButton() != null && (zp3Var.getActionBar().getBackButton().getDrawable() instanceof jf7)) {
                yf0 yf0Var = new yf0(false);
                zp3Var.getActionBar().setBackButtonDrawable(yf0Var);
                yf0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                an.x1(zp3Var.getParentActivity().getCurrentFocus());
                zp3Var.getActionBar().W(null, null);
                this.D0.a(hashMap.size(), false);
                this.H0.setVisibility(O() ? 0 : 8);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            zp3Var.getActionBar().C();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof op4) && (no9Var3 = ((op4) getChildAt(i3)).d) != null) {
                    no9Var3.f();
                }
                if (getChildAt(i3) instanceof yda) {
                    ((yda) getChildAt(i3)).d(true);
                }
            }
            op4 op4Var = this.S0;
            if (op4Var != null && (no9Var2 = op4Var.d) != null) {
                no9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof op4) && (no9Var = ((op4) view).d) != null) {
                    no9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        m(false);
        voe voeVar = this.Q;
        if (voeVar != null) {
            voeVar.b();
        }
    }

    @Override // av5
    public final void a(tyb tybVar, RectF rectF) {
        tybVar.b = true;
    }

    @Override // np4
    public final boolean b(gp4 gp4Var) {
        return this.F0.containsKey(gp4Var);
    }

    @Override // np4
    public final void c() {
        R(true);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.l3;
        ffa ffaVar = this.p0;
        if (i == i3) {
            this.m0.e(kq7.w1(this.N0).N0(0L) != null, true);
            ffaVar.X();
            ffaVar.O(true);
            return;
        }
        if (i == e38.A1 || i == e38.r) {
            ffaVar.X();
            ffaVar.O(true);
        } else {
            if (i == e38.X0) {
                this.u0.O(true);
                return;
            }
            if (i == e38.G5) {
                Object obj = objArr[0];
                bfa bfaVar = this.B0;
                if (obj == bfaVar.W) {
                    bfaVar.O(true);
                }
            }
        }
    }

    @Override // av5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                oo9 oo9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        oo9Var = this.e0;
                    } else if (view == this.l0) {
                        oo9Var = this.o0;
                    } else if (view == this.q0) {
                        oo9Var = this.t0;
                    } else if (view == this.x0) {
                        oo9Var = this.A0;
                    } else {
                        yda ydaVar = this.M0;
                        if (view == ydaVar) {
                            oo9Var = ydaVar.b;
                        } else {
                            k09 k09Var = this.v0;
                            if (view == k09Var) {
                                oo9Var = k09Var.c;
                            } else if (view instanceof op4) {
                                oo9Var = ((op4) view).b;
                            }
                        }
                    }
                }
                if (oo9Var != null) {
                    rn0.a(oo9Var, canvas, rectF, oo9Var, this);
                }
                if (view == frameLayout) {
                    op4 op4Var = this.S0;
                    if (op4Var.getVisibility() == 0) {
                        cw cwVar = op4Var.b;
                        rn0.a(cwVar, canvas, rectF, cwVar, this);
                    }
                }
            }
        }
    }

    public s6 getActionMode() {
        return this.L0;
    }

    public ArrayList<eq4> getCurrentSearchFilters() {
        return this.G0;
    }

    public yda getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override // fpe
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.H0;
    }

    public epe getTabsView() {
        return this.Q;
    }

    @Override // np4
    public final void l(vh7 vh7Var, View view, int i) {
        boolean z;
        gp4 gp4Var = new gp4(vh7Var.i1(), vh7.E0(vh7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(gp4Var)) {
            hashMap.remove(gp4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(gp4Var, vh7Var);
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
                    qsd.x(this, animatedVectorDrawable, ord.s8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((vh7) hashMap.get((gp4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.K0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof rxa) {
            ((rxa) view).b(hashMap.containsKey(gp4Var), true);
            return;
        }
        if (view instanceof w1b) {
            ((w1b) view).b(i, hashMap.containsKey(gp4Var), true);
            return;
        }
        if (view instanceof uxa) {
            ((uxa) view).f(hashMap.containsKey(gp4Var), true);
            return;
        }
        if (view instanceof nxa) {
            ((nxa) view).e(hashMap.containsKey(gp4Var), true);
        } else if (view instanceof l13) {
            ((l13) view).c(hashMap.containsKey(gp4Var), true);
        } else if (view instanceof vl3) {
            ((vl3) view).a0(hashMap.containsKey(gp4Var), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t5f t5fVar = this.b1;
        if (t5fVar != null) {
            t5fVar.a();
            this.b1 = null;
        }
        t5f t5fVar2 = new t5f(e38.f(this.N0), this);
        t5fVar2.b(e38.l3);
        t5fVar2.b(e38.A1);
        t5fVar2.b(e38.r);
        t5fVar2.b(e38.X0);
        t5fVar2.b(e38.G5);
        this.b1 = t5fVar2;
        this.k0 = true;
        ffa ffaVar = this.p0;
        if (ffaVar != null) {
            ffaVar.O(false);
        }
        yea yeaVar = this.u0;
        if (yeaVar != null) {
            yeaVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        t5f t5fVar = this.b1;
        if (t5fVar != null) {
            t5fVar.a();
            this.b1 = null;
        }
    }

    @Override // np4
    public final void p(vh7 vh7Var) {
        this.P0.presentFragment(M(this.N0, vh7Var));
        R(false);
    }

    @Override // fpe
    public final void q() {
        this.P0.L3();
    }

    @Override // fpe
    public final void s(View view, View view2, int i, int i2) {
        dfa dfaVar = this.h0;
        op4 op4Var = this.S0;
        if (i == 0) {
            if (op4Var.getVisibility() == 0) {
                op4Var.i(this.R0, false);
                dfaVar.E0 = null;
            } else {
                op4Var.i(null, false);
                ep4 ep4Var = this.R0;
                dfaVar.E0 = ep4Var;
                if (ep4Var != null) {
                    ((fn3) ep4Var).i(false, null, dfaVar.C0, dfaVar.D0);
                }
            }
        } else if (view instanceof op4) {
            ((op4) view).i(this.R0, i2 == 0 && op4Var.getVisibility() != 0);
        }
        if (view2 instanceof op4) {
            ((op4) view2).i(null, false);
        } else {
            dfaVar.E0 = null;
            op4Var.i(null, false);
        }
    }

    public void setBlurredBackgroundDrawableFactory(go0 go0Var) {
        this.c1 = go0Var;
    }

    public void setFilteredSearchViewDelegate(ep4 ep4Var) {
        this.R0 = ep4Var;
    }

    public void setKeyboardHeight(int i) {
        this.T0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof op4) {
                ((op4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof yda) {
                ((yda) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.l0) {
                this.m0.b(i, z);
            }
        }
    }

    @Override // fpe
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        voe voeVar = this.Q;
        if (voeVar != null) {
            voeVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // np4
    public final boolean z() {
        return this.E0;
    }
}
