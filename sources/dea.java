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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class dea extends p3d implements oo4, r18, cu5 {
    public final bn9 A0;
    public final uda B0;
    public ImageView C0;
    public aea D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public t7 H0;
    public t7 I0;
    public t7 J0;
    public t7 K0;
    public s6 L0;
    public rca M0;
    public final int N0;
    public boolean O0;
    public final bp3 P0;
    public String Q0;
    public fo4 R0;
    public final po4 S0;
    public int T0;
    public boolean U0;
    public final uu6 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public zpa b1;
    public final ap0 c0;
    public jn0 c1;
    public final FrameLayout d0;
    public final mca e0;
    public final qda f0;
    public final pg3 g0;
    public final wda h0;
    public final ug6 i0;
    public final fm9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final qda m0;
    public final ug6 n0;
    public final bn9 o0;
    public final yda p0;
    public final FrameLayout q0;
    public final qda r0;
    public final ug6 s0;
    public final bn9 t0;
    public final rda u0;
    public final az8 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final qda y0;
    public final ug6 z0;

    public dea(Activity activity, bp3 bp3Var, int i, int i2, int i3, long j, uu6 uu6Var) {
        super(activity, null);
        byte b = 0;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i4 = ztc.w0;
        this.N0 = i4;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = bp3Var;
        this.V0 = uu6Var;
        pg3 pg3Var = new pg3();
        this.g0 = pg3Var;
        pg3Var.c = (short) 150;
        pg3Var.e = (short) 350;
        pg3Var.f = (short) 0;
        pg3Var.g = (short) 0;
        pg3Var.d = (short) 0;
        pg3Var.i = new OvershootInterpolator(1.1f);
        pg3Var.o = i83.h;
        io3 io3Var = (io3) this;
        this.h0 = new wda(io3Var, activity, bp3Var, i, i2, pg3Var, bp3Var.J, bp3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList v3 = bp3Var.v3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < v3.size(); i5 = mke.f(i5, 1, ((TLRPC.Dialog) v3.get(i5)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        byte b3 = 2;
        mca mcaVar = new mca(b3, activity, io3Var);
        this.e0 = mcaVar;
        mcaVar.setItemAnimator(this.g0);
        mcaVar.setPivotY(0.0f);
        mcaVar.setClipToPadding(false);
        mcaVar.setAdapter(this.h0);
        mcaVar.setVerticalScrollBarEnabled(true);
        mcaVar.setInstantClick(true);
        mcaVar.setVerticalScrollbarPosition(on6.a0 ? 1 : 2);
        ug6 ug6Var = new ug6(1, false);
        this.i0 = ug6Var;
        mcaVar.setLayoutManager(ug6Var);
        mcaVar.a2 = true;
        mcaVar.b2 = false;
        mcaVar.setOnScrollListener(new sda(io3Var, bp3Var, b3));
        byte b4 = 17;
        mcaVar.J0(new w0a(io3Var, b4));
        po4 po4Var = new po4(this.P0);
        this.S0 = po4Var;
        ev evVar = po4Var.b;
        evVar.setClipToPadding(false);
        evVar.l(new vda(io3Var, b2));
        evVar.J0(new w0a(io3Var, b4));
        po4Var.setUiCallback(this);
        po4Var.setVisibility(8);
        po4Var.setChatPreviewDelegate(uu6Var);
        js4 js4Var = new js4(activity, null);
        js4Var.setViewType(1);
        qda qdaVar = new qda(io3Var, activity, js4Var, b3);
        this.f0 = qdaVar;
        qdaVar.d.setText(on6.M0(2131747777, null));
        qdaVar.e.setVisibility(8);
        qdaVar.setVisibility(8);
        qdaVar.addView(js4Var, 0);
        qdaVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(qdaVar);
        frameLayout.addView(mcaVar);
        frameLayout.addView(po4Var);
        mcaVar.setEmptyView(qdaVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        xda xdaVar = new xda(io3Var);
        xdaVar.m = false;
        xdaVar.C = false;
        i83 i83Var = i83.h;
        xdaVar.o(i83Var);
        xdaVar.n(350L);
        bn9 bn9Var = new bn9(activity, null);
        this.o0 = bn9Var;
        bn9Var.setItemAnimator(xdaVar);
        bn9Var.setPivotY(0.0f);
        bn9Var.setVerticalScrollBarEnabled(true);
        bn9Var.setInstantClick(true);
        bn9Var.setVerticalScrollbarPosition(on6.a0 ? 1 : 2);
        ug6 ug6Var2 = new ug6(1, false);
        this.n0 = ug6Var2;
        bn9Var.setLayoutManager(ug6Var2);
        bn9Var.a2 = true;
        bn9Var.b2 = false;
        bn9Var.setClipToPadding(false);
        js4 js4Var2 = new js4(activity, null);
        js4Var2.setViewType(1);
        qda qdaVar2 = new qda(io3Var, activity, js4Var2, (byte) 3);
        this.m0 = qdaVar2;
        qdaVar2.d.setText(on6.M0(2131747777, null));
        qdaVar2.e.setVisibility(8);
        qdaVar2.setVisibility(8);
        qdaVar2.addView(js4Var2, 0);
        qdaVar2.e(true, false);
        frameLayout2.addView(qdaVar2);
        frameLayout2.addView(bn9Var);
        bn9Var.setEmptyView(qdaVar2);
        yda ydaVar = new yda(io3Var, bn9Var, activity, this.N0, i3, bp3Var);
        this.p0 = ydaVar;
        bn9Var.setAdapter(ydaVar);
        bn9Var.setOnScrollListener(new sda(io3Var, bp3Var, (byte) 3));
        bn9Var.J0(new w0a(io3Var, (byte) 17));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        pda pdaVar = new pda(io3Var);
        pdaVar.m = false;
        pdaVar.C = false;
        pdaVar.o(i83Var);
        pdaVar.n(350L);
        bn9 bn9Var2 = new bn9(activity, null);
        this.t0 = bn9Var2;
        bn9Var2.setItemAnimator(pdaVar);
        bn9Var2.setPivotY(0.0f);
        bn9Var2.setClipToPadding(false);
        bn9Var2.setVerticalScrollBarEnabled(true);
        bn9Var2.setInstantClick(true);
        bn9Var2.setVerticalScrollbarPosition(on6.a0 ? 1 : 2);
        ug6 ug6Var3 = new ug6(1, false);
        this.s0 = ug6Var3;
        bn9Var2.setLayoutManager(ug6Var3);
        bn9Var2.a2 = true;
        bn9Var2.b2 = false;
        js4 js4Var3 = new js4(activity, null);
        js4Var3.setViewType(1);
        qda qdaVar3 = new qda(io3Var, activity, js4Var3, b);
        this.r0 = qdaVar3;
        qdaVar3.d.setText(on6.M0(2131747777, null));
        qdaVar3.e.setVisibility(8);
        qdaVar3.setVisibility(8);
        qdaVar3.addView(js4Var3, 0);
        qdaVar3.e(true, false);
        frameLayout3.addView(qdaVar3);
        frameLayout3.addView(bn9Var2);
        bn9Var2.setEmptyView(qdaVar3);
        rda rdaVar = new rda(io3Var, bn9Var2, activity, this.N0, i3);
        this.u0 = rdaVar;
        bn9Var2.setAdapter(rdaVar);
        bn9Var2.setOnScrollListener(new sda(io3Var, bp3Var, b));
        bn9Var2.J0(new w0a(io3Var, (byte) 17));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        tda tdaVar = new tda(io3Var);
        tdaVar.m = false;
        tdaVar.C = false;
        tdaVar.o(i83Var);
        tdaVar.n(350L);
        bn9 bn9Var3 = new bn9(activity, null);
        this.A0 = bn9Var3;
        bn9Var3.setItemAnimator(tdaVar);
        bn9Var3.setPivotY(0.0f);
        byte b5 = 1;
        bn9Var3.setVerticalScrollBarEnabled(true);
        bn9Var3.setInstantClick(true);
        bn9Var3.setVerticalScrollbarPosition(on6.a0 ? 1 : 2);
        ug6 ug6Var4 = new ug6(1, false);
        this.z0 = ug6Var4;
        bn9Var3.setLayoutManager(ug6Var4);
        bn9Var3.a2 = true;
        bn9Var3.b2 = false;
        bn9Var3.setClipToPadding(false);
        js4 js4Var4 = new js4(activity, null);
        js4Var4.setViewType(1);
        qda qdaVar4 = new qda(io3Var, activity, js4Var4, b5);
        this.y0 = qdaVar4;
        qdaVar4.d.setText(on6.M0(2131747777, null));
        qdaVar4.e.setVisibility(8);
        qdaVar4.setVisibility(8);
        qdaVar4.addView(js4Var4, 0);
        qdaVar4.e(true, false);
        frameLayout4.addView(qdaVar4);
        frameLayout4.addView(bn9Var3);
        bn9Var3.setEmptyView(qdaVar4);
        uda udaVar = new uda(io3Var, bn9Var3, activity, this.N0);
        this.B0 = udaVar;
        bn9Var3.setAdapter(udaVar);
        bn9Var3.setOnScrollListener(new sda(io3Var, bp3Var, b5));
        bn9Var3.J0(new w0a(io3Var, (byte) 17));
        this.j0 = new fm9(mcaVar, true);
        az8 az8Var = new az8(activity, bp3Var);
        this.v0 = az8Var;
        qsc qscVar = az8Var.c;
        qscVar.setClipToPadding(false);
        qscVar.l(new vda(io3Var, b));
        qscVar.J0(new w0a(io3Var, (byte) 17));
        ap0 ap0Var = new ap0(io3Var);
        this.c0 = ap0Var;
        setAdapter(ap0Var);
    }

    public static zw1 M(int i, ug7 ug7Var) {
        Bundle bundle = new Bundle();
        long B0 = ug7.B0(ug7Var.k);
        if (gl3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (gl3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ep7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", ug7Var.f1());
        return new zw1(bundle);
    }

    public static void Q(FrameLayout frameLayout, bn9 bn9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            bn9Var.x1(0, i, 0, i2);
        } else {
            bn9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bn9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            f3d f3dVar = this.Q;
            if (f3dVar != null && f3dVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            wda wdaVar = this.h0;
            if (wdaVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((hp4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                wdaVar.T(i, str);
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
            if (((cea) arrayList2.get(i2)).a == 3 && ((cea) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.N0;
        if (!ztc.h(i).p() && !ep7.s1(i).N3()) {
            for (ug7 ug7Var : this.F0.values()) {
                if (ug7Var.F0() != null && ug7Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        qda qdaVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        qda qdaVar2 = this.f0;
        if (isEmpty) {
            qdaVar2.e.setVisibility(8);
        } else {
            qdaVar2.e.setVisibility(0);
            qdaVar2.e.setText(on6.a0(null, null, 2131747775, str));
        }
        wda wdaVar = this.h0;
        ko3 ko3Var = wdaVar.Y;
        long a = ko3Var != null ? ko3Var.a() : 0L;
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
            hp4 hp4Var = (hp4) arrayList.get(i2);
            byte b = hp4Var.d;
            if (b == 4) {
                TLObject tLObject = hp4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !dg2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) hp4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                fp4 fp4Var = hp4Var.g;
                long j5 = fp4Var.b;
                j4 = fp4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        uda udaVar = this.B0;
        udaVar.getClass();
        if (iq5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            ep7.s1(this.N0).L0(0L);
            yda ydaVar = this.p0;
            bn9 bn9Var = ydaVar.d;
            ArrayList arrayList2 = ydaVar.W;
            ArrayList arrayList3 = ydaVar.X;
            ArrayList arrayList4 = ydaVar.Y;
            pi3 pi3Var = ydaVar.i0;
            ydaVar.X();
            if (!TextUtils.equals(str, ydaVar.h0)) {
                ydaVar.h0 = str;
                cm.r(pi3Var);
                boolean isEmpty2 = TextUtils.isEmpty(ydaVar.h0);
                ArrayList arrayList5 = ydaVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    ydaVar.O(true);
                    ydaVar.g0++;
                    z5 = false;
                    ydaVar.c0 = false;
                    ydaVar.d0 = false;
                    ydaVar.e0 = false;
                    ydaVar.f0 = 0;
                    if (bn9Var != null) {
                        bn9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    cm.g3(pi3Var, 1000L);
                    ydaVar.c0 = true;
                    ydaVar.d0 = true;
                    ydaVar.O(true);
                    if (bn9Var != null) {
                        z5 = false;
                        bn9Var.B0(0);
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
            rda rdaVar = this.u0;
            bn9 bn9Var2 = rdaVar.d;
            op3 op3Var = rdaVar.l0;
            if (TextUtils.equals(str, rdaVar.k0)) {
                z4 = false;
            } else {
                rdaVar.k0 = str;
                cm.r(op3Var);
                boolean isEmpty3 = TextUtils.isEmpty(rdaVar.k0);
                ArrayList arrayList6 = rdaVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    rdaVar.O(true);
                    rdaVar.j0++;
                    z4 = false;
                    rdaVar.f0 = false;
                    rdaVar.g0 = false;
                    rdaVar.h0 = false;
                    rdaVar.i0 = 0;
                    if (bn9Var2 != null) {
                        bn9Var2.B0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    cm.g3(op3Var, 1000L);
                    rdaVar.f0 = true;
                    rdaVar.g0 = true;
                    rdaVar.O(true);
                    if (bn9Var2 != null) {
                        bn9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z4);
            if (TextUtils.isEmpty(str)) {
                rdaVar.W();
                return;
            }
            return;
        }
        az8 az8Var = this.v0;
        if (view == az8Var) {
            qsc qscVar = az8Var.c;
            ArrayList arrayList7 = az8Var.n;
            if (TextUtils.equals(az8Var.x, str)) {
                return;
            }
            if (az8Var.O >= 0) {
                ConnectionsManager.getInstance(az8Var.b).cancelRequest(az8Var.O, true);
                az8Var.O = -1;
            }
            az8Var.w = false;
            az8Var.L.setLoading(false);
            az8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                az8Var.r = 0;
                z3 = true;
                az8Var.P++;
                az8Var.s = false;
                arrayList7.clear();
                az8Var.a(false);
            } else {
                z3 = true;
                az8Var.b(str);
                az8Var.r = 0;
                az8Var.P++;
                az8Var.s = false;
                arrayList7.clear();
            }
            az8Var.d();
            qscVar.B0(0);
            qscVar.k3.O(z3);
            return;
        }
        if (view == this.x0) {
            if (iq5.Y(str, null) != null) {
                if (z) {
                    this.z0.g1(0, 0);
                }
                udaVar.Z(str);
                this.y0.b(this.T0, false);
                return;
            }
            return;
        }
        if (view != this.d0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof po4) {
                po4 po4Var = (po4) view;
                po4Var.setUseFromUserAsAvatar(a != 0);
                po4Var.c.b(this.T0, false);
                po4Var.h(j2, this.Y0, j6, j7, jp4.o3[((cea) ((ArrayList) this.c0.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof rca) {
                rca rcaVar = (rca) view;
                rcaVar.a.b(this.T0, false);
                rcaVar.O = str;
                rcaVar.d(false);
                return;
            }
            return;
        }
        po4 po4Var2 = this.S0;
        if (!(j2 == 0 && this.Y0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            po4Var2.setTag(1);
            po4Var2.i(this.R0, false);
            po4Var2.animate().setListener(null).cancel();
            if (z) {
                po4Var2.setVisibility(0);
                po4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (po4Var2.getVisibility() != 0) {
                    po4Var2.setVisibility(0);
                    po4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                po4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            qdaVar = qdaVar2;
            this.S0.h(j2, this.Y0, j3, j4, null, i3, str, z2);
            qdaVar.setVisibility(8);
        } else {
            this.O0 = false;
            wdaVar.T(i3, str);
            wdaVar.E0 = this.R0;
            po4Var2.animate().setListener(null).cancel();
            po4Var2.i(null, false);
            if (z) {
                qdaVar2.e(!(wdaVar.H0 > 0), false);
                qdaVar2.e(wdaVar.H0 > 0, false);
            } else if (!wdaVar.M()) {
                qdaVar2.e(wdaVar.H0 > 0, true);
            }
            if (z) {
                po4Var2.setVisibility(8);
            } else if (po4Var2.getVisibility() != 8) {
                po4Var2.animate().alpha(0.0f).setListener(new t79((Object) this, (byte) 12)).setDuration(150L).start();
            }
            po4Var2.setTag(null);
            qdaVar = qdaVar2;
        }
        qdaVar.b(this.T0, false);
        po4Var2.c.b(this.T0, false);
    }

    public final void R(boolean z) {
        an9 an9Var;
        an9 an9Var2;
        an9 an9Var3;
        ko3 ko3Var;
        if (this.E0 != z) {
            bp3 bp3Var = this.P0;
            if (z) {
                if (bp3Var.getActionBar().B()) {
                    return;
                }
                if (!bp3Var.getActionBar().d("search_view_pager")) {
                    this.L0 = bp3Var.getActionBar().t("search_view_pager");
                    if (bp3Var.a0) {
                        ImageView imageView = new ImageView(getContext());
                        this.C0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.C0.setImageDrawable(new af0(true));
                        m7c.s(this.C0, j6c.s8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.C0;
                        int i = j6c.t8;
                        m7c.R(imageView2, j6c.c0(j6c.v0(null, i, false), 1, -1), null, m7c.M(i), null);
                        this.C0.setOnClickListener(new b19(this, (byte) 22));
                        this.L0.addView(this.C0, zdf.p(54, 54, 0.0f, 16));
                    }
                    aea aeaVar = new aea(this.L0.getContext());
                    this.D0 = aeaVar;
                    aeaVar.setTextSize(18);
                    this.D0.setTypeface(cm.o());
                    aea aeaVar2 = this.D0;
                    int i2 = j6c.s8;
                    xt9 xt9Var = new xt9((byte) 28);
                    xt9 xt9Var2 = new xt9((byte) 29);
                    int P = m7c.P(i2, -1, 0, 0.0f, null);
                    xt9Var2.d(P, aeaVar2);
                    g7c w = m7c.w(101, aeaVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = xt9Var;
                    w.o = xt9Var2;
                    w.m = false;
                    w.g = P;
                    this.L0.addView(this.D0, zdf.m(1.0f, 0, -1, bp3Var.a0 ? 18 : 72, 0, 0));
                    this.D0.setOnTouchListener(new a72((byte) 19));
                    t7 g = this.L0.g(203, R.drawable.avd_speed, cm.M(54.0f), on6.M0(2131754796, null));
                    this.H0 = g;
                    if (g.getIconView() != null) {
                        m7c.s(this.H0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.I0 = this.L0.g(v18.d3, R.drawable.msg_message, cm.M(54.0f), on6.M0(2131754873, null));
                    this.J0 = this.L0.g(v18.e3, R.drawable.msg_forward, cm.M(54.0f), on6.M0(2131750541, null));
                    this.K0 = this.L0.g(v18.f3, R.drawable.msg_delete, cm.M(54.0f), on6.M0(2131751557, null));
                }
            }
            if (this.D0 != null) {
                wda wdaVar = this.h0;
                ((ViewGroup.MarginLayoutParams) this.D0.getLayoutParams()).leftMargin = cm.M((bp3Var.a0 ? 18 : 72) + (wdaVar != null && (ko3Var = wdaVar.Y) != null && (ko3Var.a() > 0L ? 1 : (ko3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                aea aeaVar3 = this.D0;
                aeaVar3.setLayoutParams(aeaVar3.getLayoutParams());
            }
            if (bp3Var.getActionBar().getBackButton() != null && (bp3Var.getActionBar().getBackButton().getDrawable() instanceof fe7)) {
                af0 af0Var = new af0(false);
                bp3Var.getActionBar().setBackButtonDrawable(af0Var);
                af0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                cm.w1(bp3Var.getParentActivity().getCurrentFocus());
                bp3Var.getActionBar().U(null, null);
                this.D0.a(hashMap.size(), false);
                this.H0.setVisibility(O() ? 0 : 8);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            bp3Var.getActionBar().A();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof po4) && (an9Var3 = ((po4) getChildAt(i3)).d) != null) {
                    an9Var3.f();
                }
                if (getChildAt(i3) instanceof rca) {
                    ((rca) getChildAt(i3)).d(true);
                }
            }
            po4 po4Var = this.S0;
            if (po4Var != null && (an9Var2 = po4Var.d) != null) {
                an9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof po4) && (an9Var = ((po4) view).d) != null) {
                    an9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        o(false);
        f3d f3dVar = this.Q;
        if (f3dVar != null) {
            f3dVar.b();
        }
    }

    @Override // cu5
    public final void a(xwb xwbVar, RectF rectF) {
        xwbVar.b = true;
    }

    @Override // oo4
    public final boolean b(ho4 ho4Var) {
        return this.F0.containsKey(ho4Var);
    }

    @Override // oo4
    public final void c() {
        R(true);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.i3;
        yda ydaVar = this.p0;
        if (i == i3) {
            this.m0.e(ep7.s1(this.N0).L0(0L) != null, true);
            ydaVar.X();
            ydaVar.O(true);
            return;
        }
        if (i == v18.A1 || i == v18.r) {
            ydaVar.X();
            ydaVar.O(true);
        } else {
            if (i == v18.X0) {
                this.u0.O(true);
                return;
            }
            if (i == v18.C5) {
                Object obj = objArr[0];
                uda udaVar = this.B0;
                if (obj == udaVar.W) {
                    udaVar.O(true);
                }
            }
        }
    }

    @Override // cu5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                bn9 bn9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        bn9Var = this.e0;
                    } else if (view == this.l0) {
                        bn9Var = this.o0;
                    } else if (view == this.q0) {
                        bn9Var = this.t0;
                    } else if (view == this.x0) {
                        bn9Var = this.A0;
                    } else {
                        rca rcaVar = this.M0;
                        if (view == rcaVar) {
                            bn9Var = rcaVar.b;
                        } else {
                            az8 az8Var = this.v0;
                            if (view == az8Var) {
                                bn9Var = az8Var.c;
                            } else if (view instanceof po4) {
                                bn9Var = ((po4) view).b;
                            }
                        }
                    }
                }
                if (bn9Var != null) {
                    um0.a(bn9Var, canvas, rectF, bn9Var, this);
                }
                if (view == frameLayout) {
                    po4 po4Var = this.S0;
                    if (po4Var.getVisibility() == 0) {
                        ev evVar = po4Var.b;
                        um0.a(evVar, canvas, rectF, evVar, this);
                    }
                }
            }
        }
    }

    @Override // oo4
    public final void g(ug7 ug7Var, View view, int i) {
        boolean z;
        ho4 ho4Var = new ho4(ug7Var.f1(), ug7.B0(ug7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(ho4Var)) {
            hashMap.remove(ho4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(ho4Var, ug7Var);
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
                    m7c.x(this, animatedVectorDrawable, j6c.s8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((ug7) hashMap.get((ho4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.K0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof jwa) {
            ((jwa) view).b(hashMap.containsKey(ho4Var), true);
            return;
        }
        if (view instanceof q0b) {
            ((q0b) view).b(i, hashMap.containsKey(ho4Var), true);
            return;
        }
        if (view instanceof mwa) {
            ((mwa) view).f(hashMap.containsKey(ho4Var), true);
            return;
        }
        if (view instanceof fwa) {
            ((fwa) view).e(hashMap.containsKey(ho4Var), true);
        } else if (view instanceof r03) {
            ((r03) view).c(hashMap.containsKey(ho4Var), true);
        } else if (view instanceof yk3) {
            ((yk3) view).b0(hashMap.containsKey(ho4Var), true);
        }
    }

    public s6 getActionMode() {
        return this.L0;
    }

    public ArrayList<hp4> getCurrentSearchFilters() {
        return this.G0;
    }

    public rca getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override // p3d
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.H0;
    }

    public o3d getTabsView() {
        return this.Q;
    }

    @Override // oo4
    public final void h(ug7 ug7Var) {
        this.P0.presentFragment(M(this.N0, ug7Var));
        R(false);
    }

    @Override // oo4
    public final boolean k() {
        return this.E0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zpa zpaVar = this.b1;
        if (zpaVar != null) {
            zpaVar.a();
            this.b1 = null;
        }
        zpa zpaVar2 = new zpa(v18.f(this.N0), this);
        zpaVar2.c(v18.i3);
        zpaVar2.c(v18.A1);
        zpaVar2.c(v18.r);
        zpaVar2.c(v18.X0);
        zpaVar2.c(v18.C5);
        this.b1 = zpaVar2;
        this.k0 = true;
        yda ydaVar = this.p0;
        if (ydaVar != null) {
            ydaVar.O(false);
        }
        rda rdaVar = this.u0;
        if (rdaVar != null) {
            rdaVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        zpa zpaVar = this.b1;
        if (zpaVar != null) {
            zpaVar.a();
            this.b1 = null;
        }
    }

    @Override // p3d
    public final void r() {
        this.P0.L3();
    }

    public void setBlurredBackgroundDrawableFactory(jn0 jn0Var) {
        this.c1 = jn0Var;
    }

    public void setFilteredSearchViewDelegate(fo4 fo4Var) {
        this.R0 = fo4Var;
    }

    public void setKeyboardHeight(int i) {
        this.T0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof po4) {
                ((po4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof rca) {
                ((rca) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.l0) {
                this.m0.b(i, z);
            }
        }
    }

    @Override // p3d
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        f3d f3dVar = this.Q;
        if (f3dVar != null) {
            f3dVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override // p3d
    public final void t(View view, View view2, int i, int i2) {
        wda wdaVar = this.h0;
        po4 po4Var = this.S0;
        if (i == 0) {
            if (po4Var.getVisibility() == 0) {
                po4Var.i(this.R0, false);
                wdaVar.E0 = null;
            } else {
                po4Var.i(null, false);
                fo4 fo4Var = this.R0;
                wdaVar.E0 = fo4Var;
                if (fo4Var != null) {
                    ((hm3) fo4Var).i(false, null, wdaVar.C0, wdaVar.D0);
                }
            }
        } else if (view instanceof po4) {
            ((po4) view).i(this.R0, i2 == 0 && po4Var.getVisibility() != 0);
        }
        if (view2 instanceof po4) {
            ((po4) view2).i(null, false);
        } else {
            wdaVar.E0 = null;
            po4Var.i(null, false);
        }
    }
}
