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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class k5a extends mrc implements jk4, zu7, lo5 {
    public h5a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public t7 E0;
    public t7 F0;
    public t7 G0;
    public t7 H0;
    public s6 I0;
    public y3a J0;
    public final int K0;
    public boolean L0;
    public final bm3 M0;
    public String N0;
    public ak4 O0;
    public final kk4 P0;
    public int Q0;
    public boolean R0;
    public final xu9 S0;
    public final int T0;
    public int U0;
    public final long V0;
    public final jo0 W;
    public int W0;
    public int X0;
    public t7d Y0;
    public sm0 Z0;
    public final FrameLayout a0;
    public final t3a b0;
    public final x4a c0;
    public final je3 d0;
    public final d5a e0;
    public final ra6 f0;
    public final le9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final x4a j0;
    public final ra6 k0;
    public final hf9 l0;
    public final f5a m0;
    public final FrameLayout n0;
    public final x4a o0;
    public final ra6 p0;
    public final hf9 q0;
    public final y4a r0;
    public final nr8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final x4a v0;
    public final ra6 w0;
    public final hf9 x0;
    public final b5a y0;
    public ImageView z0;

    public k5a(Activity activity, bm3 bm3Var, int i, int i2, int i3, long j, xu9 xu9Var) {
        super(activity, null);
        byte b = 0;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i4 = njc.t0;
        this.K0 = i4;
        this.U0 = 0;
        this.T0 = i3;
        this.V0 = j;
        this.M0 = bm3Var;
        this.S0 = xu9Var;
        je3 je3Var = new je3();
        this.d0 = je3Var;
        je3Var.c = (short) 150;
        je3Var.e = (short) 350;
        je3Var.f = (short) 0;
        je3Var.g = (short) 0;
        je3Var.d = (short) 0;
        je3Var.i = new OvershootInterpolator(1.1f);
        je3Var.o = t63.h;
        il3 il3Var = (il3) this;
        this.e0 = new d5a(il3Var, activity, bm3Var, i, i2, je3Var, bm3Var.G, bm3Var, activity);
        byte b2 = 1;
        if (i2 == 15) {
            ArrayList n3 = bm3Var.n3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < n3.size(); i5 = i8f.c(i5, 1, ((TLRPC.Dialog) n3.get(i5)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        byte b3 = 2;
        t3a t3aVar = new t3a(b3, activity, il3Var);
        this.b0 = t3aVar;
        t3aVar.setItemAnimator(this.d0);
        t3aVar.setPivotY(0.0f);
        t3aVar.setClipToPadding(false);
        t3aVar.setAdapter(this.e0);
        t3aVar.setVerticalScrollBarEnabled(true);
        t3aVar.setInstantClick(true);
        t3aVar.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        ra6 ra6Var = new ra6(1, false);
        this.f0 = ra6Var;
        t3aVar.setLayoutManager(ra6Var);
        t3aVar.X1 = true;
        t3aVar.Y1 = false;
        t3aVar.setOnScrollListener(new z4a(il3Var, bm3Var, b3));
        byte b4 = 14;
        t3aVar.H0(new ku9(il3Var, b4));
        kk4 kk4Var = new kk4(this.M0);
        this.P0 = kk4Var;
        cv cvVar = kk4Var.b;
        cvVar.setClipToPadding(false);
        cvVar.j(new c5a(il3Var, b2));
        cvVar.H0(new ku9(il3Var, b4));
        kk4Var.setUiCallback(this);
        kk4Var.setVisibility(8);
        kk4Var.setChatPreviewDelegate(xu9Var);
        bo4 bo4Var = new bo4(activity, null);
        bo4Var.setViewType(1);
        x4a x4aVar = new x4a(il3Var, activity, bo4Var, b3);
        this.c0 = x4aVar;
        x4aVar.d.setText(kh6.M0(2131747837, null));
        x4aVar.e.setVisibility(8);
        x4aVar.setVisibility(8);
        x4aVar.addView(bo4Var, 0);
        x4aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(x4aVar);
        frameLayout.addView(t3aVar);
        frameLayout.addView(kk4Var);
        t3aVar.setEmptyView(x4aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        e5a e5aVar = new e5a(il3Var);
        e5aVar.m = false;
        e5aVar.C = false;
        t63 t63Var = t63.h;
        e5aVar.o(t63Var);
        e5aVar.n(350L);
        hf9 hf9Var = new hf9(activity, null);
        this.l0 = hf9Var;
        hf9Var.setItemAnimator(e5aVar);
        hf9Var.setPivotY(0.0f);
        hf9Var.setVerticalScrollBarEnabled(true);
        hf9Var.setInstantClick(true);
        hf9Var.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        ra6 ra6Var2 = new ra6(1, false);
        this.k0 = ra6Var2;
        hf9Var.setLayoutManager(ra6Var2);
        hf9Var.X1 = true;
        hf9Var.Y1 = false;
        hf9Var.setClipToPadding(false);
        bo4 bo4Var2 = new bo4(activity, null);
        bo4Var2.setViewType(1);
        x4a x4aVar2 = new x4a(il3Var, activity, bo4Var2, (byte) 3);
        this.j0 = x4aVar2;
        x4aVar2.d.setText(kh6.M0(2131747837, null));
        x4aVar2.e.setVisibility(8);
        x4aVar2.setVisibility(8);
        x4aVar2.addView(bo4Var2, 0);
        x4aVar2.e(true, false);
        frameLayout2.addView(x4aVar2);
        frameLayout2.addView(hf9Var);
        hf9Var.setEmptyView(x4aVar2);
        f5a f5aVar = new f5a(il3Var, hf9Var, activity, this.K0, i3, bm3Var);
        this.m0 = f5aVar;
        hf9Var.setAdapter(f5aVar);
        hf9Var.setOnScrollListener(new z4a(il3Var, bm3Var, (byte) 3));
        hf9Var.H0(new ku9(il3Var, (byte) 14));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        w4a w4aVar = new w4a(il3Var);
        w4aVar.m = false;
        w4aVar.C = false;
        w4aVar.o(t63Var);
        w4aVar.n(350L);
        hf9 hf9Var2 = new hf9(activity, null);
        this.q0 = hf9Var2;
        hf9Var2.setItemAnimator(w4aVar);
        hf9Var2.setPivotY(0.0f);
        hf9Var2.setClipToPadding(false);
        hf9Var2.setVerticalScrollBarEnabled(true);
        hf9Var2.setInstantClick(true);
        hf9Var2.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        ra6 ra6Var3 = new ra6(1, false);
        this.p0 = ra6Var3;
        hf9Var2.setLayoutManager(ra6Var3);
        hf9Var2.X1 = true;
        hf9Var2.Y1 = false;
        bo4 bo4Var3 = new bo4(activity, null);
        bo4Var3.setViewType(1);
        x4a x4aVar3 = new x4a(il3Var, activity, bo4Var3, b);
        this.o0 = x4aVar3;
        x4aVar3.d.setText(kh6.M0(2131747837, null));
        x4aVar3.e.setVisibility(8);
        x4aVar3.setVisibility(8);
        x4aVar3.addView(bo4Var3, 0);
        x4aVar3.e(true, false);
        frameLayout3.addView(x4aVar3);
        frameLayout3.addView(hf9Var2);
        hf9Var2.setEmptyView(x4aVar3);
        y4a y4aVar = new y4a(il3Var, hf9Var2, activity, this.K0, i3);
        this.r0 = y4aVar;
        hf9Var2.setAdapter(y4aVar);
        hf9Var2.setOnScrollListener(new z4a(il3Var, bm3Var, b));
        hf9Var2.H0(new ku9(il3Var, (byte) 14));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        a5a a5aVar = new a5a(il3Var);
        a5aVar.m = false;
        a5aVar.C = false;
        a5aVar.o(t63Var);
        a5aVar.n(350L);
        hf9 hf9Var3 = new hf9(activity, null);
        this.x0 = hf9Var3;
        hf9Var3.setItemAnimator(a5aVar);
        hf9Var3.setPivotY(0.0f);
        byte b5 = 1;
        hf9Var3.setVerticalScrollBarEnabled(true);
        hf9Var3.setInstantClick(true);
        hf9Var3.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        ra6 ra6Var4 = new ra6(1, false);
        this.w0 = ra6Var4;
        hf9Var3.setLayoutManager(ra6Var4);
        hf9Var3.X1 = true;
        hf9Var3.Y1 = false;
        hf9Var3.setClipToPadding(false);
        bo4 bo4Var4 = new bo4(activity, null);
        bo4Var4.setViewType(1);
        x4a x4aVar4 = new x4a(il3Var, activity, bo4Var4, b5);
        this.v0 = x4aVar4;
        x4aVar4.d.setText(kh6.M0(2131747837, null));
        x4aVar4.e.setVisibility(8);
        x4aVar4.setVisibility(8);
        x4aVar4.addView(bo4Var4, 0);
        x4aVar4.e(true, false);
        frameLayout4.addView(x4aVar4);
        frameLayout4.addView(hf9Var3);
        hf9Var3.setEmptyView(x4aVar4);
        b5a b5aVar = new b5a(il3Var, hf9Var3, activity, this.K0);
        this.y0 = b5aVar;
        hf9Var3.setAdapter(b5aVar);
        hf9Var3.setOnScrollListener(new z4a(il3Var, bm3Var, b5));
        hf9Var3.H0(new ku9(il3Var, (byte) 14));
        this.g0 = new le9(t3aVar, true);
        nr8 nr8Var = new nr8(activity, bm3Var);
        this.s0 = nr8Var;
        gic gicVar = nr8Var.c;
        gicVar.setClipToPadding(false);
        gicVar.j(new c5a(il3Var, b));
        gicVar.H0(new ku9(il3Var, (byte) 14));
        jo0 jo0Var = new jo0(il3Var);
        this.W = jo0Var;
        setAdapter(jo0Var);
    }

    public static kw1 M(int i, pa7 pa7Var) {
        Bundle bundle = new Bundle();
        long B0 = pa7.B0(pa7Var.k);
        if (gi3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (gi3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = xi7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", pa7Var.f1());
        return new kw1(bundle);
    }

    public static void Q(FrameLayout frameLayout, hf9 hf9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            hf9Var.x1(0, i, 0, i2);
        } else {
            hf9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hf9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            crc crcVar = this.N;
            if (crcVar != null && crcVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            d5a d5aVar = this.e0;
            if (d5aVar != null) {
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
                d5aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            jo0 jo0Var = this.W;
            ArrayList arrayList = (ArrayList) jo0Var.b;
            ArrayList arrayList2 = (ArrayList) jo0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((j5a) arrayList2.get(i2)).a == 3 && ((j5a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean O() {
        int i = this.K0;
        if (!njc.h(i).p() && !xi7.s1(i).N3()) {
            for (pa7 pa7Var : this.C0.values()) {
                if (pa7Var.F0() != null && pa7Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(View view, int i, String str, boolean z) {
        boolean z2;
        x4a x4aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        x4a x4aVar2 = this.c0;
        if (isEmpty) {
            x4aVar2.e.setVisibility(8);
        } else {
            x4aVar2.e.setVisibility(0);
            x4aVar2.e.setText(kh6.a0(null, null, 2131747835, str));
        }
        d5a d5aVar = this.e0;
        kl3 kl3Var = d5aVar.V;
        long a = kl3Var != null ? kl3Var.a() : 0L;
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
                } else if ((tLObject instanceof TLRPC.Chat) && !we2.Y((TLRPC.Chat) tLObject)) {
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
        b5a b5aVar = this.y0;
        b5aVar.getClass();
        if (rk5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            xi7.s1(this.K0).L0(0L);
            f5a f5aVar = this.m0;
            hf9 hf9Var = f5aVar.d;
            ArrayList arrayList2 = f5aVar.T;
            ArrayList arrayList3 = f5aVar.U;
            ArrayList arrayList4 = f5aVar.V;
            ed3 ed3Var = f5aVar.f0;
            f5aVar.X();
            if (!TextUtils.equals(str, f5aVar.e0)) {
                f5aVar.e0 = str;
                bm.r(ed3Var);
                boolean isEmpty2 = TextUtils.isEmpty(f5aVar.e0);
                ArrayList arrayList5 = f5aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    f5aVar.O(true);
                    f5aVar.d0++;
                    z5 = false;
                    f5aVar.Z = false;
                    f5aVar.a0 = false;
                    f5aVar.b0 = false;
                    f5aVar.c0 = 0;
                    if (hf9Var != null) {
                        hf9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    bm.g3(ed3Var, 1000L);
                    f5aVar.Z = true;
                    f5aVar.a0 = true;
                    f5aVar.O(true);
                    if (hf9Var != null) {
                        z5 = false;
                        hf9Var.z0(0);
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
            y4a y4aVar = this.r0;
            hf9 hf9Var2 = y4aVar.d;
            om3 om3Var = y4aVar.i0;
            if (TextUtils.equals(str, y4aVar.h0)) {
                z4 = false;
            } else {
                y4aVar.h0 = str;
                bm.r(om3Var);
                boolean isEmpty3 = TextUtils.isEmpty(y4aVar.h0);
                ArrayList arrayList6 = y4aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    y4aVar.O(true);
                    y4aVar.g0++;
                    z4 = false;
                    y4aVar.c0 = false;
                    y4aVar.d0 = false;
                    y4aVar.e0 = false;
                    y4aVar.f0 = 0;
                    if (hf9Var2 != null) {
                        hf9Var2.z0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    bm.g3(om3Var, 1000L);
                    y4aVar.c0 = true;
                    y4aVar.d0 = true;
                    y4aVar.O(true);
                    if (hf9Var2 != null) {
                        hf9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z4);
            if (TextUtils.isEmpty(str)) {
                y4aVar.W();
                return;
            }
            return;
        }
        nr8 nr8Var = this.s0;
        if (view == nr8Var) {
            gic gicVar = nr8Var.c;
            ArrayList arrayList7 = nr8Var.n;
            if (TextUtils.equals(nr8Var.x, str)) {
                return;
            }
            if (nr8Var.L >= 0) {
                ConnectionsManager.getInstance(nr8Var.b).cancelRequest(nr8Var.L, true);
                nr8Var.L = -1;
            }
            nr8Var.w = false;
            nr8Var.I.setLoading(false);
            nr8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                nr8Var.r = 0;
                z3 = true;
                nr8Var.M++;
                nr8Var.s = false;
                arrayList7.clear();
                nr8Var.a(false);
            } else {
                z3 = true;
                nr8Var.b(str);
                nr8Var.r = 0;
                nr8Var.M++;
                nr8Var.s = false;
                arrayList7.clear();
            }
            nr8Var.d();
            gicVar.z0(0);
            gicVar.h3.O(z3);
            return;
        }
        if (view == this.u0) {
            if (rk5.Y(str, null) != null) {
                if (z) {
                    this.w0.g1(0, 0);
                }
                b5aVar.Z(str);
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
                kk4Var.h(j2, this.V0, j6, j7, dl4.l3[((j5a) ((ArrayList) this.W.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof y3a) {
                y3a y3aVar = (y3a) view;
                y3aVar.a.b(this.Q0, false);
                y3aVar.L = str;
                y3aVar.d(false);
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
            x4aVar = x4aVar2;
            this.P0.h(j2, this.V0, j3, j4, null, i3, str, z2);
            x4aVar.setVisibility(8);
        } else {
            this.L0 = false;
            d5aVar.T(i3, str);
            d5aVar.B0 = this.O0;
            kk4Var2.animate().setListener(null).cancel();
            kk4Var2.i(null, false);
            if (z) {
                x4aVar2.e(!(d5aVar.E0 > 0), false);
                x4aVar2.e(d5aVar.E0 > 0, false);
            } else if (!d5aVar.M()) {
                x4aVar2.e(d5aVar.E0 > 0, true);
            }
            if (z) {
                kk4Var2.setVisibility(8);
            } else if (kk4Var2.getVisibility() != 8) {
                kk4Var2.animate().alpha(0.0f).setListener(new h39((Object) this, (byte) 11)).setDuration(150L).start();
            }
            kk4Var2.setTag(null);
            x4aVar = x4aVar2;
        }
        x4aVar.b(this.Q0, false);
        kk4Var2.c.b(this.Q0, false);
    }

    public final void R(boolean z) {
        gf9 gf9Var;
        gf9 gf9Var2;
        gf9 gf9Var3;
        kl3 kl3Var;
        if (this.B0 != z) {
            bm3 bm3Var = this.M0;
            if (z) {
                if (bm3Var.getActionBar().C()) {
                    return;
                }
                if (!bm3Var.getActionBar().d("search_view_pager")) {
                    this.I0 = bm3Var.getActionBar().u("search_view_pager");
                    if (bm3Var.X) {
                        ImageView imageView = new ImageView(getContext());
                        this.z0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.z0.setImageDrawable(new oe0(true));
                        lxb.s(this.z0, nwb.y8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.z0;
                        int i = nwb.z8;
                        lxb.R(imageView2, nwb.f0(nwb.x0(null, i, false), 1, -1), null, lxb.M(i), null);
                        this.z0.setOnClickListener(new zt8(this, (byte) 21));
                        this.I0.addView(this.z0, k1f.p(54, 54, 0.0f, 16));
                    }
                    h5a h5aVar = new h5a(this.I0.getContext());
                    this.A0 = h5aVar;
                    h5aVar.setTextSize(18);
                    this.A0.setTypeface(bm.o());
                    h5a h5aVar2 = this.A0;
                    int i2 = nwb.y8;
                    gx9 gx9Var = new gx9((byte) 22);
                    gx9 gx9Var2 = new gx9((byte) 23);
                    int P = lxb.P(i2, -1, 0, 0.0f, null);
                    gx9Var2.c(P, h5aVar2);
                    fxb w = lxb.w(101, h5aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = gx9Var;
                    w.o = gx9Var2;
                    w.m = false;
                    w.g = P;
                    this.I0.addView(this.A0, k1f.m(1.0f, 0, -1, bm3Var.X ? 18 : 72, 0, 0));
                    this.A0.setOnTouchListener(new m12((byte) 23));
                    t7 h = this.I0.h(203, R.drawable.avd_speed, bm.M(54.0f), kh6.M0(2131754796, null));
                    this.E0 = h;
                    if (h.getIconView() != null) {
                        lxb.s(this.E0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.F0 = this.I0.h(dv7.d3, R.drawable.msg_message, bm.M(54.0f), kh6.M0(2131754873, null));
                    this.G0 = this.I0.h(dv7.e3, R.drawable.msg_forward, bm.M(54.0f), kh6.M0(2131750540, null));
                    this.H0 = this.I0.h(dv7.f3, R.drawable.msg_delete, bm.M(54.0f), kh6.M0(2131751556, null));
                }
            }
            if (this.A0 != null) {
                d5a d5aVar = this.e0;
                ((ViewGroup.MarginLayoutParams) this.A0.getLayoutParams()).leftMargin = bm.M((bm3Var.X ? 18 : 72) + (d5aVar != null && (kl3Var = d5aVar.V) != null && (kl3Var.a() > 0L ? 1 : (kl3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                h5a h5aVar3 = this.A0;
                h5aVar3.setLayoutParams(h5aVar3.getLayoutParams());
            }
            if (bm3Var.getActionBar().getBackButton() != null && (bm3Var.getActionBar().getBackButton().getDrawable() instanceof a87)) {
                oe0 oe0Var = new oe0(false);
                bm3Var.getActionBar().setBackButtonDrawable(oe0Var);
                oe0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                bm.w1(bm3Var.getParentActivity().getCurrentFocus());
                bm3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                this.E0.setVisibility(O() ? 0 : 8);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            bm3Var.getActionBar().B();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof kk4) && (gf9Var3 = ((kk4) getChildAt(i3)).d) != null) {
                    gf9Var3.f();
                }
                if (getChildAt(i3) instanceof y3a) {
                    ((y3a) getChildAt(i3)).d(true);
                }
            }
            kk4 kk4Var = this.P0;
            if (kk4Var != null && (gf9Var2 = kk4Var.d) != null) {
                gf9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof kk4) && (gf9Var = ((kk4) view).d) != null) {
                    gf9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        l(false);
        crc crcVar = this.N;
        if (crcVar != null) {
            crcVar.y.f();
        }
    }

    @Override // lo5
    public final void a(enb enbVar, RectF rectF) {
        enbVar.b = true;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.i3;
        f5a f5aVar = this.m0;
        if (i == i3) {
            this.j0.e(xi7.s1(this.K0).L0(0L) != null, true);
            f5aVar.X();
            f5aVar.O(true);
            return;
        }
        if (i == dv7.A1 || i == dv7.r) {
            f5aVar.X();
            f5aVar.O(true);
        } else {
            if (i == dv7.X0) {
                this.r0.O(true);
                return;
            }
            if (i == dv7.C5) {
                Object obj = objArr[0];
                b5a b5aVar = this.y0;
                if (obj == b5aVar.T) {
                    b5aVar.O(true);
                }
            }
        }
    }

    @Override // jk4
    public final boolean e(ck4 ck4Var) {
        return this.C0.containsKey(ck4Var);
    }

    @Override // lo5
    public final void f(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                hf9 hf9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        hf9Var = this.b0;
                    } else if (view == this.i0) {
                        hf9Var = this.l0;
                    } else if (view == this.n0) {
                        hf9Var = this.q0;
                    } else if (view == this.u0) {
                        hf9Var = this.x0;
                    } else {
                        y3a y3aVar = this.J0;
                        if (view == y3aVar) {
                            hf9Var = y3aVar.b;
                        } else {
                            nr8 nr8Var = this.s0;
                            if (view == nr8Var) {
                                hf9Var = nr8Var.c;
                            } else if (view instanceof kk4) {
                                hf9Var = ((kk4) view).b;
                            }
                        }
                    }
                }
                if (hf9Var != null) {
                    dm0.a(hf9Var, canvas, rectF, hf9Var, this);
                }
                if (view == frameLayout) {
                    kk4 kk4Var = this.P0;
                    if (kk4Var.getVisibility() == 0) {
                        cv cvVar = kk4Var.b;
                        dm0.a(cvVar, canvas, rectF, cvVar, this);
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

    public y3a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.T0;
    }

    @Override // mrc
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.E0;
    }

    public lrc getTabsView() {
        return this.N;
    }

    @Override // jk4
    public final void j() {
        R(true);
    }

    @Override // jk4
    public final void n(pa7 pa7Var, View view, int i) {
        boolean z;
        ck4 ck4Var = new ck4(pa7Var.f1(), pa7.B0(pa7Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(ck4Var)) {
            hashMap.remove(ck4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(ck4Var, pa7Var);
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
                    lxb.x(this, animatedVectorDrawable, nwb.y8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((pa7) hashMap.get((ck4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.H0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof dna) {
            ((dna) view).b(hashMap.containsKey(ck4Var), true);
            return;
        }
        if (view instanceof pra) {
            ((pra) view).b(i, hashMap.containsKey(ck4Var), true);
            return;
        }
        if (view instanceof gna) {
            ((gna) view).f(hashMap.containsKey(ck4Var), true);
            return;
        }
        if (view instanceof yma) {
            ((yma) view).e(hashMap.containsKey(ck4Var), true);
        } else if (view instanceof cz2) {
            ((cz2) view).c(hashMap.containsKey(ck4Var), true);
        } else if (view instanceof yh3) {
            ((yh3) view).c0(hashMap.containsKey(ck4Var), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t7d t7dVar = this.Y0;
        if (t7dVar != null) {
            t7dVar.a();
            this.Y0 = null;
        }
        t7d t7dVar2 = new t7d(dv7.f(this.K0), this);
        t7dVar2.b(dv7.i3);
        t7dVar2.b(dv7.A1);
        t7dVar2.b(dv7.r);
        t7dVar2.b(dv7.X0);
        t7dVar2.b(dv7.C5);
        this.Y0 = t7dVar2;
        this.h0 = true;
        f5a f5aVar = this.m0;
        if (f5aVar != null) {
            f5aVar.O(false);
        }
        y4a y4aVar = this.r0;
        if (y4aVar != null) {
            y4aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        t7d t7dVar = this.Y0;
        if (t7dVar != null) {
            t7dVar.a();
            this.Y0 = null;
        }
    }

    @Override // mrc
    public final void p() {
        this.M0.D3();
    }

    @Override // jk4
    public final void r(pa7 pa7Var) {
        this.M0.presentFragment(M(this.K0, pa7Var));
        R(false);
    }

    @Override // mrc
    public final void s(View view, View view2, int i, int i2) {
        d5a d5aVar = this.e0;
        kk4 kk4Var = this.P0;
        if (i == 0) {
            if (kk4Var.getVisibility() == 0) {
                kk4Var.i(this.O0, false);
                d5aVar.B0 = null;
            } else {
                kk4Var.i(null, false);
                ak4 ak4Var = this.O0;
                d5aVar.B0 = ak4Var;
                if (ak4Var != null) {
                    ((hj3) ak4Var).i(false, null, d5aVar.z0, d5aVar.A0);
                }
            }
        } else if (view instanceof kk4) {
            ((kk4) view).i(this.O0, i2 == 0 && kk4Var.getVisibility() != 0);
        }
        if (view2 instanceof kk4) {
            ((kk4) view2).i(null, false);
        } else {
            d5aVar.B0 = null;
            kk4Var.i(null, false);
        }
    }

    public void setBlurredBackgroundDrawableFactory(sm0 sm0Var) {
        this.Z0 = sm0Var;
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
            } else if (getChildAt(i2) instanceof y3a) {
                ((y3a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override // mrc
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        crc crcVar = this.N;
        if (crcVar != null) {
            crcVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override // jk4
    public final boolean x() {
        return this.B0;
    }
}
