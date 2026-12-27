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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class lea extends qne implements mp4, m28, yu5 {
    public final pn9 A0;
    public final cea B0;
    public ImageView C0;
    public iea D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public t7 H0;
    public t7 I0;
    public t7 J0;
    public t7 K0;
    public s6 L0;
    public zca M0;
    public final int N0;
    public boolean O0;
    public final yp3 P0;
    public String Q0;
    public dp4 R0;
    public final np4 S0;
    public int T0;
    public boolean U0;
    public final gk3 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public e4f b1;
    public final wp0 c0;
    public go0 c1;
    public final FrameLayout d0;
    public final uca e0;
    public final yda f0;
    public final kh3 g0;
    public final eea h0;
    public final vh6 i0;
    public final um9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final yda m0;
    public final vh6 n0;
    public final pn9 o0;
    public final gea p0;
    public final FrameLayout q0;
    public final yda r0;
    public final vh6 s0;
    public final pn9 t0;
    public final zda u0;
    public final kz8 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final yda y0;
    public final vh6 z0;

    public lea(Activity activity, yp3 yp3Var, int i, int i2, int i3, long j, gk3 gk3Var) {
        super(activity, null);
        byte b = 0;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i4 = aee.w0;
        this.N0 = i4;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = yp3Var;
        this.V0 = gk3Var;
        kh3 kh3Var = new kh3();
        this.g0 = kh3Var;
        kh3Var.c = (short) 150;
        kh3Var.e = (short) 350;
        kh3Var.f = (short) 0;
        kh3Var.g = (short) 0;
        kh3Var.d = (short) 0;
        kh3Var.i = new OvershootInterpolator(1.1f);
        kh3Var.o = c93.h;
        fp3 fp3Var = (fp3) this;
        this.h0 = new eea(fp3Var, activity, yp3Var, i, i2, kh3Var, yp3Var.J, yp3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList v3 = yp3Var.v3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < v3.size(); i5 = vsf.f(i5, 1, ((TLRPC.Dialog) v3.get(i5)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        byte b3 = 2;
        uca ucaVar = new uca(b3, activity, fp3Var);
        this.e0 = ucaVar;
        ucaVar.setItemAnimator(this.g0);
        ucaVar.setPivotY(0.0f);
        ucaVar.setClipToPadding(false);
        ucaVar.setAdapter(this.h0);
        ucaVar.setVerticalScrollBarEnabled(true);
        ucaVar.setInstantClick(true);
        ucaVar.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        vh6 vh6Var = new vh6(1, false);
        this.i0 = vh6Var;
        ucaVar.setLayoutManager(vh6Var);
        ucaVar.a2 = true;
        ucaVar.b2 = false;
        ucaVar.setOnScrollListener(new aea(fp3Var, yp3Var, b3));
        byte b4 = 21;
        ucaVar.J0(new bx9(fp3Var, b4));
        np4 np4Var = new np4(this.P0);
        this.S0 = np4Var;
        cw cwVar = np4Var.b;
        cwVar.setClipToPadding(false);
        cwVar.l(new dea(fp3Var, b2));
        cwVar.J0(new bx9(fp3Var, b4));
        np4Var.setUiCallback(this);
        np4Var.setVisibility(8);
        np4Var.setChatPreviewDelegate(gk3Var);
        ht4 ht4Var = new ht4(activity, null);
        ht4Var.setViewType(1);
        yda ydaVar = new yda(fp3Var, activity, ht4Var, b3);
        this.f0 = ydaVar;
        ydaVar.d.setText(oo6.M0(2131747736, null));
        ydaVar.e.setVisibility(8);
        ydaVar.setVisibility(8);
        ydaVar.addView(ht4Var, 0);
        ydaVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(ydaVar);
        frameLayout.addView(ucaVar);
        frameLayout.addView(np4Var);
        ucaVar.setEmptyView(ydaVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        fea feaVar = new fea(fp3Var);
        feaVar.m = false;
        feaVar.C = false;
        c93 c93Var = c93.h;
        feaVar.o(c93Var);
        feaVar.n(350L);
        pn9 pn9Var = new pn9(activity, null);
        this.o0 = pn9Var;
        pn9Var.setItemAnimator(feaVar);
        pn9Var.setPivotY(0.0f);
        pn9Var.setVerticalScrollBarEnabled(true);
        pn9Var.setInstantClick(true);
        pn9Var.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        vh6 vh6Var2 = new vh6(1, false);
        this.n0 = vh6Var2;
        pn9Var.setLayoutManager(vh6Var2);
        pn9Var.a2 = true;
        pn9Var.b2 = false;
        pn9Var.setClipToPadding(false);
        ht4 ht4Var2 = new ht4(activity, null);
        ht4Var2.setViewType(1);
        yda ydaVar2 = new yda(fp3Var, activity, ht4Var2, (byte) 3);
        this.m0 = ydaVar2;
        ydaVar2.d.setText(oo6.M0(2131747736, null));
        ydaVar2.e.setVisibility(8);
        ydaVar2.setVisibility(8);
        ydaVar2.addView(ht4Var2, 0);
        ydaVar2.e(true, false);
        frameLayout2.addView(ydaVar2);
        frameLayout2.addView(pn9Var);
        pn9Var.setEmptyView(ydaVar2);
        gea geaVar = new gea(fp3Var, pn9Var, activity, this.N0, i3, yp3Var);
        this.p0 = geaVar;
        pn9Var.setAdapter(geaVar);
        pn9Var.setOnScrollListener(new aea(fp3Var, yp3Var, (byte) 3));
        pn9Var.J0(new bx9(fp3Var, (byte) 21));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        xda xdaVar = new xda(fp3Var);
        xdaVar.m = false;
        xdaVar.C = false;
        xdaVar.o(c93Var);
        xdaVar.n(350L);
        pn9 pn9Var2 = new pn9(activity, null);
        this.t0 = pn9Var2;
        pn9Var2.setItemAnimator(xdaVar);
        pn9Var2.setPivotY(0.0f);
        pn9Var2.setClipToPadding(false);
        pn9Var2.setVerticalScrollBarEnabled(true);
        pn9Var2.setInstantClick(true);
        pn9Var2.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        vh6 vh6Var3 = new vh6(1, false);
        this.s0 = vh6Var3;
        pn9Var2.setLayoutManager(vh6Var3);
        pn9Var2.a2 = true;
        pn9Var2.b2 = false;
        ht4 ht4Var3 = new ht4(activity, null);
        ht4Var3.setViewType(1);
        yda ydaVar3 = new yda(fp3Var, activity, ht4Var3, b);
        this.r0 = ydaVar3;
        ydaVar3.d.setText(oo6.M0(2131747736, null));
        ydaVar3.e.setVisibility(8);
        ydaVar3.setVisibility(8);
        ydaVar3.addView(ht4Var3, 0);
        ydaVar3.e(true, false);
        frameLayout3.addView(ydaVar3);
        frameLayout3.addView(pn9Var2);
        pn9Var2.setEmptyView(ydaVar3);
        zda zdaVar = new zda(fp3Var, pn9Var2, activity, this.N0, i3);
        this.u0 = zdaVar;
        pn9Var2.setAdapter(zdaVar);
        pn9Var2.setOnScrollListener(new aea(fp3Var, yp3Var, b));
        pn9Var2.J0(new bx9(fp3Var, (byte) 21));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        bea beaVar = new bea(fp3Var);
        beaVar.m = false;
        beaVar.C = false;
        beaVar.o(c93Var);
        beaVar.n(350L);
        pn9 pn9Var3 = new pn9(activity, null);
        this.A0 = pn9Var3;
        pn9Var3.setItemAnimator(beaVar);
        pn9Var3.setPivotY(0.0f);
        byte b5 = 1;
        pn9Var3.setVerticalScrollBarEnabled(true);
        pn9Var3.setInstantClick(true);
        pn9Var3.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        vh6 vh6Var4 = new vh6(1, false);
        this.z0 = vh6Var4;
        pn9Var3.setLayoutManager(vh6Var4);
        pn9Var3.a2 = true;
        pn9Var3.b2 = false;
        pn9Var3.setClipToPadding(false);
        ht4 ht4Var4 = new ht4(activity, null);
        ht4Var4.setViewType(1);
        yda ydaVar4 = new yda(fp3Var, activity, ht4Var4, b5);
        this.y0 = ydaVar4;
        ydaVar4.d.setText(oo6.M0(2131747736, null));
        ydaVar4.e.setVisibility(8);
        ydaVar4.setVisibility(8);
        ydaVar4.addView(ht4Var4, 0);
        ydaVar4.e(true, false);
        frameLayout4.addView(ydaVar4);
        frameLayout4.addView(pn9Var3);
        pn9Var3.setEmptyView(ydaVar4);
        cea ceaVar = new cea(fp3Var, pn9Var3, activity, this.N0);
        this.B0 = ceaVar;
        pn9Var3.setAdapter(ceaVar);
        pn9Var3.setOnScrollListener(new aea(fp3Var, yp3Var, b5));
        pn9Var3.J0(new bx9(fp3Var, (byte) 21));
        this.j0 = new um9(ucaVar, true);
        kz8 kz8Var = new kz8(activity, yp3Var);
        this.v0 = kz8Var;
        qce qceVar = kz8Var.c;
        qceVar.setClipToPadding(false);
        qceVar.l(new dea(fp3Var, b));
        qceVar.J0(new bx9(fp3Var, (byte) 21));
        wp0 wp0Var = new wp0(fp3Var);
        this.c0 = wp0Var;
        setAdapter(wp0Var);
    }

    public static qx1 M(int i, hh7 hh7Var) {
        Bundle bundle = new Bundle();
        long E0 = hh7.E0(hh7Var.k);
        if (cm3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (cm3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat O0 = wp7.w1(k5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", hh7Var.i1());
        return new qx1(bundle);
    }

    public static void Q(FrameLayout frameLayout, pn9 pn9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            pn9Var.y1(0, i, 0, i2);
        } else {
            pn9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pn9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            gne gneVar = this.Q;
            if (gneVar != null && gneVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            eea eeaVar = this.h0;
            if (eeaVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((dq4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                eeaVar.T(i, str);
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
            if (((kea) arrayList2.get(i2)).a == 3 && ((kea) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.N0;
        if (!aee.h(i).p() && !wp7.w1(i).T3()) {
            for (hh7 hh7Var : this.F0.values()) {
                if (hh7Var.I0() != null && hh7Var.I0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        yda ydaVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        yda ydaVar2 = this.f0;
        if (isEmpty) {
            ydaVar2.e.setVisibility(8);
        } else {
            ydaVar2.e.setVisibility(0);
            ydaVar2.e.setText(oo6.a0(null, null, 2131747734, str));
        }
        eea eeaVar = this.h0;
        hp3 hp3Var = eeaVar.Y;
        long a = hp3Var != null ? hp3Var.a() : 0L;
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
            dq4 dq4Var = (dq4) arrayList.get(i2);
            byte b = dq4Var.d;
            if (b == 4) {
                TLObject tLObject = dq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !xg2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) dq4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                bq4 bq4Var = dq4Var.g;
                long j5 = bq4Var.b;
                j4 = bq4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        cea ceaVar = this.B0;
        ceaVar.getClass();
        if (er5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            wp7.w1(this.N0).N0(0L);
            gea geaVar = this.p0;
            pn9 pn9Var = geaVar.d;
            ArrayList arrayList2 = geaVar.W;
            ArrayList arrayList3 = geaVar.X;
            ArrayList arrayList4 = geaVar.Y;
            ag3 ag3Var = geaVar.i0;
            geaVar.X();
            if (!TextUtils.equals(str, geaVar.h0)) {
                geaVar.h0 = str;
                an.r(ag3Var);
                boolean isEmpty2 = TextUtils.isEmpty(geaVar.h0);
                ArrayList arrayList5 = geaVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    geaVar.O(true);
                    geaVar.g0++;
                    z5 = false;
                    geaVar.c0 = false;
                    geaVar.d0 = false;
                    geaVar.e0 = false;
                    geaVar.f0 = 0;
                    if (pn9Var != null) {
                        pn9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    an.i3(ag3Var, 1000L);
                    geaVar.c0 = true;
                    geaVar.d0 = true;
                    geaVar.O(true);
                    if (pn9Var != null) {
                        z5 = false;
                        pn9Var.B0(0);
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
            zda zdaVar = this.u0;
            pn9 pn9Var2 = zdaVar.d;
            mq3 mq3Var = zdaVar.l0;
            if (TextUtils.equals(str, zdaVar.k0)) {
                z4 = false;
            } else {
                zdaVar.k0 = str;
                an.r(mq3Var);
                boolean isEmpty3 = TextUtils.isEmpty(zdaVar.k0);
                ArrayList arrayList6 = zdaVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    zdaVar.O(true);
                    zdaVar.j0++;
                    z4 = false;
                    zdaVar.f0 = false;
                    zdaVar.g0 = false;
                    zdaVar.h0 = false;
                    zdaVar.i0 = 0;
                    if (pn9Var2 != null) {
                        pn9Var2.B0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    an.i3(mq3Var, 1000L);
                    zdaVar.f0 = true;
                    zdaVar.g0 = true;
                    zdaVar.O(true);
                    if (pn9Var2 != null) {
                        pn9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z4);
            if (TextUtils.isEmpty(str)) {
                zdaVar.W();
                return;
            }
            return;
        }
        kz8 kz8Var = this.v0;
        if (view == kz8Var) {
            qce qceVar = kz8Var.c;
            ArrayList arrayList7 = kz8Var.n;
            if (TextUtils.equals(kz8Var.x, str)) {
                return;
            }
            if (kz8Var.O >= 0) {
                ConnectionsManager.getInstance(kz8Var.b).cancelRequest(kz8Var.O, true);
                kz8Var.O = -1;
            }
            kz8Var.w = false;
            kz8Var.L.setLoading(false);
            kz8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                kz8Var.r = 0;
                z3 = true;
                kz8Var.P++;
                kz8Var.s = false;
                arrayList7.clear();
                kz8Var.a(false);
            } else {
                z3 = true;
                kz8Var.b(str);
                kz8Var.r = 0;
                kz8Var.P++;
                kz8Var.s = false;
                arrayList7.clear();
            }
            kz8Var.d();
            qceVar.B0(0);
            qceVar.j3.O(z3);
            return;
        }
        if (view == this.x0) {
            if (er5.Y(str, null) != null) {
                if (z) {
                    this.z0.g1(0, 0);
                }
                ceaVar.Z(str);
                this.y0.b(this.T0, false);
                return;
            }
            return;
        }
        if (view != this.d0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof np4) {
                np4 np4Var = (np4) view;
                np4Var.setUseFromUserAsAvatar(a != 0);
                np4Var.c.b(this.T0, false);
                np4Var.h(j2, this.Y0, j6, j7, fq4.n3[((kea) ((ArrayList) this.c0.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof zca) {
                zca zcaVar = (zca) view;
                zcaVar.a.b(this.T0, false);
                zcaVar.O = str;
                zcaVar.d(false);
                return;
            }
            return;
        }
        np4 np4Var2 = this.S0;
        if (!(j2 == 0 && this.Y0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            np4Var2.setTag(1);
            np4Var2.i(this.R0, false);
            np4Var2.animate().setListener(null).cancel();
            if (z) {
                np4Var2.setVisibility(0);
                np4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (np4Var2.getVisibility() != 0) {
                    np4Var2.setVisibility(0);
                    np4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                np4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            ydaVar = ydaVar2;
            this.S0.h(j2, this.Y0, j3, j4, null, i3, str, z2);
            ydaVar.setVisibility(8);
        } else {
            this.O0 = false;
            eeaVar.T(i3, str);
            eeaVar.E0 = this.R0;
            np4Var2.animate().setListener(null).cancel();
            np4Var2.i(null, false);
            if (z) {
                ydaVar2.e(!(eeaVar.H0 > 0), false);
                ydaVar2.e(eeaVar.H0 > 0, false);
            } else if (!eeaVar.M()) {
                ydaVar2.e(eeaVar.H0 > 0, true);
            }
            if (z) {
                np4Var2.setVisibility(8);
            } else if (np4Var2.getVisibility() != 8) {
                np4Var2.animate().alpha(0.0f).setListener(new f49((Object) this, (byte) 15)).setDuration(150L).start();
            }
            np4Var2.setTag(null);
            ydaVar = ydaVar2;
        }
        ydaVar.b(this.T0, false);
        np4Var2.c.b(this.T0, false);
    }

    public final void R(boolean z) {
        on9 on9Var;
        on9 on9Var2;
        on9 on9Var3;
        hp3 hp3Var;
        if (this.E0 != z) {
            yp3 yp3Var = this.P0;
            if (z) {
                if (yp3Var.getActionBar().D()) {
                    return;
                }
                if (!yp3Var.getActionBar().e("search_view_pager")) {
                    this.L0 = yp3Var.getActionBar().v("search_view_pager");
                    if (yp3Var.a0) {
                        ImageView imageView = new ImageView(getContext());
                        this.C0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.C0.setImageDrawable(new yf0(true));
                        hrd.s(this.C0, fqd.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.C0;
                        int i = fqd.t8;
                        hrd.R(imageView2, fqd.d0(fqd.v0(null, i, false), 1, -1), null, hrd.M(i), null);
                        this.C0.setOnClickListener(new py8(this, (byte) 24));
                        this.L0.addView(this.C0, hyg.p(54, 54, 0.0f, 16));
                    }
                    iea ieaVar = new iea(this.L0.getContext());
                    this.D0 = ieaVar;
                    ieaVar.setTextSize(18);
                    this.D0.setTypeface(an.o());
                    iea ieaVar2 = this.D0;
                    int i2 = fqd.s8;
                    ku9 ku9Var = new ku9((byte) 28);
                    ku9 ku9Var2 = new ku9((byte) 29);
                    int P = hrd.P(i2, -1, 0, 0.0f, null);
                    ku9Var2.d(P, ieaVar2);
                    brd w = hrd.w(101, ieaVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = ku9Var;
                    w.o = ku9Var2;
                    w.m = false;
                    w.g = P;
                    this.L0.addView(this.D0, hyg.m(1.0f, 0, -1, yp3Var.a0 ? 18 : 72, 0, 0));
                    this.D0.setOnTouchListener(new p72((byte) 19));
                    t7 g = this.L0.g(203, R.drawable.avd_speed, an.M(54.0f), oo6.M0(2131754796, null));
                    this.H0 = g;
                    if (g.getIconView() != null) {
                        hrd.s(this.H0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.I0 = this.L0.g(q28.d3, R.drawable.msg_message, an.M(54.0f), oo6.M0(2131754873, null));
                    this.J0 = this.L0.g(q28.e3, R.drawable.msg_forward, an.M(54.0f), oo6.M0(2131750505, null));
                    this.K0 = this.L0.g(q28.f3, R.drawable.msg_delete, an.M(54.0f), oo6.M0(2131751521, null));
                }
            }
            if (this.D0 != null) {
                eea eeaVar = this.h0;
                ((ViewGroup.MarginLayoutParams) this.D0.getLayoutParams()).leftMargin = an.M((yp3Var.a0 ? 18 : 72) + (eeaVar != null && (hp3Var = eeaVar.Y) != null && (hp3Var.a() > 0L ? 1 : (hp3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                iea ieaVar3 = this.D0;
                ieaVar3.setLayoutParams(ieaVar3.getLayoutParams());
            }
            if (yp3Var.getActionBar().getBackButton() != null && (yp3Var.getActionBar().getBackButton().getDrawable() instanceof ve7)) {
                yf0 yf0Var = new yf0(false);
                yp3Var.getActionBar().setBackButtonDrawable(yf0Var);
                yf0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                an.x1(yp3Var.getParentActivity().getCurrentFocus());
                yp3Var.getActionBar().W(null, null);
                this.D0.a(hashMap.size(), false);
                this.H0.setVisibility(O() ? 0 : 8);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            yp3Var.getActionBar().C();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof np4) && (on9Var3 = ((np4) getChildAt(i3)).d) != null) {
                    on9Var3.f();
                }
                if (getChildAt(i3) instanceof zca) {
                    ((zca) getChildAt(i3)).d(true);
                }
            }
            np4 np4Var = this.S0;
            if (np4Var != null && (on9Var2 = np4Var.d) != null) {
                on9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof np4) && (on9Var = ((np4) view).d) != null) {
                    on9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        m(false);
        gne gneVar = this.Q;
        if (gneVar != null) {
            gneVar.b();
        }
    }

    @Override // yu5
    public final void a(mxb mxbVar, RectF rectF) {
        mxbVar.b = true;
    }

    @Override // mp4
    public final boolean b(fp4 fp4Var) {
        return this.F0.containsKey(fp4Var);
    }

    @Override // mp4
    public final void c() {
        R(true);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.l3;
        gea geaVar = this.p0;
        if (i == i3) {
            this.m0.e(wp7.w1(this.N0).N0(0L) != null, true);
            geaVar.X();
            geaVar.O(true);
            return;
        }
        if (i == q28.A1 || i == q28.r) {
            geaVar.X();
            geaVar.O(true);
        } else {
            if (i == q28.X0) {
                this.u0.O(true);
                return;
            }
            if (i == q28.G5) {
                Object obj = objArr[0];
                cea ceaVar = this.B0;
                if (obj == ceaVar.W) {
                    ceaVar.O(true);
                }
            }
        }
    }

    @Override // yu5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                pn9 pn9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        pn9Var = this.e0;
                    } else if (view == this.l0) {
                        pn9Var = this.o0;
                    } else if (view == this.q0) {
                        pn9Var = this.t0;
                    } else if (view == this.x0) {
                        pn9Var = this.A0;
                    } else {
                        zca zcaVar = this.M0;
                        if (view == zcaVar) {
                            pn9Var = zcaVar.b;
                        } else {
                            kz8 kz8Var = this.v0;
                            if (view == kz8Var) {
                                pn9Var = kz8Var.c;
                            } else if (view instanceof np4) {
                                pn9Var = ((np4) view).b;
                            }
                        }
                    }
                }
                if (pn9Var != null) {
                    rn0.a(pn9Var, canvas, rectF, pn9Var, this);
                }
                if (view == frameLayout) {
                    np4 np4Var = this.S0;
                    if (np4Var.getVisibility() == 0) {
                        cw cwVar = np4Var.b;
                        rn0.a(cwVar, canvas, rectF, cwVar, this);
                    }
                }
            }
        }
    }

    public s6 getActionMode() {
        return this.L0;
    }

    public ArrayList<dq4> getCurrentSearchFilters() {
        return this.G0;
    }

    public zca getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override // qne
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.H0;
    }

    public pne getTabsView() {
        return this.Q;
    }

    @Override // mp4
    public final void l(hh7 hh7Var, View view, int i) {
        boolean z;
        fp4 fp4Var = new fp4(hh7Var.i1(), hh7.E0(hh7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(fp4Var)) {
            hashMap.remove(fp4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(fp4Var, hh7Var);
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
                    hrd.x(this, animatedVectorDrawable, fqd.s8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((hh7) hashMap.get((fp4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.K0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof rwa) {
            ((rwa) view).b(hashMap.containsKey(fp4Var), true);
            return;
        }
        if (view instanceof x0b) {
            ((x0b) view).b(i, hashMap.containsKey(fp4Var), true);
            return;
        }
        if (view instanceof uwa) {
            ((uwa) view).f(hashMap.containsKey(fp4Var), true);
            return;
        }
        if (view instanceof nwa) {
            ((nwa) view).e(hashMap.containsKey(fp4Var), true);
        } else if (view instanceof k13) {
            ((k13) view).c(hashMap.containsKey(fp4Var), true);
        } else if (view instanceof ul3) {
            ((ul3) view).a0(hashMap.containsKey(fp4Var), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e4f e4fVar = this.b1;
        if (e4fVar != null) {
            e4fVar.a();
            this.b1 = null;
        }
        e4f e4fVar2 = new e4f(q28.f(this.N0), this);
        e4fVar2.b(q28.l3);
        e4fVar2.b(q28.A1);
        e4fVar2.b(q28.r);
        e4fVar2.b(q28.X0);
        e4fVar2.b(q28.G5);
        this.b1 = e4fVar2;
        this.k0 = true;
        gea geaVar = this.p0;
        if (geaVar != null) {
            geaVar.O(false);
        }
        zda zdaVar = this.u0;
        if (zdaVar != null) {
            zdaVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        e4f e4fVar = this.b1;
        if (e4fVar != null) {
            e4fVar.a();
            this.b1 = null;
        }
    }

    @Override // mp4
    public final void p(hh7 hh7Var) {
        this.P0.presentFragment(M(this.N0, hh7Var));
        R(false);
    }

    @Override // qne
    public final void q() {
        this.P0.L3();
    }

    @Override // qne
    public final void s(View view, View view2, int i, int i2) {
        eea eeaVar = this.h0;
        np4 np4Var = this.S0;
        if (i == 0) {
            if (np4Var.getVisibility() == 0) {
                np4Var.i(this.R0, false);
                eeaVar.E0 = null;
            } else {
                np4Var.i(null, false);
                dp4 dp4Var = this.R0;
                eeaVar.E0 = dp4Var;
                if (dp4Var != null) {
                    ((en3) dp4Var).i(false, null, eeaVar.C0, eeaVar.D0);
                }
            }
        } else if (view instanceof np4) {
            ((np4) view).i(this.R0, i2 == 0 && np4Var.getVisibility() != 0);
        }
        if (view2 instanceof np4) {
            ((np4) view2).i(null, false);
        } else {
            eeaVar.E0 = null;
            np4Var.i(null, false);
        }
    }

    public void setBlurredBackgroundDrawableFactory(go0 go0Var) {
        this.c1 = go0Var;
    }

    public void setFilteredSearchViewDelegate(dp4 dp4Var) {
        this.R0 = dp4Var;
    }

    public void setKeyboardHeight(int i) {
        this.T0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof np4) {
                ((np4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof zca) {
                ((zca) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.l0) {
                this.m0.b(i, z);
            }
        }
    }

    @Override // qne
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        gne gneVar = this.Q;
        if (gneVar != null) {
            gneVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // mp4
    public final boolean z() {
        return this.E0;
    }
}
