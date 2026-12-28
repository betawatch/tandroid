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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class p5a extends tff implements tl4, uv7, lp5 {
    public final kf9 A0;
    public final g5a B0;
    public ImageView C0;
    public m5a D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public r7 H0;
    public r7 I0;
    public r7 J0;
    public r7 K0;
    public r6 L0;
    public e4a M0;
    public final int N0;
    public boolean O0;
    public final zm3 P0;
    public String Q0;
    public ll4 R0;
    public final ul4 S0;
    public int T0;
    public boolean U0;
    public final gm3 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public fha b1;
    public final ap0 c0;
    public kn0 c1;
    public final FrameLayout d0;
    public final sc8 e0;
    public final c5a f0;
    public final qe3 g0;
    public final i5a h0;
    public final tb6 i0;
    public final pe9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final c5a m0;
    public final tb6 n0;
    public final kf9 o0;
    public final k5a p0;
    public final FrameLayout q0;
    public final c5a r0;
    public final tb6 s0;
    public final kf9 t0;
    public final d5a u0;
    public final zr8 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final c5a y0;
    public final tb6 z0;

    public p5a(Activity activity, zm3 zm3Var, int i, int i2, int i3, long j, gm3 gm3Var) {
        super(activity, null);
        byte b = 0;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i4 = b6f.w0;
        this.N0 = i4;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = zm3Var;
        this.V0 = gm3Var;
        qe3 qe3Var = new qe3();
        this.g0 = qe3Var;
        qe3Var.c = (short) 150;
        qe3Var.e = (short) 350;
        qe3Var.f = (short) 0;
        qe3Var.g = (short) 0;
        qe3Var.d = (short) 0;
        qe3Var.i = new OvershootInterpolator(1.1f);
        qe3Var.o = h63.h;
        hm3 hm3Var = (hm3) this;
        this.h0 = new i5a(hm3Var, activity, zm3Var, i, i2, qe3Var, zm3Var.J, zm3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList v3 = zm3Var.v3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < v3.size(); i5 = fhg.f(i5, 1, ((yxb) v3.get(i5)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        sc8 sc8Var = new sc8((byte) 4, activity, hm3Var);
        this.e0 = sc8Var;
        sc8Var.setItemAnimator(this.g0);
        sc8Var.setPivotY(0.0f);
        sc8Var.setClipToPadding(false);
        sc8Var.setAdapter(this.h0);
        sc8Var.setVerticalScrollBarEnabled(true);
        sc8Var.setInstantClick(true);
        byte b3 = 2;
        sc8Var.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        tb6 tb6Var = new tb6(1, false);
        this.i0 = tb6Var;
        sc8Var.setLayoutManager(tb6Var);
        sc8Var.a2 = true;
        sc8Var.b2 = false;
        sc8Var.setOnScrollListener(new e5a(hm3Var, zm3Var, b3));
        byte b4 = 24;
        sc8Var.J0(new vm9(hm3Var, b4));
        ul4 ul4Var = new ul4(this.P0);
        this.S0 = ul4Var;
        ov ovVar = ul4Var.b;
        ovVar.setClipToPadding(false);
        ovVar.l(new h5a(hm3Var, b2));
        ovVar.J0(new vm9(hm3Var, b4));
        ul4Var.setUiCallback(this);
        ul4Var.setVisibility(8);
        ul4Var.setChatPreviewDelegate(gm3Var);
        kp4 kp4Var = new kp4(activity, null);
        kp4Var.setViewType(1);
        c5a c5aVar = new c5a(hm3Var, activity, kp4Var, b3);
        this.f0 = c5aVar;
        c5aVar.d.setText(ki6.M0(2131747736, null));
        c5aVar.e.setVisibility(8);
        c5aVar.setVisibility(8);
        c5aVar.addView(kp4Var, 0);
        c5aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(c5aVar);
        frameLayout.addView(sc8Var);
        frameLayout.addView(ul4Var);
        sc8Var.setEmptyView(c5aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        j5a j5aVar = new j5a(hm3Var);
        j5aVar.m = false;
        j5aVar.C = false;
        h63 h63Var = h63.h;
        j5aVar.o(h63Var);
        j5aVar.n(350L);
        kf9 kf9Var = new kf9(activity, null);
        this.o0 = kf9Var;
        kf9Var.setItemAnimator(j5aVar);
        kf9Var.setPivotY(0.0f);
        kf9Var.setVerticalScrollBarEnabled(true);
        kf9Var.setInstantClick(true);
        kf9Var.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        tb6 tb6Var2 = new tb6(1, false);
        this.n0 = tb6Var2;
        kf9Var.setLayoutManager(tb6Var2);
        kf9Var.a2 = true;
        kf9Var.b2 = false;
        kf9Var.setClipToPadding(false);
        kp4 kp4Var2 = new kp4(activity, null);
        kp4Var2.setViewType(1);
        c5a c5aVar2 = new c5a(hm3Var, activity, kp4Var2, (byte) 3);
        this.m0 = c5aVar2;
        c5aVar2.d.setText(ki6.M0(2131747736, null));
        c5aVar2.e.setVisibility(8);
        c5aVar2.setVisibility(8);
        c5aVar2.addView(kp4Var2, 0);
        c5aVar2.e(true, false);
        frameLayout2.addView(c5aVar2);
        frameLayout2.addView(kf9Var);
        kf9Var.setEmptyView(c5aVar2);
        k5a k5aVar = new k5a(hm3Var, kf9Var, activity, this.N0, i3, zm3Var);
        this.p0 = k5aVar;
        kf9Var.setAdapter(k5aVar);
        kf9Var.setOnScrollListener(new e5a(hm3Var, zm3Var, (byte) 3));
        kf9Var.J0(new vm9(hm3Var, (byte) 24));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        b5a b5aVar = new b5a(hm3Var);
        b5aVar.m = false;
        b5aVar.C = false;
        b5aVar.o(h63Var);
        b5aVar.n(350L);
        kf9 kf9Var2 = new kf9(activity, null);
        this.t0 = kf9Var2;
        kf9Var2.setItemAnimator(b5aVar);
        kf9Var2.setPivotY(0.0f);
        kf9Var2.setClipToPadding(false);
        kf9Var2.setVerticalScrollBarEnabled(true);
        kf9Var2.setInstantClick(true);
        kf9Var2.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        tb6 tb6Var3 = new tb6(1, false);
        this.s0 = tb6Var3;
        kf9Var2.setLayoutManager(tb6Var3);
        kf9Var2.a2 = true;
        kf9Var2.b2 = false;
        kp4 kp4Var3 = new kp4(activity, null);
        kp4Var3.setViewType(1);
        c5a c5aVar3 = new c5a(hm3Var, activity, kp4Var3, b);
        this.r0 = c5aVar3;
        c5aVar3.d.setText(ki6.M0(2131747736, null));
        c5aVar3.e.setVisibility(8);
        c5aVar3.setVisibility(8);
        c5aVar3.addView(kp4Var3, 0);
        c5aVar3.e(true, false);
        frameLayout3.addView(c5aVar3);
        frameLayout3.addView(kf9Var2);
        kf9Var2.setEmptyView(c5aVar3);
        d5a d5aVar = new d5a(hm3Var, kf9Var2, activity, this.N0, i3);
        this.u0 = d5aVar;
        kf9Var2.setAdapter(d5aVar);
        kf9Var2.setOnScrollListener(new e5a(hm3Var, zm3Var, b));
        kf9Var2.J0(new vm9(hm3Var, (byte) 24));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        f5a f5aVar = new f5a(hm3Var);
        f5aVar.m = false;
        f5aVar.C = false;
        f5aVar.o(h63Var);
        f5aVar.n(350L);
        kf9 kf9Var3 = new kf9(activity, null);
        this.A0 = kf9Var3;
        kf9Var3.setItemAnimator(f5aVar);
        kf9Var3.setPivotY(0.0f);
        byte b5 = 1;
        kf9Var3.setVerticalScrollBarEnabled(true);
        kf9Var3.setInstantClick(true);
        kf9Var3.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        tb6 tb6Var4 = new tb6(1, false);
        this.z0 = tb6Var4;
        kf9Var3.setLayoutManager(tb6Var4);
        kf9Var3.a2 = true;
        kf9Var3.b2 = false;
        kf9Var3.setClipToPadding(false);
        kp4 kp4Var4 = new kp4(activity, null);
        kp4Var4.setViewType(1);
        c5a c5aVar4 = new c5a(hm3Var, activity, kp4Var4, b5);
        this.y0 = c5aVar4;
        c5aVar4.d.setText(ki6.M0(2131747736, null));
        c5aVar4.e.setVisibility(8);
        c5aVar4.setVisibility(8);
        c5aVar4.addView(kp4Var4, 0);
        c5aVar4.e(true, false);
        frameLayout4.addView(c5aVar4);
        frameLayout4.addView(kf9Var3);
        kf9Var3.setEmptyView(c5aVar4);
        g5a g5aVar = new g5a(hm3Var, kf9Var3, activity, this.N0);
        this.B0 = g5aVar;
        kf9Var3.setAdapter(g5aVar);
        kf9Var3.setOnScrollListener(new e5a(hm3Var, zm3Var, b5));
        kf9Var3.J0(new vm9(hm3Var, (byte) 24));
        this.j0 = new pe9(sc8Var, true);
        zr8 zr8Var = new zr8(activity, zm3Var);
        this.v0 = zr8Var;
        t4f t4fVar = zr8Var.c;
        t4fVar.setClipToPadding(false);
        t4fVar.l(new h5a(hm3Var, b));
        t4fVar.J0(new vm9(hm3Var, (byte) 24));
        ap0 ap0Var = new ap0(hm3Var);
        this.c0 = ap0Var;
        setAdapter(ap0Var);
    }

    public static yv1 M(int i, xa7 xa7Var) {
        Bundle bundle = new Bundle();
        long E0 = xa7.E0(xa7Var.k);
        if (fj3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (fj3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            tub O0 = gj7.w1(j5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", xa7Var.j1());
        return new yv1(bundle);
    }

    public static void Q(FrameLayout frameLayout, kf9 kf9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            kf9Var.y1(0, i, 0, i2);
        } else {
            kf9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kf9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            jff jffVar = this.Q;
            if (jffVar != null && jffVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            i5a i5aVar = this.h0;
            if (i5aVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((km4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                i5aVar.T(i, str);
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
            if (((o5a) arrayList2.get(i2)).a == 3 && ((o5a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.N0;
        if (!b6f.h(i).p() && !gj7.w1(i).T3()) {
            for (xa7 xa7Var : this.F0.values()) {
                if (xa7Var.I0() != null && xa7Var.I0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        c5a c5aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        c5a c5aVar2 = this.f0;
        if (isEmpty) {
            c5aVar2.e.setVisibility(8);
        } else {
            c5aVar2.e.setVisibility(0);
            c5aVar2.e.setText(ki6.a0(null, null, 2131747734, str));
        }
        i5a i5aVar = this.h0;
        dl3 dl3Var = i5aVar.Y;
        long a = dl3Var != null ? dl3Var.a() : 0L;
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
            km4 km4Var = (km4) arrayList.get(i2);
            byte b = km4Var.d;
            if (b == 4) {
                TLObject tLObject = km4Var.f;
                if (tLObject instanceof qzc) {
                    j = ((qzc) tLObject).id;
                } else if ((tLObject instanceof tub) && !pe2.Y((tub) tLObject)) {
                    j = -((tub) km4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                im4 im4Var = km4Var.g;
                long j5 = im4Var.b;
                j4 = im4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        g5a g5aVar = this.B0;
        g5aVar.getClass();
        if (sl5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            gj7.w1(this.N0).N0(0L);
            k5a k5aVar = this.p0;
            kf9 kf9Var = k5aVar.d;
            ArrayList arrayList2 = k5aVar.W;
            ArrayList arrayList3 = k5aVar.X;
            ArrayList arrayList4 = k5aVar.Y;
            ed3 ed3Var = k5aVar.i0;
            k5aVar.X();
            if (!TextUtils.equals(str, k5aVar.h0)) {
                k5aVar.h0 = str;
                nm.r(ed3Var);
                boolean isEmpty2 = TextUtils.isEmpty(k5aVar.h0);
                ArrayList arrayList5 = k5aVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    k5aVar.O(true);
                    k5aVar.g0++;
                    z5 = false;
                    k5aVar.c0 = false;
                    k5aVar.d0 = false;
                    k5aVar.e0 = false;
                    k5aVar.f0 = 0;
                    if (kf9Var != null) {
                        kf9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    nm.i3(ed3Var, 1000L);
                    k5aVar.c0 = true;
                    k5aVar.d0 = true;
                    k5aVar.O(true);
                    if (kf9Var != null) {
                        z5 = false;
                        kf9Var.B0(0);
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
            d5a d5aVar = this.u0;
            kf9 kf9Var2 = d5aVar.d;
            nn3 nn3Var = d5aVar.l0;
            if (TextUtils.equals(str, d5aVar.k0)) {
                z4 = false;
            } else {
                d5aVar.k0 = str;
                nm.r(nn3Var);
                boolean isEmpty3 = TextUtils.isEmpty(d5aVar.k0);
                ArrayList arrayList6 = d5aVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    d5aVar.O(true);
                    d5aVar.j0++;
                    z4 = false;
                    d5aVar.f0 = false;
                    d5aVar.g0 = false;
                    d5aVar.h0 = false;
                    d5aVar.i0 = 0;
                    if (kf9Var2 != null) {
                        kf9Var2.B0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    nm.i3(nn3Var, 1000L);
                    d5aVar.f0 = true;
                    d5aVar.g0 = true;
                    d5aVar.O(true);
                    if (kf9Var2 != null) {
                        kf9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z4);
            if (TextUtils.isEmpty(str)) {
                d5aVar.W();
                return;
            }
            return;
        }
        zr8 zr8Var = this.v0;
        if (view == zr8Var) {
            t4f t4fVar = zr8Var.c;
            ArrayList arrayList7 = zr8Var.n;
            if (TextUtils.equals(zr8Var.x, str)) {
                return;
            }
            if (zr8Var.O >= 0) {
                ConnectionsManager.getInstance(zr8Var.b).cancelRequest(zr8Var.O, true);
                zr8Var.O = -1;
            }
            zr8Var.w = false;
            zr8Var.L.setLoading(false);
            zr8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                zr8Var.r = 0;
                z3 = true;
                zr8Var.P++;
                zr8Var.s = false;
                arrayList7.clear();
                zr8Var.a(false);
            } else {
                z3 = true;
                zr8Var.b(str);
                zr8Var.r = 0;
                zr8Var.P++;
                zr8Var.s = false;
                arrayList7.clear();
            }
            zr8Var.d();
            t4fVar.B0(0);
            t4fVar.j3.O(z3);
            return;
        }
        if (view == this.x0) {
            if (sl5.Y(str, null) != null) {
                if (z) {
                    this.z0.g1(0, 0);
                }
                g5aVar.Z(str);
                this.y0.b(this.T0, false);
                return;
            }
            return;
        }
        if (view != this.d0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof ul4) {
                ul4 ul4Var = (ul4) view;
                ul4Var.setUseFromUserAsAvatar(a != 0);
                ul4Var.c.b(this.T0, false);
                ul4Var.h(j2, this.Y0, j6, j7, mm4.n3[((o5a) ((ArrayList) this.c0.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof e4a) {
                e4a e4aVar = (e4a) view;
                e4aVar.a.b(this.T0, false);
                e4aVar.O = str;
                e4aVar.d(false);
                return;
            }
            return;
        }
        ul4 ul4Var2 = this.S0;
        if (!(j2 == 0 && this.Y0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            ul4Var2.setTag(1);
            ul4Var2.i(this.R0, false);
            ul4Var2.animate().setListener(null).cancel();
            if (z) {
                ul4Var2.setVisibility(0);
                ul4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (ul4Var2.getVisibility() != 0) {
                    ul4Var2.setVisibility(0);
                    ul4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                ul4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            c5aVar = c5aVar2;
            this.S0.h(j2, this.Y0, j3, j4, null, i3, str, z2);
            c5aVar.setVisibility(8);
        } else {
            this.O0 = false;
            i5aVar.T(i3, str);
            i5aVar.E0 = this.R0;
            ul4Var2.animate().setListener(null).cancel();
            ul4Var2.i(null, false);
            if (z) {
                c5aVar2.e(!(i5aVar.H0 > 0), false);
                c5aVar2.e(i5aVar.H0 > 0, false);
            } else if (!i5aVar.M()) {
                c5aVar2.e(i5aVar.H0 > 0, true);
            }
            if (z) {
                ul4Var2.setVisibility(8);
            } else if (ul4Var2.getVisibility() != 8) {
                ul4Var2.animate().alpha(0.0f).setListener(new kw8((Object) this, (byte) 16)).setDuration(150L).start();
            }
            ul4Var2.setTag(null);
            c5aVar = c5aVar2;
        }
        c5aVar.b(this.T0, false);
        ul4Var2.c.b(this.T0, false);
    }

    public final void R(boolean z) {
        jf9 jf9Var;
        jf9 jf9Var2;
        jf9 jf9Var3;
        dl3 dl3Var;
        if (this.E0 != z) {
            zm3 zm3Var = this.P0;
            if (z) {
                if (zm3Var.getActionBar().D()) {
                    return;
                }
                if (!zm3Var.getActionBar().e("search_view_pager")) {
                    this.L0 = zm3Var.getActionBar().v("search_view_pager");
                    if (zm3Var.a0) {
                        ImageView imageView = new ImageView(getContext());
                        this.C0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.C0.setImageDrawable(new ff0(true));
                        cke.s(this.C0, aje.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.C0;
                        int i = aje.t8;
                        cke.R(imageView2, aje.d0(aje.v0(null, i, false), 1, -1), null, cke.M(i), null);
                        this.C0.setOnClickListener(new fr8(this, (byte) 24));
                        this.L0.addView(this.C0, nqh.p(54, 54, 0.0f, 16));
                    }
                    m5a m5aVar = new m5a(this.L0.getContext());
                    this.D0 = m5aVar;
                    m5aVar.setTextSize(18);
                    this.D0.setTypeface(nm.o());
                    m5a m5aVar2 = this.D0;
                    int i2 = aje.s8;
                    dm9 dm9Var = new dm9((byte) 28);
                    dm9 dm9Var2 = new dm9((byte) 29);
                    int P = cke.P(i2, -1, 0, 0.0f, null);
                    dm9Var2.b(P, m5aVar2);
                    wje w = cke.w(101, m5aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = dm9Var;
                    w.o = dm9Var2;
                    w.m = false;
                    w.g = P;
                    this.L0.addView(this.D0, nqh.m(1.0f, 0, -1, zm3Var.a0 ? 18 : 72, 0, 0));
                    this.D0.setOnTouchListener(new q52((byte) 19));
                    r7 g = this.L0.g(203, R.drawable.avd_speed, nm.M(54.0f), ki6.M0(2131754796, null));
                    this.H0 = g;
                    if (g.getIconView() != null) {
                        cke.s(this.H0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.I0 = this.L0.g(yv7.d3, R.drawable.msg_message, nm.M(54.0f), ki6.M0(2131754873, null));
                    this.J0 = this.L0.g(yv7.e3, R.drawable.msg_forward, nm.M(54.0f), ki6.M0(2131750505, null));
                    this.K0 = this.L0.g(yv7.f3, R.drawable.msg_delete, nm.M(54.0f), ki6.M0(2131751521, null));
                }
            }
            if (this.D0 != null) {
                i5a i5aVar = this.h0;
                ((ViewGroup.MarginLayoutParams) this.D0.getLayoutParams()).leftMargin = nm.M((zm3Var.a0 ? 18 : 72) + (i5aVar != null && (dl3Var = i5aVar.Y) != null && (dl3Var.a() > 0L ? 1 : (dl3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                m5a m5aVar3 = this.D0;
                m5aVar3.setLayoutParams(m5aVar3.getLayoutParams());
            }
            if (zm3Var.getActionBar().getBackButton() != null && (zm3Var.getActionBar().getBackButton().getDrawable() instanceof l87)) {
                ff0 ff0Var = new ff0(false);
                zm3Var.getActionBar().setBackButtonDrawable(ff0Var);
                ff0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                nm.x1(zm3Var.getParentActivity().getCurrentFocus());
                zm3Var.getActionBar().W(null, null);
                this.D0.a(hashMap.size(), false);
                this.H0.setVisibility(O() ? 0 : 8);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            zm3Var.getActionBar().C();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof ul4) && (jf9Var3 = ((ul4) getChildAt(i3)).d) != null) {
                    jf9Var3.f();
                }
                if (getChildAt(i3) instanceof e4a) {
                    ((e4a) getChildAt(i3)).d(true);
                }
            }
            ul4 ul4Var = this.S0;
            if (ul4Var != null && (jf9Var2 = ul4Var.d) != null) {
                jf9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof ul4) && (jf9Var = ((ul4) view).d) != null) {
                    jf9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        n(false);
        jff jffVar = this.Q;
        if (jffVar != null) {
            jffVar.b();
        }
    }

    @Override // lp5
    public final void a(wmb wmbVar, RectF rectF) {
        wmbVar.b = true;
    }

    @Override // tl4
    public final boolean b(nl4 nl4Var) {
        return this.F0.containsKey(nl4Var);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.l3;
        k5a k5aVar = this.p0;
        if (i == i3) {
            this.m0.e(gj7.w1(this.N0).N0(0L) != null, true);
            k5aVar.X();
            k5aVar.O(true);
            return;
        }
        if (i == yv7.A1 || i == yv7.r) {
            k5aVar.X();
            k5aVar.O(true);
        } else {
            if (i == yv7.X0) {
                this.u0.O(true);
                return;
            }
            if (i == yv7.G5) {
                Object obj = objArr[0];
                g5a g5aVar = this.B0;
                if (obj == g5aVar.W) {
                    g5aVar.O(true);
                }
            }
        }
    }

    @Override // lp5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                kf9 kf9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        kf9Var = this.e0;
                    } else if (view == this.l0) {
                        kf9Var = this.o0;
                    } else if (view == this.q0) {
                        kf9Var = this.t0;
                    } else if (view == this.x0) {
                        kf9Var = this.A0;
                    } else {
                        e4a e4aVar = this.M0;
                        if (view == e4aVar) {
                            kf9Var = e4aVar.b;
                        } else {
                            zr8 zr8Var = this.v0;
                            if (view == zr8Var) {
                                kf9Var = zr8Var.c;
                            } else if (view instanceof ul4) {
                                kf9Var = ((ul4) view).b;
                            }
                        }
                    }
                }
                if (kf9Var != null) {
                    vm0.a(kf9Var, canvas, rectF, kf9Var, this);
                }
                if (view == frameLayout) {
                    ul4 ul4Var = this.S0;
                    if (ul4Var.getVisibility() == 0) {
                        ov ovVar = ul4Var.b;
                        vm0.a(ovVar, canvas, rectF, ovVar, this);
                    }
                }
            }
        }
    }

    @Override // tl4
    public final void g() {
        R(true);
    }

    public r6 getActionMode() {
        return this.L0;
    }

    public ArrayList<km4> getCurrentSearchFilters() {
        return this.G0;
    }

    public e4a getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override // tff
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.H0;
    }

    public sff getTabsView() {
        return this.Q;
    }

    @Override // tl4
    public final void i(xa7 xa7Var, View view, int i) {
        boolean z;
        nl4 nl4Var = new nl4(xa7Var.j1(), xa7.E0(xa7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(nl4Var)) {
            hashMap.remove(nl4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(nl4Var, xa7Var);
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
                    cke.x(this, animatedVectorDrawable, aje.s8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((xa7) hashMap.get((nl4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.K0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof hna) {
            ((hna) view).b(hashMap.containsKey(nl4Var), true);
            return;
        }
        if (view instanceof yqa) {
            ((yqa) view).b(i, hashMap.containsKey(nl4Var), true);
            return;
        }
        if (view instanceof kna) {
            ((kna) view).f(hashMap.containsKey(nl4Var), true);
            return;
        }
        if (view instanceof dna) {
            ((dna) view).e(hashMap.containsKey(nl4Var), true);
        } else if (view instanceof qy2) {
            ((qy2) view).c(hashMap.containsKey(nl4Var), true);
        } else if (view instanceof xi3) {
            ((xi3) view).c0(hashMap.containsKey(nl4Var), true);
        }
    }

    @Override // tl4
    public final void m(xa7 xa7Var) {
        this.P0.presentFragment(M(this.N0, xa7Var));
        R(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fha fhaVar = this.b1;
        if (fhaVar != null) {
            fhaVar.a();
            this.b1 = null;
        }
        fha fhaVar2 = new fha(yv7.f(this.N0), this);
        fhaVar2.b(yv7.l3);
        fhaVar2.b(yv7.A1);
        fhaVar2.b(yv7.r);
        fhaVar2.b(yv7.X0);
        fhaVar2.b(yv7.G5);
        this.b1 = fhaVar2;
        this.k0 = true;
        k5a k5aVar = this.p0;
        if (k5aVar != null) {
            k5aVar.O(false);
        }
        d5a d5aVar = this.u0;
        if (d5aVar != null) {
            d5aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        fha fhaVar = this.b1;
        if (fhaVar != null) {
            fhaVar.a();
            this.b1 = null;
        }
    }

    @Override // tl4
    public final boolean q() {
        return this.E0;
    }

    @Override // tff
    public final void r() {
        this.P0.L3();
    }

    public void setBlurredBackgroundDrawableFactory(kn0 kn0Var) {
        this.c1 = kn0Var;
    }

    public void setFilteredSearchViewDelegate(ll4 ll4Var) {
        this.R0 = ll4Var;
    }

    public void setKeyboardHeight(int i) {
        this.T0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof ul4) {
                ((ul4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof e4a) {
                ((e4a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.l0) {
                this.m0.b(i, z);
            }
        }
    }

    @Override // tff
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        jff jffVar = this.Q;
        if (jffVar != null) {
            jffVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // tff
    public final void t(View view, View view2, int i, int i2) {
        i5a i5aVar = this.h0;
        ul4 ul4Var = this.S0;
        if (i == 0) {
            if (ul4Var.getVisibility() == 0) {
                ul4Var.i(this.R0, false);
                i5aVar.E0 = null;
            } else {
                ul4Var.i(null, false);
                ll4 ll4Var = this.R0;
                i5aVar.E0 = ll4Var;
                if (ll4Var != null) {
                    ((hk3) ll4Var).h(false, null, i5aVar.C0, i5aVar.D0);
                }
            }
        } else if (view instanceof ul4) {
            ((ul4) view).i(this.R0, i2 == 0 && ul4Var.getVisibility() != 0);
        }
        if (view2 instanceof ul4) {
            ((ul4) view2).i(null, false);
        } else {
            i5aVar.E0 = null;
            ul4Var.i(null, false);
        }
    }
}
