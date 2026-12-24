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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class sfa extends z5d implements wp4, f38, jv5 {
    public final uo9 A0;
    public final jfa B0;
    public ImageView C0;
    public pfa D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public t7 H0;
    public t7 I0;
    public t7 J0;
    public t7 K0;
    public s6 L0;
    public gea M0;
    public final int N0;
    public boolean O0;
    public final gq3 P0;
    public String Q0;
    public mp4 R0;
    public final xp4 S0;
    public int T0;
    public boolean U0;
    public final ew6 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public qra b1;
    public final aq0 c0;
    public ko0 c1;
    public final FrameLayout d0;
    public final bea e0;
    public final ffa f0;
    public final th3 g0;
    public final lfa h0;
    public final di6 i0;
    public final zn9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final ffa m0;
    public final di6 n0;
    public final uo9 o0;
    public final nfa p0;
    public final FrameLayout q0;
    public final ffa r0;
    public final di6 s0;
    public final uo9 t0;
    public final gfa u0;
    public final n09 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final ffa y0;
    public final di6 z0;

    public sfa(Activity activity, gq3 gq3Var, int i, int i2, int i3, long j, ew6 ew6Var) {
        super(activity, null);
        byte b = 0;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i4 = hwc.w0;
        this.N0 = i4;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = gq3Var;
        this.V0 = ew6Var;
        th3 th3Var = new th3();
        this.g0 = th3Var;
        th3Var.c = (short) 150;
        th3Var.e = (short) 350;
        th3Var.f = (short) 0;
        th3Var.g = (short) 0;
        th3Var.d = (short) 0;
        th3Var.i = new OvershootInterpolator(1.1f);
        th3Var.o = m93.h;
        np3 np3Var = (np3) this;
        this.h0 = new lfa(np3Var, activity, gq3Var, i, i2, th3Var, gq3Var.J, gq3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList v3 = gq3Var.v3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < v3.size(); i5 = ide.f(i5, 1, ((TLRPC.Dialog) v3.get(i5)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        byte b3 = 2;
        bea beaVar = new bea(b3, activity, np3Var);
        this.e0 = beaVar;
        beaVar.setItemAnimator(this.g0);
        beaVar.setPivotY(0.0f);
        beaVar.setClipToPadding(false);
        beaVar.setAdapter(this.h0);
        beaVar.setVerticalScrollBarEnabled(true);
        beaVar.setInstantClick(true);
        beaVar.setVerticalScrollbarPosition(xo6.a0 ? 1 : 2);
        di6 di6Var = new di6(1, false);
        this.i0 = di6Var;
        beaVar.setLayoutManager(di6Var);
        beaVar.a2 = true;
        beaVar.b2 = false;
        beaVar.setOnScrollListener(new hfa(np3Var, gq3Var, b3));
        byte b4 = 21;
        beaVar.J0(new hy9(np3Var, b4));
        xp4 xp4Var = new xp4(this.P0);
        this.S0 = xp4Var;
        ew ewVar = xp4Var.b;
        ewVar.setClipToPadding(false);
        ewVar.l(new kfa(np3Var, b2));
        ewVar.J0(new hy9(np3Var, b4));
        xp4Var.setUiCallback(this);
        xp4Var.setVisibility(8);
        xp4Var.setChatPreviewDelegate(ew6Var);
        pt4 pt4Var = new pt4(activity, null);
        pt4Var.setViewType(1);
        ffa ffaVar = new ffa(np3Var, activity, pt4Var, b3);
        this.f0 = ffaVar;
        ffaVar.d.setText(xo6.M0(2131747733, null));
        ffaVar.e.setVisibility(8);
        ffaVar.setVisibility(8);
        ffaVar.addView(pt4Var, 0);
        ffaVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(ffaVar);
        frameLayout.addView(beaVar);
        frameLayout.addView(xp4Var);
        beaVar.setEmptyView(ffaVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        mfa mfaVar = new mfa(np3Var);
        mfaVar.m = false;
        mfaVar.C = false;
        m93 m93Var = m93.h;
        mfaVar.o(m93Var);
        mfaVar.n(350L);
        uo9 uo9Var = new uo9(activity, null);
        this.o0 = uo9Var;
        uo9Var.setItemAnimator(mfaVar);
        uo9Var.setPivotY(0.0f);
        uo9Var.setVerticalScrollBarEnabled(true);
        uo9Var.setInstantClick(true);
        uo9Var.setVerticalScrollbarPosition(xo6.a0 ? 1 : 2);
        di6 di6Var2 = new di6(1, false);
        this.n0 = di6Var2;
        uo9Var.setLayoutManager(di6Var2);
        uo9Var.a2 = true;
        uo9Var.b2 = false;
        uo9Var.setClipToPadding(false);
        pt4 pt4Var2 = new pt4(activity, null);
        pt4Var2.setViewType(1);
        ffa ffaVar2 = new ffa(np3Var, activity, pt4Var2, (byte) 3);
        this.m0 = ffaVar2;
        ffaVar2.d.setText(xo6.M0(2131747733, null));
        ffaVar2.e.setVisibility(8);
        ffaVar2.setVisibility(8);
        ffaVar2.addView(pt4Var2, 0);
        ffaVar2.e(true, false);
        frameLayout2.addView(ffaVar2);
        frameLayout2.addView(uo9Var);
        uo9Var.setEmptyView(ffaVar2);
        nfa nfaVar = new nfa(np3Var, uo9Var, activity, this.N0, i3, gq3Var);
        this.p0 = nfaVar;
        uo9Var.setAdapter(nfaVar);
        uo9Var.setOnScrollListener(new hfa(np3Var, gq3Var, (byte) 3));
        uo9Var.J0(new hy9(np3Var, (byte) 21));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        efa efaVar = new efa(np3Var);
        efaVar.m = false;
        efaVar.C = false;
        efaVar.o(m93Var);
        efaVar.n(350L);
        uo9 uo9Var2 = new uo9(activity, null);
        this.t0 = uo9Var2;
        uo9Var2.setItemAnimator(efaVar);
        uo9Var2.setPivotY(0.0f);
        uo9Var2.setClipToPadding(false);
        uo9Var2.setVerticalScrollBarEnabled(true);
        uo9Var2.setInstantClick(true);
        uo9Var2.setVerticalScrollbarPosition(xo6.a0 ? 1 : 2);
        di6 di6Var3 = new di6(1, false);
        this.s0 = di6Var3;
        uo9Var2.setLayoutManager(di6Var3);
        uo9Var2.a2 = true;
        uo9Var2.b2 = false;
        pt4 pt4Var3 = new pt4(activity, null);
        pt4Var3.setViewType(1);
        ffa ffaVar3 = new ffa(np3Var, activity, pt4Var3, b);
        this.r0 = ffaVar3;
        ffaVar3.d.setText(xo6.M0(2131747733, null));
        ffaVar3.e.setVisibility(8);
        ffaVar3.setVisibility(8);
        ffaVar3.addView(pt4Var3, 0);
        ffaVar3.e(true, false);
        frameLayout3.addView(ffaVar3);
        frameLayout3.addView(uo9Var2);
        uo9Var2.setEmptyView(ffaVar3);
        gfa gfaVar = new gfa(np3Var, uo9Var2, activity, this.N0, i3);
        this.u0 = gfaVar;
        uo9Var2.setAdapter(gfaVar);
        uo9Var2.setOnScrollListener(new hfa(np3Var, gq3Var, b));
        uo9Var2.J0(new hy9(np3Var, (byte) 21));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        ifa ifaVar = new ifa(np3Var);
        ifaVar.m = false;
        ifaVar.C = false;
        ifaVar.o(m93Var);
        ifaVar.n(350L);
        uo9 uo9Var3 = new uo9(activity, null);
        this.A0 = uo9Var3;
        uo9Var3.setItemAnimator(ifaVar);
        uo9Var3.setPivotY(0.0f);
        byte b5 = 1;
        uo9Var3.setVerticalScrollBarEnabled(true);
        uo9Var3.setInstantClick(true);
        uo9Var3.setVerticalScrollbarPosition(xo6.a0 ? 1 : 2);
        di6 di6Var4 = new di6(1, false);
        this.z0 = di6Var4;
        uo9Var3.setLayoutManager(di6Var4);
        uo9Var3.a2 = true;
        uo9Var3.b2 = false;
        uo9Var3.setClipToPadding(false);
        pt4 pt4Var4 = new pt4(activity, null);
        pt4Var4.setViewType(1);
        ffa ffaVar4 = new ffa(np3Var, activity, pt4Var4, b5);
        this.y0 = ffaVar4;
        ffaVar4.d.setText(xo6.M0(2131747733, null));
        ffaVar4.e.setVisibility(8);
        ffaVar4.setVisibility(8);
        ffaVar4.addView(pt4Var4, 0);
        ffaVar4.e(true, false);
        frameLayout4.addView(ffaVar4);
        frameLayout4.addView(uo9Var3);
        uo9Var3.setEmptyView(ffaVar4);
        jfa jfaVar = new jfa(np3Var, uo9Var3, activity, this.N0);
        this.B0 = jfaVar;
        uo9Var3.setAdapter(jfaVar);
        uo9Var3.setOnScrollListener(new hfa(np3Var, gq3Var, b5));
        uo9Var3.J0(new hy9(np3Var, (byte) 21));
        this.j0 = new zn9(beaVar, true);
        n09 n09Var = new n09(activity, gq3Var);
        this.v0 = n09Var;
        yuc yucVar = n09Var.c;
        yucVar.setClipToPadding(false);
        yucVar.l(new kfa(np3Var, b));
        yucVar.J0(new hy9(np3Var, (byte) 21));
        aq0 aq0Var = new aq0(np3Var);
        this.c0 = aq0Var;
        setAdapter(aq0Var);
    }

    public static yx1 M(int i, fi7 fi7Var) {
        Bundle bundle = new Bundle();
        long E0 = fi7.E0(fi7Var.k);
        if (km3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (km3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat N0 = pq7.v1(k5.a(i).a).N0(Long.valueOf(-E0));
            if (N0 != null && N0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -N0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", fi7Var.i1());
        return new yx1(bundle);
    }

    public static void Q(FrameLayout frameLayout, uo9 uo9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            uo9Var.y1(0, i, 0, i2);
        } else {
            uo9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uo9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            p5d p5dVar = this.Q;
            if (p5dVar != null && p5dVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            lfa lfaVar = this.h0;
            if (lfaVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((nq4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                lfaVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            aq0 aq0Var = this.c0;
            ArrayList arrayList = (ArrayList) aq0Var.b;
            ArrayList arrayList2 = (ArrayList) aq0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((rfa) arrayList2.get(i2)).a == 3 && ((rfa) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.N0;
        if (!hwc.h(i).p() && !pq7.v1(i).R3()) {
            for (fi7 fi7Var : this.F0.values()) {
                if (fi7Var.I0() != null && fi7Var.I0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        ffa ffaVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        ffa ffaVar2 = this.f0;
        if (isEmpty) {
            ffaVar2.e.setVisibility(8);
        } else {
            ffaVar2.e.setVisibility(0);
            ffaVar2.e.setText(xo6.a0(null, null, 2131747731, str));
        }
        lfa lfaVar = this.h0;
        pp3 pp3Var = lfaVar.Y;
        long a = pp3Var != null ? pp3Var.a() : 0L;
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
            nq4 nq4Var = (nq4) arrayList.get(i2);
            byte b = nq4Var.d;
            if (b == 4) {
                TLObject tLObject = nq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !hh2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) nq4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                lq4 lq4Var = nq4Var.g;
                long j5 = lq4Var.b;
                j4 = lq4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        jfa jfaVar = this.B0;
        jfaVar.getClass();
        if (pr5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            pq7.v1(this.N0).M0(0L);
            nfa nfaVar = this.p0;
            uo9 uo9Var = nfaVar.d;
            ArrayList arrayList2 = nfaVar.W;
            ArrayList arrayList3 = nfaVar.X;
            ArrayList arrayList4 = nfaVar.Y;
            kg3 kg3Var = nfaVar.i0;
            nfaVar.X();
            if (!TextUtils.equals(str, nfaVar.h0)) {
                nfaVar.h0 = str;
                cn.r(kg3Var);
                boolean isEmpty2 = TextUtils.isEmpty(nfaVar.h0);
                ArrayList arrayList5 = nfaVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    nfaVar.O(true);
                    nfaVar.g0++;
                    z5 = false;
                    nfaVar.c0 = false;
                    nfaVar.d0 = false;
                    nfaVar.e0 = false;
                    nfaVar.f0 = 0;
                    if (uo9Var != null) {
                        uo9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    cn.h3(kg3Var, 1000L);
                    nfaVar.c0 = true;
                    nfaVar.d0 = true;
                    nfaVar.O(true);
                    if (uo9Var != null) {
                        z5 = false;
                        uo9Var.B0(0);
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
            gfa gfaVar = this.u0;
            uo9 uo9Var2 = gfaVar.d;
            uq3 uq3Var = gfaVar.l0;
            if (TextUtils.equals(str, gfaVar.k0)) {
                z4 = false;
            } else {
                gfaVar.k0 = str;
                cn.r(uq3Var);
                boolean isEmpty3 = TextUtils.isEmpty(gfaVar.k0);
                ArrayList arrayList6 = gfaVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    gfaVar.O(true);
                    gfaVar.j0++;
                    z4 = false;
                    gfaVar.f0 = false;
                    gfaVar.g0 = false;
                    gfaVar.h0 = false;
                    gfaVar.i0 = 0;
                    if (uo9Var2 != null) {
                        uo9Var2.B0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    cn.h3(uq3Var, 1000L);
                    gfaVar.f0 = true;
                    gfaVar.g0 = true;
                    gfaVar.O(true);
                    if (uo9Var2 != null) {
                        uo9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z4);
            if (TextUtils.isEmpty(str)) {
                gfaVar.W();
                return;
            }
            return;
        }
        n09 n09Var = this.v0;
        if (view == n09Var) {
            yuc yucVar = n09Var.c;
            ArrayList arrayList7 = n09Var.n;
            if (TextUtils.equals(n09Var.x, str)) {
                return;
            }
            if (n09Var.O >= 0) {
                ConnectionsManager.getInstance(n09Var.b).cancelRequest(n09Var.O, true);
                n09Var.O = -1;
            }
            n09Var.w = false;
            n09Var.L.setLoading(false);
            n09Var.x = str;
            if (TextUtils.isEmpty(str)) {
                n09Var.r = 0;
                z3 = true;
                n09Var.P++;
                n09Var.s = false;
                arrayList7.clear();
                n09Var.a(false);
            } else {
                z3 = true;
                n09Var.b(str);
                n09Var.r = 0;
                n09Var.P++;
                n09Var.s = false;
                arrayList7.clear();
            }
            n09Var.d();
            yucVar.B0(0);
            yucVar.j3.O(z3);
            return;
        }
        if (view == this.x0) {
            if (pr5.Y(str, null) != null) {
                if (z) {
                    this.z0.g1(0, 0);
                }
                jfaVar.Z(str);
                this.y0.b(this.T0, false);
                return;
            }
            return;
        }
        if (view != this.d0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof xp4) {
                xp4 xp4Var = (xp4) view;
                xp4Var.setUseFromUserAsAvatar(a != 0);
                xp4Var.c.b(this.T0, false);
                xp4Var.h(j2, this.Y0, j6, j7, pq4.n3[((rfa) ((ArrayList) this.c0.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof gea) {
                gea geaVar = (gea) view;
                geaVar.a.b(this.T0, false);
                geaVar.O = str;
                geaVar.d(false);
                return;
            }
            return;
        }
        xp4 xp4Var2 = this.S0;
        if (!(j2 == 0 && this.Y0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            xp4Var2.setTag(1);
            xp4Var2.i(this.R0, false);
            xp4Var2.animate().setListener(null).cancel();
            if (z) {
                xp4Var2.setVisibility(0);
                xp4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (xp4Var2.getVisibility() != 0) {
                    xp4Var2.setVisibility(0);
                    xp4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                xp4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            ffaVar = ffaVar2;
            this.S0.h(j2, this.Y0, j3, j4, null, i3, str, z2);
            ffaVar.setVisibility(8);
        } else {
            this.O0 = false;
            lfaVar.T(i3, str);
            lfaVar.E0 = this.R0;
            xp4Var2.animate().setListener(null).cancel();
            xp4Var2.i(null, false);
            if (z) {
                ffaVar2.e(!(lfaVar.H0 > 0), false);
                ffaVar2.e(lfaVar.H0 > 0, false);
            } else if (!lfaVar.M()) {
                ffaVar2.e(lfaVar.H0 > 0, true);
            }
            if (z) {
                xp4Var2.setVisibility(8);
            } else if (xp4Var2.getVisibility() != 8) {
                xp4Var2.animate().alpha(0.0f).setListener(new j59((Object) this, (byte) 14)).setDuration(150L).start();
            }
            xp4Var2.setTag(null);
            ffaVar = ffaVar2;
        }
        ffaVar.b(this.T0, false);
        xp4Var2.c.b(this.T0, false);
    }

    public final void R(boolean z) {
        to9 to9Var;
        to9 to9Var2;
        to9 to9Var3;
        pp3 pp3Var;
        if (this.E0 != z) {
            gq3 gq3Var = this.P0;
            if (z) {
                if (gq3Var.getActionBar().D()) {
                    return;
                }
                if (!gq3Var.getActionBar().e("search_view_pager")) {
                    this.L0 = gq3Var.getActionBar().u("search_view_pager");
                    if (gq3Var.a0) {
                        ImageView imageView = new ImageView(getContext());
                        this.C0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.C0.setImageDrawable(new ag0(true));
                        n9c.s(this.C0, l8c.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.C0;
                        int i = l8c.t8;
                        n9c.R(imageView2, l8c.d0(l8c.v0(null, i, false), 1, -1), null, n9c.M(i), null);
                        this.C0.setOnClickListener(new h29(this, (byte) 23));
                        this.L0.addView(this.C0, mgf.p(54, 54, 0.0f, 16));
                    }
                    pfa pfaVar = new pfa(this.L0.getContext());
                    this.D0 = pfaVar;
                    pfaVar.setTextSize(18);
                    this.D0.setTypeface(cn.o());
                    pfa pfaVar2 = this.D0;
                    int i2 = l8c.s8;
                    ov9 ov9Var = new ov9((byte) 28);
                    ov9 ov9Var2 = new ov9((byte) 29);
                    int P = n9c.P(i2, -1, 0, 0.0f, null);
                    ov9Var2.d(P, pfaVar2);
                    h9c w = n9c.w(101, pfaVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = ov9Var;
                    w.o = ov9Var2;
                    w.m = false;
                    w.g = P;
                    this.L0.addView(this.D0, mgf.m(1.0f, 0, -1, gq3Var.a0 ? 18 : 72, 0, 0));
                    this.D0.setOnTouchListener(new x72((byte) 19));
                    t7 g = this.L0.g(203, R.drawable.avd_speed, cn.M(54.0f), xo6.M0(2131754796, null));
                    this.H0 = g;
                    if (g.getIconView() != null) {
                        n9c.s(this.H0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.I0 = this.L0.g(j38.d3, R.drawable.msg_message, cn.M(54.0f), xo6.M0(2131754873, null));
                    this.J0 = this.L0.g(j38.e3, R.drawable.msg_forward, cn.M(54.0f), xo6.M0(2131750505, null));
                    this.K0 = this.L0.g(j38.f3, R.drawable.msg_delete, cn.M(54.0f), xo6.M0(2131751521, null));
                }
            }
            if (this.D0 != null) {
                lfa lfaVar = this.h0;
                ((ViewGroup.MarginLayoutParams) this.D0.getLayoutParams()).leftMargin = cn.M((gq3Var.a0 ? 18 : 72) + (lfaVar != null && (pp3Var = lfaVar.Y) != null && (pp3Var.a() > 0L ? 1 : (pp3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                pfa pfaVar3 = this.D0;
                pfaVar3.setLayoutParams(pfaVar3.getLayoutParams());
            }
            if (gq3Var.getActionBar().getBackButton() != null && (gq3Var.getActionBar().getBackButton().getDrawable() instanceof sf7)) {
                ag0 ag0Var = new ag0(false);
                gq3Var.getActionBar().setBackButtonDrawable(ag0Var);
                ag0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                cn.x1(gq3Var.getParentActivity().getCurrentFocus());
                gq3Var.getActionBar().V(null, null);
                this.D0.a(hashMap.size(), false);
                this.H0.setVisibility(O() ? 0 : 8);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            gq3Var.getActionBar().C();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof xp4) && (to9Var3 = ((xp4) getChildAt(i3)).d) != null) {
                    to9Var3.f();
                }
                if (getChildAt(i3) instanceof gea) {
                    ((gea) getChildAt(i3)).d(true);
                }
            }
            xp4 xp4Var = this.S0;
            if (xp4Var != null && (to9Var2 = xp4Var.d) != null) {
                to9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof xp4) && (to9Var = ((xp4) view).d) != null) {
                    to9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        n(false);
        p5d p5dVar = this.Q;
        if (p5dVar != null) {
            p5dVar.b();
        }
    }

    @Override // jv5
    public final void a(zyb zybVar, RectF rectF) {
        zybVar.b = true;
    }

    @Override // wp4
    public final boolean b(op4 op4Var) {
        return this.F0.containsKey(op4Var);
    }

    @Override // wp4
    public final void c() {
        R(true);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.l3;
        nfa nfaVar = this.p0;
        if (i == i3) {
            this.m0.e(pq7.v1(this.N0).M0(0L) != null, true);
            nfaVar.X();
            nfaVar.O(true);
            return;
        }
        if (i == j38.A1 || i == j38.r) {
            nfaVar.X();
            nfaVar.O(true);
        } else {
            if (i == j38.X0) {
                this.u0.O(true);
                return;
            }
            if (i == j38.G5) {
                Object obj = objArr[0];
                jfa jfaVar = this.B0;
                if (obj == jfaVar.W) {
                    jfaVar.O(true);
                }
            }
        }
    }

    @Override // jv5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                uo9 uo9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        uo9Var = this.e0;
                    } else if (view == this.l0) {
                        uo9Var = this.o0;
                    } else if (view == this.q0) {
                        uo9Var = this.t0;
                    } else if (view == this.x0) {
                        uo9Var = this.A0;
                    } else {
                        gea geaVar = this.M0;
                        if (view == geaVar) {
                            uo9Var = geaVar.b;
                        } else {
                            n09 n09Var = this.v0;
                            if (view == n09Var) {
                                uo9Var = n09Var.c;
                            } else if (view instanceof xp4) {
                                uo9Var = ((xp4) view).b;
                            }
                        }
                    }
                }
                if (uo9Var != null) {
                    vn0.a(uo9Var, canvas, rectF, uo9Var, this);
                }
                if (view == frameLayout) {
                    xp4 xp4Var = this.S0;
                    if (xp4Var.getVisibility() == 0) {
                        ew ewVar = xp4Var.b;
                        vn0.a(ewVar, canvas, rectF, ewVar, this);
                    }
                }
            }
        }
    }

    @Override // wp4
    public final void g(fi7 fi7Var, View view, int i) {
        boolean z;
        op4 op4Var = new op4(fi7Var.i1(), fi7.E0(fi7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(op4Var)) {
            hashMap.remove(op4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(op4Var, fi7Var);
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
                    n9c.x(this, animatedVectorDrawable, l8c.s8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((fi7) hashMap.get((op4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.K0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof aya) {
            ((aya) view).b(hashMap.containsKey(op4Var), true);
            return;
        }
        if (view instanceof e2b) {
            ((e2b) view).b(i, hashMap.containsKey(op4Var), true);
            return;
        }
        if (view instanceof dya) {
            ((dya) view).f(hashMap.containsKey(op4Var), true);
            return;
        }
        if (view instanceof wxa) {
            ((wxa) view).e(hashMap.containsKey(op4Var), true);
        } else if (view instanceof t13) {
            ((t13) view).c(hashMap.containsKey(op4Var), true);
        } else if (view instanceof cm3) {
            ((cm3) view).a0(hashMap.containsKey(op4Var), true);
        }
    }

    public s6 getActionMode() {
        return this.L0;
    }

    public ArrayList<nq4> getCurrentSearchFilters() {
        return this.G0;
    }

    public gea getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override // z5d
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.H0;
    }

    public y5d getTabsView() {
        return this.Q;
    }

    @Override // wp4
    public final void k(fi7 fi7Var) {
        this.P0.presentFragment(M(this.N0, fi7Var));
        R(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qra qraVar = this.b1;
        if (qraVar != null) {
            qraVar.a();
            this.b1 = null;
        }
        qra qraVar2 = new qra(j38.f(this.N0), this);
        qraVar2.b(j38.l3);
        qraVar2.b(j38.A1);
        qraVar2.b(j38.r);
        qraVar2.b(j38.X0);
        qraVar2.b(j38.G5);
        this.b1 = qraVar2;
        this.k0 = true;
        nfa nfaVar = this.p0;
        if (nfaVar != null) {
            nfaVar.O(false);
        }
        gfa gfaVar = this.u0;
        if (gfaVar != null) {
            gfaVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        qra qraVar = this.b1;
        if (qraVar != null) {
            qraVar.a();
            this.b1 = null;
        }
    }

    @Override // z5d
    public final void q() {
        this.P0.L3();
    }

    @Override // wp4
    public final boolean r() {
        return this.E0;
    }

    public void setBlurredBackgroundDrawableFactory(ko0 ko0Var) {
        this.c1 = ko0Var;
    }

    public void setFilteredSearchViewDelegate(mp4 mp4Var) {
        this.R0 = mp4Var;
    }

    public void setKeyboardHeight(int i) {
        this.T0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof xp4) {
                ((xp4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof gea) {
                ((gea) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.l0) {
                this.m0.b(i, z);
            }
        }
    }

    @Override // z5d
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        p5d p5dVar = this.Q;
        if (p5dVar != null) {
            p5dVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // z5d
    public final void t(View view, View view2, int i, int i2) {
        lfa lfaVar = this.h0;
        xp4 xp4Var = this.S0;
        if (i == 0) {
            if (xp4Var.getVisibility() == 0) {
                xp4Var.i(this.R0, false);
                lfaVar.E0 = null;
            } else {
                xp4Var.i(null, false);
                mp4 mp4Var = this.R0;
                lfaVar.E0 = mp4Var;
                if (mp4Var != null) {
                    ((mn3) mp4Var).h(false, null, lfaVar.C0, lfaVar.D0);
                }
            }
        } else if (view instanceof xp4) {
            ((xp4) view).i(this.R0, i2 == 0 && xp4Var.getVisibility() != 0);
        }
        if (view2 instanceof xp4) {
            ((xp4) view2).i(null, false);
        } else {
            lfaVar.E0 = null;
            xp4Var.i(null, false);
        }
    }
}
