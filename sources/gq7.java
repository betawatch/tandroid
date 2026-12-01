// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gq7 extends e implements lm6, jr7, b7d {
    public static final dc4 j0 = new dc4(null, 0, null);
    public float E;
    public ValueAnimator F;
    public int G;
    public aw8 H;
    public o51 I;
    public Boolean J;
    public wp7 K;
    public rqa L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public String Q;
    public kp7 R;
    public qqa S;
    public boolean T;
    public final eq7 U;
    public final HashMap V;
    public final HashMap W;
    public final zp7[] X;
    public final bc4[] Y;
    public final kp7 Z;
    public e25 a;
    public final lc4 a0;
    public final dq7[] b;
    public String b0;
    public final ArrayList c;
    public boolean c0;
    public final HashSet d;
    public final iq7[] d0;
    public final HashSet e;
    public r69 e0;
    public boolean f;
    public r69 f0;
    public final HashMap g0;
    public boolean h;
    public final int[] h0;
    public sb i0;
    public boolean n;
    public boolean r;
    public boolean s;
    public vr1 w;
    public up7 x;
    public lk3 y;

    public gq7() {
        super(null);
        byte b = 0;
        byte b2 = 2;
        this.b = new dq7[]{new dq7(), new dq7(), new dq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.Q = "";
        boolean z = fg7.e1().getBoolean("news_expanded", false);
        this.T = z;
        float f = z ? 1.0f : 0.0f;
        this.U = new eq7(this, f, f);
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new zp7[3];
        this.Y = new bc4[3];
        this.Z = new kp7(this, b2);
        this.a0 = new lc4(new et3((byte) 23), new wb4(cc4.i(this.currentAccount), b));
        this.d0 = new iq7[2];
        this.g0 = new HashMap();
        this.h0 = new int[]{-1, -1, -1};
    }

    public static String P0(int i, a87 a87Var) {
        return i + "_" + a87.B0(a87Var.k) + "_" + a87Var.e1();
    }

    public static String S0(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(a87.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void c1(dq7 dq7Var) {
        cq7 cq7Var = dq7Var.f;
        if (cq7Var != null) {
            cq7Var.g3.O(true);
        }
    }

    public static void g0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(q53.h).withEndAction(z ? null : new gg7(viewGroup, (byte) 8)).start();
    }

    public static void h0(dq7 dq7Var, List list, dc4 dc4Var) {
        HashMap hashMap = dq7Var.d;
        if (dc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(S0(message))) {
                    hashMap.put(S0(message), dc4Var);
                }
            }
        }
    }

    public static float w0(View view, float f) {
        int height;
        if (view instanceof nb4) {
            nb4 nb4Var = (nb4) view;
            if (f < 0.0f) {
                f = nb4Var.getProgress();
            }
            height = gl.V1(Math.max(0.0f, Math.min(1.0f, f)), nb4Var.V, nb4Var.W);
        } else {
            if (view instanceof ya4) {
                ya4 ya4Var = (ya4) view;
                if (f < 0.0f) {
                    f = ya4Var.getProgress();
                }
                return (1.0f - ya4Var.g0) * gl.V1(Math.max(0.0f, Math.min(1.0f, f)), ya4Var.S.p, ya4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    @Override // lm6
    public final h25 A() {
        return getBaseSimpleGlass().f();
    }

    public final boolean A0() {
        if (this.U.b()) {
            return true;
        }
        Iterator it = this.V.values().iterator();
        while (it.hasNext()) {
            if (((eq7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            if (((eq7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean B0(int i, a87 a87Var) {
        eq7 eq7Var = (eq7) this.V.get(P0(i, a87Var));
        return (eq7Var != null ? eq7Var.b : this.U.b) > 0.5f;
    }

    public final boolean C0(boolean z) {
        cq7 cq7Var;
        dq7 dq7Var;
        if (ve6.a0 != z) {
            return false;
        }
        boolean z2 = this.N;
        dq7[] dq7VarArr = this.b;
        if (z2) {
            dq7Var = dq7VarArr[2];
        } else {
            vr1 vr1Var = this.w;
            if (vr1Var == null) {
                cq7Var = null;
                return yo8.A(cq7Var) && cq7Var.o3;
            }
            dq7Var = dq7VarArr[vr1Var.getCurrentPosition()];
        }
        cq7Var = dq7Var.f;
        if (yo8.A(cq7Var)) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0181, code lost:
    
        if (r19 != 2) goto L82;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(int i, dq7 dq7Var, Context context, ArrayList arrayList) {
        int i2;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.Q)) {
            return;
        }
        iq7 e0 = e0(i);
        boolean z3 = e0 != null;
        HashMap hashMap = new HashMap();
        if (e0 != null) {
            ArrayList arrayList3 = e0.d;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                hq7 hq7Var = (hq7) obj;
                if (!hq7Var.j && (str = hq7Var.i) != null) {
                    hashMap.put(str, hq7Var);
                }
            }
        }
        xa4 xa4Var = new xa4();
        xa4Var.a = z3;
        xa4Var.c = mld.c[0];
        xa4Var.d = false;
        xa4Var.b = (byte) 4;
        ArrayList arrayList4 = dq7Var.a;
        int size2 = arrayList4.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList4.get(i4);
            i4++;
            if (obj2 instanceof a87) {
                a87 a87Var = (a87) obj2;
                ArrayList arrayList5 = (ArrayList) dq7Var.c.get(a87Var);
                int i5 = ib4.b;
                fdc L = fdc.L(ib4.class);
                L.H = a87Var;
                L.I = arrayList5 == null ? null : new ArrayList(arrayList5);
                L.d = a87Var.e1();
                arrayList2 = arrayList4;
                L.C = a87.B0(a87Var.k);
                arrayList.add(L);
                hq7 hq7Var2 = (!z3 || hashMap.isEmpty()) ? null : (hq7) hashMap.get(S0(a87Var.k));
                if (hq7Var2 != null) {
                    int i6 = ua4.b;
                    fdc L2 = fdc.L(ua4.class);
                    L2.H = hq7Var2;
                    L2.I = xa4Var;
                    z2 = z3;
                    L2.d = (int) (-(hq7Var2.a + 1000));
                    arrayList.add(L2);
                } else {
                    z2 = z3;
                }
            } else {
                z2 = z3;
                arrayList2 = arrayList4;
                ArrayList arrayList6 = this.c;
                if (!arrayList6.isEmpty()) {
                    vl7 vl7Var = new vl7(this, (byte) 4);
                    int i7 = za4.b;
                    fdc L3 = fdc.L(za4.class);
                    L3.H = new ab4(arrayList6, this.d, vl7Var);
                    arrayList.add(L3);
                } else if (this.r) {
                    arrayList.add(fdc.e(-2, ve6.M0(2131745771, null)));
                }
            }
            arrayList4 = arrayList2;
            z3 = z2;
        }
        if (y0(i)) {
            if (dq7Var.j == null) {
                sm4 sm4Var = new sm4(context, this.resourceProvider);
                dq7Var.j = sm4Var;
                sm4Var.setViewType(39);
                z = false;
                dq7Var.j.setIsSingleCell(false);
            } else {
                z = false;
            }
            arrayList.add(fdc.r(dq7Var.j, z));
        } else if ((i == 2 || !dq7Var.q) && (dq7Var.l || !dq7Var.m)) {
            arrayList.add(fdc.q(-10, 39));
        } else if (dq7Var.o) {
            ViewGroup viewGroup = dq7Var.i;
            if (viewGroup == null) {
                viewGroup = i == 2 ? n0(context) : m0(context, dq7Var.k);
                dq7Var.i = viewGroup;
            }
            arrayList.add(fdc.r(viewGroup, true));
        } else if (!dq7Var.l && dq7Var.m) {
            if (!arrayList.isEmpty()) {
                i2 = dq7Var.n ? 2 : 2;
            }
            if (dq7Var.i == null) {
                dq7Var.i = i == i2 ? n0(context) : m0(context, dq7Var.k);
            }
            if (arrayList.isEmpty()) {
                arrayList.add(fdc.r(dq7Var.i, true));
            } else {
                ((fdc) m00.g(1, arrayList)).j = true;
                ViewGroup viewGroup2 = dq7Var.i;
                fdc fdcVar = new fdc(-1);
                fdcVar.c = viewGroup2;
                fdcVar.A = -2;
                arrayList.add(fdcVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((fdc) m00.g(1, arrayList)).j = true;
    }

    public final void E0(int i, dq7 dq7Var, fdc fdcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof ya4) {
            ya4 ya4Var = (ya4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = ya4Var.Q;
            va4 va4Var = ya4Var.S;
            float f4 = va4Var.i;
            va4 va4Var2 = ya4Var.T;
            float S1 = gl.S1(f4, va4Var2.i, f3);
            float S12 = gl.S1(va4Var.j, va4Var2.j, f3);
            RectF rectF = ya4Var.y;
            rectF.set(S1 - gl.M(8.0f), S12 - gl.M(16.0f), S1 + ya4Var.b0 + gl.M(8.0f), S12 + gl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && ya4Var.K.b != 4) {
                ya4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!ya4Var.a() || ya4Var.K.b != 3 || !ya4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = va4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        ya4.l(f3, rectF, va4Var.e[i3], rectFArr[i3]);
                        if (rectF.contains(floatValue, floatValue2)) {
                            i2 = i3 + 10;
                            break;
                        }
                        i3++;
                    }
                } else {
                    i2 = 2;
                }
            }
            if (i2 == 1) {
                b1(ya4Var);
                return;
            }
            if (i2 == 1) {
                xg5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            hq7 ad = ya4Var.getAd();
            if (ad != null) {
                N0(ad);
                return;
            }
            return;
        }
        Object obj = fdcVar.H;
        int i4 = -1;
        if (!(obj instanceof a87)) {
            int i5 = fdcVar.d;
            if (i5 == -1) {
                K0(i, dq7Var.r);
                return;
            } else {
                if (i5 == -2) {
                    J0();
                    return;
                }
                return;
            }
        }
        a87 a87Var = (a87) obj;
        nb4 nb4Var = view instanceof nb4 ? (nb4) view : null;
        if (nb4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            gb4 gb4Var = nb4Var.y;
            if (nb4Var.S >= 1.0f && gb4Var.getVisibility() == 0 && floatValue4 >= gb4Var.getTop() && floatValue4 <= gb4Var.getBottom()) {
                float scrollX = (floatValue3 + gb4Var.getScrollX()) - nb4.h();
                int i6 = 0;
                while (true) {
                    int[] iArr = nb4Var.e0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + nb4Var.f0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(nb4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = cc4.f((a87) arrayList.get(i4));
            a87 message = nb4Var.getMessage();
            fc4 p0 = f5 != null ? p0(i, message, "open_media", f5) : null;
            a87 a87Var2 = (a87) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, a87.B0(a87Var2.k), 0L, 0L, new tp7(this, i, message)) || p0 == null) {
                return;
            }
            i0(p0, true, null);
            return;
        }
        if (nb4Var != null && nb4Var.S > 0.5f && nb4Var.M && nb4Var.b0 > nb4Var.c0 && nb4Var.T < 1.0f) {
            String P0 = P0(i, a87Var);
            HashMap hashMap = this.W;
            eq7 eq7Var = (eq7) hashMap.get(P0);
            if (eq7Var == null || eq7Var.b < 1.0f) {
                T0(p0(i, a87Var, "expand", null));
            }
            if (eq7Var == null) {
                eq7Var = new eq7(this, 0.0f, 0.0f);
                hashMap.put(P0, eq7Var);
            }
            eq7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = a87.B0(a87Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", a87Var.e1());
        bundle.putBoolean("from_news", true);
        bundle.putBoolean("for_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            ov1 ov1Var = new ov1(bundle);
            ov1Var.vb = a87Var;
            this.a0.b();
            R0(ov1Var, i, a87Var);
            presentFragment(ov1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean F0(final int i, fdc fdcVar, View view) {
        ix5 ix5Var;
        boolean z;
        boolean z2;
        final gq7 gq7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof ya4) {
            gq7Var.b1((ya4) view);
        } else {
            Object obj = fdcVar.H;
            if (!(obj instanceof a87) || !(view instanceof nb4)) {
                return Boolean.FALSE;
            }
            nb4 nb4Var = (nb4) view;
            final a87 a87Var = (a87) obj;
            ArrayList arrayList = (ArrayList) fdcVar.I;
            eq7 eq7Var = (eq7) gq7Var.V.get(P0(i, a87Var));
            if (eq7Var == null) {
                eq7Var = gq7Var.U;
            }
            if (!eq7Var.b() && gq7Var.fragmentView != null) {
                boolean z3 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(a87Var));
                }
                ArrayList arrayList2 = arrayList;
                if (gq7Var.B0(i, a87Var)) {
                    final ix5 K = ix5.K(gq7Var, nb4Var);
                    if (z3) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(gq7Var) { // from class: np7
                            public final /* synthetic */ gq7 b;

                            {
                                this.b = gq7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                a87 a87Var2 = a87Var;
                                int i2 = i;
                                ix5 ix5Var2 = K;
                                gq7 gq7Var2 = this.b;
                                gq7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        ix5Var2.v();
                                        gq7Var2.Y0(i2, a87Var2, true);
                                        break;
                                    default:
                                        ix5Var2.v();
                                        gq7Var2.Y0(i2, a87Var2, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        gq7Var = this;
                        Runnable runnable2 = new Runnable(gq7Var) { // from class: np7
                            public final /* synthetic */ gq7 b;

                            {
                                this.b = gq7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                a87 a87Var2 = a87Var;
                                int i2 = i;
                                ix5 ix5Var2 = K;
                                gq7 gq7Var2 = this.b;
                                gq7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        ix5Var2.v();
                                        gq7Var2.Y0(i2, a87Var2, true);
                                        break;
                                    default:
                                        ix5Var2.v();
                                        gq7Var2.Y0(i2, a87Var2, false);
                                        break;
                                }
                            }
                        };
                        ix5Var = K;
                        a87Var = a87Var;
                        ix5Var.q(gq7Var.q0(22, runnable, runnable2));
                        ix5Var.k();
                    } else {
                        ix5Var = K;
                    }
                    ix5Var.b(R.drawable.msg_share, ve6.M0(2131745179, null), new op7(gq7Var, i, a87Var, arrayList2, (byte) 0), false);
                    int M = gl.M(16.0f) + gl.M(48.0f) + (z3 ? gl.M(72.0f) : 0);
                    int[] iArr = new int[2];
                    gq7Var.fragmentView.getLocationInWindow(iArr);
                    int s0 = gq7Var.s0() + iArr[1];
                    int M2 = gl.M(72.0f) + ((gq7Var.fragmentView.getRootView().getHeight() - iArr[1]) - gq7Var.fragmentView.getHeight()) + gq7Var.G;
                    int height = (gq7Var.fragmentView.getRootView().getHeight() - s0) - M2;
                    float x = sw6.x((height - M) - gl.M(16.0f), nb4Var.getHeight(), (r5 - gl.M(16.0f)) / nb4Var.getWidth(), 0.3f);
                    float M3 = gl.M(22.0f) / x;
                    ix5Var.Z(new aq7(M3, x, gq7Var.getThemedColor(ctb.d6)));
                    ix5Var.A = gl.M(22.0f);
                    z = true;
                    ix5Var.x = true;
                    ix5Var.y = true;
                    ix5Var.B = 0.5f;
                    ix5Var.l = (int) M3;
                    ix5Var.k = 0;
                    ix5Var.u = true;
                    ix5Var.v = true;
                    ix5Var.Q = true;
                    ix5Var.Z = x;
                    ix5Var.Y = true;
                    ix5Var.U = s0;
                    ix5Var.V = M2;
                    ix5Var.h0 = true;
                    ix5Var.a0 = true;
                    ix5Var.c0();
                } else if (gq7Var.getParentActivity() != null) {
                    Point point = gl.q;
                    if (point.x <= point.y) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -a87.B0(a87Var.k));
                        bundle.putInt("message_id", a87Var.e1());
                        if (gq7Var.getMessagesController().C(bundle, gq7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, gq7Var.resourceProvider, gq7Var.getParentActivity());
                            byte b5 = 12;
                            if (z3) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(gq7Var.q0(12, new Runnable(gq7Var) { // from class: rp7
                                    public final /* synthetic */ gq7 b;

                                    {
                                        this.b = gq7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        a87 a87Var2 = a87Var;
                                        int i2 = i;
                                        gq7 gq7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                gq7Var2.finishPreviewFragment();
                                                gq7Var2.Y0(i2, a87Var2, true);
                                                break;
                                            default:
                                                gq7Var2.finishPreviewFragment();
                                                gq7Var2.Y0(i2, a87Var2, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(gq7Var) { // from class: rp7
                                    public final /* synthetic */ gq7 b;

                                    {
                                        this.b = gq7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        a87 a87Var2 = a87Var;
                                        int i2 = i;
                                        gq7 gq7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                gq7Var2.finishPreviewFragment();
                                                gq7Var2.Y0(i2, a87Var2, true);
                                                break;
                                            default:
                                                gq7Var2.finishPreviewFragment();
                                                gq7Var2.Y0(i2, a87Var2, false);
                                                break;
                                        }
                                    }
                                }), uxe.o(-1, 64));
                                z2 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(gq7Var.getParentActivity(), gq7Var.resourceProvider), uxe.o(-1, 8));
                            } else {
                                z2 = true;
                            }
                            String M0 = ve6.M0(2131745179, null);
                            op7 op7Var = new op7(gq7Var, i, a87Var, arrayList2, (byte) 1);
                            a8 a8Var = new a8(0, gq7Var.resourceProvider, gq7Var.getParentActivity(), !z3, true);
                            a8Var.j(M0, R.drawable.msg_share, null);
                            a8Var.setMinimumWidth(nr7.p2);
                            a8Var.setOnClickListener(new xy5(gq7Var, op7Var, b5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                            gq7Var.v0();
                            View view2 = gq7Var.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (gq7Var.i0 == null) {
                                    sb sbVar = new sb((byte) 22, gq7Var.getParentActivity(), gq7Var);
                                    gq7Var.i0 = sbVar;
                                    sbVar.setForeground(new ColorDrawable(yn2.o(gq7Var.getThemedColor(ctb.d6), 100)));
                                    gq7Var.i0.setImportantForAccessibility(2);
                                    gq7Var.i0.setOnClickListener(new sp7(gq7Var, (byte) 0));
                                    ((FrameLayout) gq7Var.fragmentView).addView(gq7Var.i0, uxe.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (gq7Var.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (gq7Var.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(gq7Var.getThemedColor(ctb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                gq7Var.i0.setVisibility(8);
                                gq7Var.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / nr7.J2));
                                gq7Var.i0.setBackground(new BitmapDrawable(gq7Var.getParentActivity().getResources(), createBitmap));
                                gq7Var.i0.setAlpha(0.0f);
                                gq7Var.i0.setVisibility(0);
                                gq7Var.i0.bringToFront();
                                gq7Var.Z0(false);
                            }
                            ov1 ov1Var = new ov1(bundle);
                            if (gq7Var.presentFragmentAsPreviewWithMenu(ov1Var, actionBarPopupWindow$ActionBarPopupWindowLayout)) {
                                boolean z4 = z2;
                                ov1Var.ia = z4;
                                z = z4;
                            } else {
                                gq7Var.x0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof cq7) {
                    cq7 cq7Var = (cq7) view.getParent();
                    cq7Var.t3 = z;
                    cq7Var.u3 = false;
                    cq7Var.G0();
                    if (cq7Var.getParent() != null) {
                        cq7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof cq7) {
        }
        return Boolean.TRUE;
    }

    public final void G0() {
        xg5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void H0(ix5 ix5Var, hq7 hq7Var) {
        ix5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = hq7Var.b;
            p31 b0 = p31.b0(this);
            ysb ysbVar = this.resourceProvider;
            kp7 kp7Var = new kp7(this, (byte) 5);
            qp7 qp7Var = new qp7(this, hq7Var, (byte) 3);
            int i2 = ig9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new g45(parentActivity, ysbVar, 0L, bArr, qp7Var, b0, kp7Var, i));
        }
    }

    public final /* synthetic */ void I0() {
        this.glassEngine.g();
    }

    public final void J0() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new lp7(this, (byte) 0)), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        vp7 vp7Var;
        dq7 dq7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (dq7Var.l) {
            dq7Var.p |= z;
            return;
        }
        if (z || !dq7Var.n) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.Q)) {
                    return;
                }
                if (!z && (this.R != null || !dq7Var.m)) {
                    return;
                }
            }
            String str = this.Q;
            dq7Var.q = z;
            dq7Var.r = z;
            if (z && (vp7Var = dq7Var.h) != null) {
                vp7Var.setRefreshing(true);
            }
            dq7Var.l = true;
            dq7Var.o = false;
            c1(dq7Var);
            if (z) {
                U0(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : dq7Var.s;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new be7(this, dq7Var, i, str, z)), this.classGuid);
        }
    }

    public final void L0(dq7 dq7Var) {
        cq7 cq7Var;
        int i;
        int i2;
        int i3;
        if (this.h || (cq7Var = dq7Var.f) == null) {
            return;
        }
        int K0 = cq7Var.f3.K0();
        int M0 = dq7Var.f.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                fdc G = dq7Var.f.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof a87) {
                        TLRPC.Message message2 = ((a87) obj).k;
                        if (message == null || (i2 = message2.date) > (i3 = message.date) || (i2 == i3 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                int i4 = message.date;
                feedPosition.date = i4;
                feedPosition.peer = message.peer_id;
                int i5 = message.id;
                feedPosition.id = i5;
                TL_feed.FeedPosition feedPosition2 = dq7Var.t;
                if (feedPosition2 == null || i4 > (i = feedPosition2.date) || (i4 == i && i5 > feedPosition2.id)) {
                    dq7Var.t = feedPosition;
                    mp7 mp7Var = dq7Var.u;
                    if (mp7Var != null) {
                        gl.r(mp7Var);
                    }
                    mp7 mp7Var2 = new mp7(this, dq7Var, (byte) 1);
                    dq7Var.u = mp7Var2;
                    gl.e3(mp7Var2, 500L);
                }
            }
        }
    }

    public final void M0() {
        View m;
        int i = 0;
        while (true) {
            dq7[] dq7VarArr = this.b;
            if (i >= dq7VarArr.length) {
                return;
            }
            cq7 cq7Var = dq7VarArr[i].f;
            if (cq7Var != null) {
                for (int i2 = 0; i2 < cq7Var.getChildCount(); i2++) {
                    View childAt = cq7Var.getChildAt(i2);
                    if (childAt instanceof nb4) {
                        ((nb4) childAt).r();
                    } else if (childAt instanceof ya4) {
                        ((ya4) childAt).p();
                    }
                }
                zp7 zp7Var = this.X[i];
                cq7 cq7Var2 = dq7VarArr[i].f;
                if (zp7Var != null && cq7Var2 != null && (m = cq7Var2.f3.m(zp7Var.e)) != null) {
                    if (!zp7Var.d) {
                        zp7Var.b = Math.round(r5) - ((zp7Var.f + zp7Var.g) - (w0(m, this.U.b) / 2.0f));
                        zp7Var.d = true;
                    }
                    float w0 = ((zp7Var.f + zp7Var.g) - (w0(m, -1.0f) / 2.0f)) + zp7Var.b;
                    zp7Var.a = w0;
                    zp7Var.c = true;
                    cq7Var2.f3.g1(zp7Var.e, Math.round(w0));
                }
            }
            i++;
        }
    }

    public final void N0(hq7 hq7Var) {
        iq7 iq7Var;
        if (TextUtils.isEmpty(hq7Var.f) || getParentActivity() == null) {
            return;
        }
        iq7[] iq7VarArr = this.d0;
        int length = iq7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                iq7Var = null;
                break;
            }
            iq7Var = iq7VarArr[i];
            if (iq7Var != null && (iq7Var.d.contains(hq7Var) || iq7Var.c.contains(hq7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (iq7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = hq7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(iq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        y01.t(getParentActivity(), Uri.parse(hq7Var.f), true, false, false, null, null, false, getMessagesController().l4.J2.f, false, false);
    }

    public final void O0(int i) {
        cq7 cq7Var;
        int height;
        int i2;
        int i3;
        View view;
        Integer num;
        iq7 e0 = e0(i);
        dq7 dq7Var = this.b[i];
        if (e0 != null) {
            ArrayList arrayList = e0.d;
            ArrayList arrayList2 = e0.c;
            if (this.h) {
                return;
            }
            cq7 cq7Var2 = dq7Var.f;
            HashMap hashMap = dq7Var.v;
            if (cq7Var2 == null || !dq7Var.m) {
                return;
            }
            if ((dq7Var.l && dq7Var.q) || dq7Var.o || A0() || (height = (cq7Var = dq7Var.f).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < cq7Var.getChildCount(); i4++) {
                View childAt = cq7Var.getChildAt(i4);
                if (childAt instanceof nb4) {
                    nb4 nb4Var = (nb4) childAt;
                    if (nb4Var.getMessage() != null) {
                        String S0 = S0(nb4Var.getMessage().k);
                        hashMap2.put(S0, childAt);
                        hashMap.put(S0, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = dq7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof a87) {
                    arrayList3.add(S0(((a87) obj).k));
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            int i6 = 1;
            int i7 = -1;
            for (int size2 = arrayList3.size() - 1; size2 >= 0 && i7 < 0; size2--) {
                if (hashMap2.containsKey(arrayList3.get(size2))) {
                    i7 = size2;
                }
            }
            float f = 0.0f;
            while (hashMap.values().iterator().hasNext()) {
                f += ((Integer) r10.next()).intValue();
            }
            float size3 = hashMap.isEmpty() ? height / 4.0f : f / hashMap.size();
            int i8 = 0;
            while (true) {
                if (arrayList2.isEmpty()) {
                    break;
                }
                hq7 hq7Var = arrayList.isEmpty() ? null : (hq7) m00.g(i6, arrayList);
                int indexOf = hq7Var == null ? -1 : arrayList3.indexOf(hq7Var.i);
                if (hq7Var == null) {
                    i2 = i6;
                    i3 = e0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = e0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (hq7Var == null || !dq7Var.n) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (i10 < size4) {
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && hq7Var != null) {
                        break;
                    }
                    if (view2 != null) {
                        view = view2;
                        num = Integer.valueOf(view2.getHeight());
                    } else {
                        view = view2;
                        num = (Integer) hashMap.get(arrayList3.get(i10));
                    }
                    f2 += num != null ? num.intValue() : size3;
                    if (i10 >= i9 && (hq7Var == null || f2 >= (height << 1))) {
                        if (view != null) {
                            if (view.getBottom() >= height) {
                                break;
                            }
                        } else {
                            if (i11 != 0) {
                                break;
                            }
                        }
                    }
                    i10++;
                }
                i10 = -1;
                if (i10 < 0 && hq7Var == null && dq7Var.n) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                hq7 hq7Var2 = (hq7) arrayList2.remove(0);
                hq7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(hq7Var2);
                i6 = i2;
                i8 = i6;
            }
            i2 = i6;
            if (i8 != 0) {
                c1(dq7Var);
            }
            hq7 hq7Var3 = arrayList.isEmpty() ? null : (hq7) m00.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (hq7Var3 == null || (arrayList3.indexOf(hq7Var3.i) <= i7 && !dq7Var.n)) {
                    U0(i);
                }
            }
        }
    }

    @Override // b7d
    public final void P() {
        int i = this.P;
        if (this.O == i) {
            return;
        }
        this.O = i;
        d1(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        if (r10 != false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(int i) {
        oec oecVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<a87> arrayList;
        TLRPC.PhotoSize x;
        mb4 mb4Var;
        if (this.h || i < 0) {
            return;
        }
        dq7[] dq7VarArr = this.b;
        if (i < dq7VarArr.length) {
            dq7 dq7Var = dq7VarArr[i];
            cq7 cq7Var = dq7Var.f;
            ArrayList arrayList2 = dq7Var.a;
            if (cq7Var == null || (oecVar = cq7Var.g3) == null || arrayList2.isEmpty() || (M0 = cq7Var.f3.M0()) < 0) {
                return;
            }
            int[] iArr = this.h0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    fdc G = oecVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof a87) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= arrayList2.size()) {
                                    i3 = -1;
                                    break;
                                } else if (arrayList2.get(i3) == obj) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (i3 >= 0) {
                                i2 = i3 + 1;
                            }
                        }
                    }
                    M0--;
                }
                i2 = 0;
                vd4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof a87) {
                        i4++;
                        a87 a87Var = (a87) obj2;
                        ArrayList arrayList3 = (ArrayList) dq7Var.c.get(a87Var);
                        eq7 eq7Var = (eq7) this.V.get(P0(i, a87Var));
                        if (eq7Var == null) {
                            eq7Var = this.U;
                        }
                        boolean z2 = eq7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(a87Var);
                        ?? r9 = z;
                        for (a87 a87Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = nb4.p0;
                                int Z0 = z2 ? gl.Z0(z) : gl.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo m = nb4.m(a87Var2);
                                dq7 dq7Var2 = dq7Var;
                                if (m != null) {
                                    TLRPC.PhotoSize x2 = vd4.x(m.sizes, Z0, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        mb4Var = new mb4(jq5.i(x2, m), x2);
                                    }
                                    mb4Var = null;
                                } else {
                                    TLRPC.Document F0 = a87Var2.F0();
                                    if (F0 != null && (x = vd4.x(F0.thumbs, Z0, z3, null, true)) != null && x.location != null) {
                                        mb4Var = new mb4(jq5.c(x, F0), x);
                                    }
                                    mb4Var = null;
                                }
                                if (mb4Var == null) {
                                    dq7Var = dq7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = mb4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s = vd4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s)) {
                                        HashMap hashMap = this.g0;
                                        if (!hashMap.containsKey(s)) {
                                            fileLoader.getClass();
                                            if (!vd4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s, new fq7(a87Var, photoSize, i));
                                                fileLoader.X(mb4Var.a, a87Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    dq7Var = dq7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    dq7Var = dq7Var;
                    z = false;
                }
            }
        }
    }

    @Override // b7d
    public final View R() {
        return this.fragmentView;
    }

    public final void R0(ov1 ov1Var, int i, a87 a87Var) {
        fc4 p0 = p0(i, a87Var, "open_post", null);
        dc4 dc4Var = p0.f;
        if (dc4Var != null) {
            ov1Var.Cb = new fz0(dc4Var, new int[]{p0.d}, a87Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        ov1Var.Db = p0;
    }

    public final void T0(fc4 fc4Var) {
        this.a0.b();
        String i = cc4.i(this.currentAccount);
        if (i != null) {
            cc4.e.postRunnable(new vb4(i, fc4Var, (byte) 0));
        }
    }

    public final void U0(int i) {
        iq7 e0 = e0(i);
        if (e0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        byte b = 0;
        ip7 ip7Var = new ip7(this, i, b);
        if (e0.g || e0.h || !e0.c.isEmpty()) {
            return;
        }
        e0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = e0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new hc(b), new td7(e0, ip7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void V0() {
        if (this.f) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet.isEmpty() || hashSet.equals(this.e)) {
            return;
        }
        this.f = true;
        d1(true);
        TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
        tL_feed_setInterestCategories.category_ids.addAll(hashSet);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new bp7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e, lm6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        if (C0(z)) {
            return false;
        }
        if (!this.N) {
            vr1 vr1Var = this.w;
            if (vr1Var == null || vr1Var.q()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1] && !z && this.w.getCurrentPosition() > 0) {
                return false;
            }
        }
        return true;
    }

    public final void W0(String str) {
        if (str.equals(this.Q)) {
            return;
        }
        this.Q = str;
        dq7[] dq7VarArr = this.b;
        dq7 dq7Var = dq7VarArr[2];
        kp7 kp7Var = this.R;
        if (kp7Var != null) {
            gl.r(kp7Var);
        }
        this.R = null;
        dq7Var.a.clear();
        dq7Var.b.clear();
        dq7Var.c.clear();
        dq7Var.d.clear();
        j0(2);
        dq7Var.e.clear();
        dq7Var.i = null;
        byte b = 0;
        dq7Var.m = false;
        dq7Var.o = false;
        dq7Var.n = false;
        dq7Var.p = false;
        c1(dq7Var);
        boolean z = this.M && !TextUtils.isEmpty(this.Q);
        if (this.N != z) {
            this.N = z;
            cq7 cq7Var = dq7VarArr[2].f;
            g0(this.w, !z);
            g0(cq7Var, z);
            if (z) {
                cq7Var.z0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new jp7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kp7 kp7Var2 = new kp7(this, b);
        this.R = kp7Var2;
        gl.e3(kp7Var2, 500L);
    }

    public final float X0(int i) {
        cq7 cq7Var;
        View m;
        int M = gl.M(48.0f);
        if (i < 0 || i >= 2 || (cq7Var = this.b[i].f) == null || cq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (cq7Var.f3.K0() > 0 || (m = cq7Var.f3.m(0)) == null) ? M : Math.max(0, Math.min(M, cq7Var.getPaddingTop() - m.getTop()));
    }

    public final void Y0(int i, a87 a87Var, boolean z) {
        T0(p0(i, a87Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            et2.u(null, 2131747982, p31.b0(this), R.raw.news_thumb_up, 36);
        } else {
            gl.e3(new zg7(this, this.b[i], a87Var, (byte) 10), 420L);
            et2.u(null, 2131747977, p31.b0(this), R.raw.news_thumb_down, 36);
        }
    }

    public final void Z0(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof mm6) {
                    ((mm6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void a1(boolean z) {
        if (this.M == z) {
            return;
        }
        this.M = z;
        if (!z) {
            W0("");
        }
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new jp7(this, (byte) 0));
        this.F.setDuration(350L);
        this.F.setInterpolator(q53.h);
        this.F.start();
    }

    public final void b1(ya4 ya4Var) {
        final hq7 ad = ya4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final ix5 L = ix5.L(this, ya4Var);
                ix5 M = L.M();
                a8 a8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, ve6.M0(2131753741, null), new jo1(L, b), false);
                M.k();
                byte b2 = 3;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = y01.x(parse, null, null, y01.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: pp7
                        public final /* synthetic */ gq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            hq7 hq7Var = ad;
                            ix5 ix5Var = L;
                            gq7 gq7Var = this.b;
                            switch (b3) {
                                case 0:
                                    ix5Var.v();
                                    gq7Var.N0(hq7Var);
                                    break;
                                default:
                                    gq7Var.H0(ix5Var, hq7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        fm textView = a8Var2.getTextView();
                        textView.setMaxWidth(gl.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new qp7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new qp7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, ve6.M0(2131744897, null), new m10(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, ve6.M0(2131751724, null), new qp7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, ve6.M0(2131754939, null), new kp7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, ve6.M0(2131745949, null), new Runnable(this) { // from class: pp7
                        public final /* synthetic */ gq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            hq7 hq7Var = ad;
                            ix5 ix5Var = L;
                            gq7 gq7Var = this.b;
                            switch (b32) {
                                case 0:
                                    ix5Var.v();
                                    gq7Var.N0(hq7Var);
                                    break;
                                default:
                                    gq7Var.H0(ix5Var, hq7Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.G;
                if (linearLayout != null) {
                    a8 a8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof a8) {
                            if (a8Var == null) {
                                a8Var = (a8) linearLayout.getChildAt(i);
                            }
                            a8Var3 = (a8) linearLayout.getChildAt(i);
                        }
                    }
                    if (a8Var != null) {
                        a8Var.m(12, true, a8Var == a8Var3);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.m(12, false, true);
                    }
                }
                int M2 = gl.M(16.0f) + gl.M(8.0f) + (gl.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int s0 = s0() + iArr[1];
                int M3 = gl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.G;
                int height = (this.fragmentView.getRootView().getHeight() - s0) - M3;
                int width = ya4Var.getWidth();
                int height2 = ya4Var.getHeight();
                float M4 = width - gl.M(16.0f);
                float f = width;
                float x = sw6.x((height - M2) - gl.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = gl.M(22.0f) / x;
                v0();
                L.Z(new aq7(M5, x, getThemedColor(ctb.d6)));
                L.x = true;
                L.y = true;
                L.B = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.Q = true;
                L.Z = x;
                L.Y = true;
                L.U = s0;
                L.V = M3;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.N = false;
        this.M = false;
        this.Q = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 11));
        qqa F = this.simpleActionBar.F();
        this.S = F;
        byte b = 1;
        this.L = F.a(1, this.T ? R.drawable.news_compact : R.drawable.news_expanded);
        e1(false);
        g56 g56Var = new g56((byte) 5, context, this);
        hp6 hp6Var = new hp6(this, (byte) 18);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(g56Var, hp6Var);
        int i = ctb.d6;
        aub.h(i, getResourceProvider(), g56Var);
        this.fragmentView = g56Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        vr1 vr1Var = new vr1((byte) 4, context, this);
        this.w = vr1Var;
        vr1Var.setAllowDisallowInterceptTouch(false);
        byte b2 = 3;
        this.w.setAdapter(new mn0(b2, context, this));
        g56Var.addView(this.w, uxe.e(-1, -1, nr7.D1));
        dq7[] dq7VarArr = this.b;
        dq7VarArr[2].f = o0(context, 2);
        dq7VarArr[2].f.setAlpha(0.0f);
        dq7VarArr[2].f.setVisibility(8);
        g56Var.addView(dq7VarArr[2].f, uxe.c(-1.0f, -1));
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        vr1 vr1Var2 = this.w;
        kqa kqaVar = this.simpleActionBar;
        ysb ysbVar = this.resourceProvider;
        baseSimpleGlass.m = g56Var;
        baseSimpleGlass.n = vr1Var2;
        baseSimpleGlass.a.c(vr1Var2);
        baseSimpleGlass.l(g56Var, kqaVar, ysbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(hzd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new og0(this, g56Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        wp7 wp7Var = new wp7(this, context);
        this.K = wp7Var;
        wp7Var.setImportantForAccessibility(2);
        g56Var.addView(this.K, g56Var.indexOfChild(this.simpleActionBar), uxe.e(-1, 0, 48));
        lk3 lk3Var = new lk3(context, this.resourceProvider, b);
        lk3Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        lk3Var.setPivotX(0.0f);
        lk3Var.setPivotY(0.0f);
        String M0 = ve6.M0(2131745556, null);
        l7 l7Var = lk3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(ve6.M0(2131745556, null));
        ul0 c = getBaseSimpleGlass().c.c(lk3Var, null, false);
        c.q(hzd.n(this.resourceProvider));
        lk3Var.setupBlurredBackground(c);
        lk3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ft0(this, (byte) 15));
        lk3Var.setCloseButtonOnClickListener(new kp7(this, (byte) 6));
        lk3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new vk6(this, b2));
        this.y = lk3Var;
        g56Var.addView(lk3Var, g56Var.indexOfChild(this.K), uxe.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        up7 up7Var = new up7(context, this.resourceProvider);
        ul0 c2 = getBaseSimpleGlass().c.c(up7Var, null, false);
        c2.q(hzd.r(this.resourceProvider));
        c2.s(gl.M(18.0f));
        c2.r(gl.M(6.666f));
        up7Var.setBlurredBackground(c2);
        up7Var.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        up7Var.setDelegate(new mi4((Object) this, (byte) 19));
        up7Var.a(0, 0, ve6.M0(2131747984, null));
        up7Var.a(1, 1, ve6.M0(2131754355, null));
        up7Var.G.setItemAnimator(null);
        up7Var.J.f();
        up7Var.j(1.0f, 0);
        this.x = up7Var;
        this.simpleActionBar.addView(up7Var, uxe.e(-2, -2, 1));
        e25 e25Var = new e25();
        this.a = e25Var;
        e25Var.a(getThemedColor(i));
        wl0 wl0Var = new wl0(e25Var, e25Var, e25Var);
        aw8 aw8Var = new aw8(context);
        this.H = aw8Var;
        ul0 c3 = wl0Var.c(aw8Var, new nl0(i, this.resourceProvider), false);
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        this.H.setBackground(c3);
        f4f.b(this.H, 0.02f, 1.2f);
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.I = o51Var;
        o51Var.setUseWrapContent(true);
        this.I.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.I.setRoundRadius(19);
        this.I.i(ve6.M0(2131747975, null), false, true);
        this.I.setShowZero(true);
        this.I.setStateListAnimator(null);
        this.H.addView(this.I, uxe.e(-2, -1, 17));
        this.H.setOnClickListener(new sp7(this, b));
        g56Var.addView(this.H, uxe.e(-2, 60, 81));
        this.J = null;
        d1(false);
        J0();
        setBulletinDelegate(new fy(this, (byte) 13));
        return g56Var;
    }

    public final void d1(boolean z) {
        int t0;
        boolean z0 = z0();
        if (this.H != null) {
            Boolean bool = this.J;
            if (bool == null || bool.booleanValue() != z0) {
                this.J = Boolean.valueOf(z0);
                this.H.animate().cancel();
                aw8 aw8Var = this.H;
                if (!z) {
                    aw8Var.setAlpha(z0 ? 1.0f : 0.0f);
                    this.H.setScaleX(z0 ? 1.0f : 0.7f);
                    this.H.setScaleY(z0 ? 1.0f : 0.7f);
                    this.H.setTranslationY(z0 ? 0.0f : gl.M(10.0f));
                    this.H.setVisibility(z0 ? 0 : 8);
                } else if (z0) {
                    if (aw8Var.getVisibility() != 0) {
                        this.H.setAlpha(0.0f);
                        this.H.setScaleX(0.7f);
                        this.H.setScaleY(0.7f);
                        this.H.setTranslationY(gl.M(10.0f));
                    }
                    this.H.setVisibility(0);
                    this.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q53.h).withEndAction(null).start();
                } else {
                    aw8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(gl.M(10.0f)).setDuration(320L).setInterpolator(q53.h).withEndAction(new kp7(this, (byte) 4)).start();
                }
            }
            this.H.setEnabled(!this.f);
            this.I.setLoading(this.f);
            o51 o51Var = this.I;
            HashSet hashSet = this.d;
            o51Var.c(hashSet.size(), z);
            this.H.setContentDescription(ve6.M0(2131747975, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.bottomMargin = gl.M(72.0f) + this.G;
            this.H.setLayoutParams(layoutParams);
        }
        int i = 0;
        while (true) {
            dq7[] dq7VarArr = this.b;
            if (i >= dq7VarArr.length) {
                return;
            }
            dq7 dq7Var = dq7VarArr[i];
            if (dq7Var.f != null && dq7Var.f.getPaddingBottom() != (t0 = t0(i))) {
                cq7 cq7Var = dq7Var.f;
                cq7Var.setPadding(0, cq7Var.getPaddingTop(), 0, t0);
                ViewGroup viewGroup = dq7Var.i;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i++;
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.Q) {
            K0(1, true);
            return;
        }
        if (i == 1) {
            long longValue = ((Long) objArr[0]).longValue();
            if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
                return;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
            if (!ae2.V(M0) || ae2.r0(M0)) {
                return;
            }
            dq7 dq7Var = this.b[1];
            if (dq7Var.m) {
                if (dq7Var.l && dq7Var.q) {
                    return;
                }
                ArrayList arrayList = (ArrayList) objArr[1];
                cq7 cq7Var = dq7Var.f;
                boolean z = (cq7Var == null || cq7Var.canScrollVertically(-1)) ? false : true;
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Message message = ((a87) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && f0(dq7Var, message, 0)) {
                        i3++;
                    }
                }
                if (i3 > 0) {
                    c1(dq7Var);
                    if (z) {
                        dq7Var.f.z0(0);
                    }
                }
            }
        }
    }

    public final iq7 e0(int i) {
        if (i < 0) {
            return null;
        }
        iq7[] iq7VarArr = this.d0;
        if (i >= iq7VarArr.length) {
            return null;
        }
        if (iq7VarArr[i] == null) {
            iq7VarArr[i] = new iq7(this.currentAccount, i == 0);
        }
        return iq7VarArr[i];
    }

    public final void e1(boolean z) {
        rqa rqaVar = this.L;
        if (rqaVar != null) {
            rqaVar.setContentDescription(ve6.M0(this.T ? 2131747988 : 2131747985, null));
            u69 iconView = this.L.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.e0 == null) {
                r69 r69Var = new r69(R.raw.media_shrink, gl.M(24.0f), gl.M(24.0f));
                r69Var.M(iconView);
                r69Var.E(true);
                r69Var.h = true;
                r69Var.F(0);
                this.e0 = r69Var;
                r69 r69Var2 = new r69(R.raw.media_enlarge, gl.M(24.0f), gl.M(24.0f));
                r69Var2.M(iconView);
                r69Var2.E(true);
                r69Var2.h = true;
                r69Var2.F(0);
                this.f0 = r69Var2;
            }
            r69 r69Var3 = this.T ? this.f0 : this.e0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                r69Var3.stop();
                r69Var3.I(r69Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(r69Var3);
            } else {
                this.e0.H(0);
                this.f0.H(0);
                iconView.setImageDrawable(r69Var3);
                r69Var3.start();
            }
        }
    }

    public final boolean f0(dq7 dq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = a87.B0(message) + ":" + message.id;
            HashSet hashSet = dq7Var.b;
            ArrayList arrayList = dq7Var.a;
            if (hashSet.add(str)) {
                a87 a87Var = new a87(this.currentAccount, message, false, false);
                if (dq7Var == this.b[2]) {
                    a87Var.J5(this.Q, true);
                }
                HashMap hashMap = dq7Var.e;
                String S0 = S0(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(S0);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(S0, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = a87.B0(a87Var.k);
                    long j = a87Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = dq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof a87) {
                            a87 a87Var2 = (a87) obj;
                            TLRPC.Message message2 = a87Var2.k;
                            if (message2.grouped_id == j && a87.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(a87Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = of4.u(a87Var2);
                                }
                                arrayList2.add(a87Var);
                                Collections.sort(arrayList2, new jc6((byte) 29));
                                if (!TextUtils.isEmpty(a87Var2.k.message) || TextUtils.isEmpty(a87Var.k.message)) {
                                    a87Var = a87Var2;
                                } else {
                                    identityHashMap.remove(a87Var2);
                                    arrayList.set(i2, a87Var);
                                }
                                identityHashMap.put(a87Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(a87Var);
                    return true;
                }
                arrayList.add(i, a87Var);
                return true;
            }
        }
        return false;
    }

    public final void f1(int i) {
        dq7 dq7Var;
        String str;
        dq7 dq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        cq7 cq7Var = dq7Var2.f;
        int i2 = 0;
        while (cq7Var != null && i2 < cq7Var.getChildCount()) {
            View childAt = cq7Var.getChildAt(i2);
            if (childAt instanceof nb4) {
                nb4 nb4Var = (nb4) childAt;
                if (nb4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    a87 message = nb4Var.getMessage();
                    float y = childAt.getY() + cq7Var.getTranslationY();
                    dc4 dc4Var = (dc4) dq7Var2.d.get(S0(message.k));
                    long B0 = a87.B0(message.k);
                    Integer num = (Integer) dq7Var2.e.get(S0(message.k));
                    int intValue = num != null ? num.intValue() : message.e1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = cq7Var.getPaddingTop();
                    dq7Var = dq7Var2;
                    float height2 = cq7Var.getHeight() - Math.max(cq7Var.getPaddingBottom(), this.O);
                    if (dc4Var == null) {
                        dc4Var = j0;
                    }
                    a87 message2 = nb4Var.getMessage();
                    if (B0(i, message2)) {
                        eq7 eq7Var = (eq7) this.W.get(P0(i, message2));
                        str = (!nb4Var.M || nb4Var.b0 <= nb4Var.c0 || (eq7Var != null && eq7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    ec4 a = yqe.a(B0, intValue, j, y, height, paddingTop, height2, new dc4(dc4Var.a, dc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    dq7Var2 = dq7Var;
                }
            }
            dq7Var = dq7Var2;
            i2++;
            dq7Var2 = dq7Var;
        }
        this.Y[i].a.d(arrayList);
    }

    public final void g1() {
        vr1 vr1Var;
        if (this.y == null || (vr1Var = this.w) == null) {
            return;
        }
        int currentPosition = vr1Var.getCurrentPosition();
        float positionAnimated = this.w.getPositionAnimated();
        float f = currentPosition;
        float S1 = gl.S1(X0(currentPosition), X0(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = gl.M(48.0f);
        float s0 = (s0() - gl.M(9.0f)) - S1;
        float u0 = u0();
        this.y.setTranslationY(gl.S1(s0, u0, this.E));
        this.w.setTranslationY((u0 - s0) * this.E);
        float S12 = gl.S1(1.0f - (S1 / M), 1.0f, this.E);
        this.y.setAlpha(S12);
        this.y.setVisibility(S12 > 0.0f ? 0 : 4);
        this.y.setBlurredBackgroundVisibility(this.E);
        this.y.setTranslationZ(this.E > 0.0f ? gl.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.E;
        up7 up7Var = this.x;
        if (up7Var != null) {
            up7Var.setAlpha(f2);
        }
        qqa qqaVar = this.S;
        if (qqaVar != null) {
            qqaVar.setAlpha(f2);
            this.S.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.setMenuPillAlpha(f2);
        }
    }

    public final void i0(fc4 fc4Var, boolean z, String str) {
        this.a0.a(fc4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        cc4.c(this.currentAccount, fc4Var, str);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // lm6
    public final h25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(int i) {
        this.h0[i] = -1;
        dq7 dq7Var = this.b[i];
        Iterator it = this.g0.entrySet().iterator();
        while (it.hasNext()) {
            fq7 fq7Var = (fq7) ((Map.Entry) it.next()).getValue();
            if (fq7Var.c == i) {
                ArrayList arrayList = dq7Var.a;
                a87 a87Var = fq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == a87Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(fq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void k0() {
        lk3 lk3Var = this.y;
        if (lk3Var == null || !this.M) {
            return;
        }
        lk3Var.post(new gg7(lk3Var, (byte) 9));
        this.y.r.getText().clear();
        gl.u1(this.y.r);
        this.y.r.clearFocus();
        this.y.setCloseButtonVisible(false);
        a1(false);
    }

    public final void l0(String str) {
        if (gl.g(str)) {
            p31.b0(this).i(ve6.M0(2131743839, null)).j();
        }
    }

    public final FrameLayout m0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(gl.M(24.0f), gl.M(24.0f), gl.M(24.0f), gl.M(24.0f));
        frameLayout.addView(linearLayout, uxe.e(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        linearLayout.addView(ne0Var, uxe.r(nr7.N1, nr7.N1, 1));
        ov6.d0(this.currentAccount).f2(ne0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(i == 1 ? 2131747990 : i == 2 ? 2131747991 : 2131747992, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        aub.X(textView, ctb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = yo8.m(linearLayout, textView, uxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(ve6.M0(i == 1 ? 2131747993 : i == 2 ? 2131747994 : 2131747995, null));
        m.setTextSize(14.0f);
        aub.X(m, ctb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, uxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final uh2 n0(Context context) {
        u69 u69Var = new u69(context);
        u69Var.f(R.raw.utyan_empty, nr7.N1, nr7.N1, null);
        u69Var.d();
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131745520, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        aub.X(textView, ctb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ve6.M0(2131745527, null));
        textView2.setTextSize(14.0f);
        aub.X(textView2, ctb.y6, getResourceProvider());
        textView2.setGravity(17);
        uh2 uh2Var = new uh2(context, textView, textView2, u69Var);
        uh2Var.setOrientation(1);
        uh2Var.setGravity(17);
        uh2Var.setPadding(gl.M(24.0f), gl.M(12.0f), gl.M(24.0f), gl.M(12.0f));
        uh2Var.addView(u69Var, uxe.t(nr7.N1, nr7.N1, 1, 0, 0, 0, 16));
        uh2Var.addView(textView, uxe.o(-1, -2));
        uh2Var.addView(textView2, uxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return uh2Var;
    }

    @Override // b7d
    public final void o(e8d e8dVar) {
        int i = e8dVar.a.f(8).d;
        if (this.O == i) {
            return;
        }
        this.O = i;
        d1(false);
    }

    public final cq7 o0(Context context, int i) {
        dq7 dq7Var = this.b[i];
        cq7 cq7Var = new cq7(this, context, i, new f((Object) this, i, (Object) dq7Var, (Object) context, (byte) 7), new af((Object) this, i, (Object) dq7Var, (byte) 10), new vg((Object) this, i, (byte) 16));
        cq7Var.setClipToPadding(false);
        cq7Var.setPadding(0, s0(), 0, t0(i));
        cq7Var.j(new xp7(this, i, cq7Var, dq7Var));
        this.glassEngine.b(cq7Var);
        return cq7Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.M) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        k0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, nr7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        while (true) {
            bc4[] bc4VarArr = this.Y;
            if (i >= bc4VarArr.length) {
                break;
            }
            bc4VarArr[i] = new bc4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        gl.e3(this.Z, 100L);
        String i2 = cc4.i(this.currentAccount);
        if (i2 != null) {
            cc4.e.postRunnable(new uv2(i2, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.g0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((fq7) it.next()).b);
        }
        hashMap.clear();
        x0();
        this.h = true;
        gl.r(this.Z);
        lc4 lc4Var = this.a0;
        lc4Var.e &= lc4Var.d;
        lc4Var.b();
        for (bc4 bc4Var : this.Y) {
            bc4Var.a.b(false);
            bc4Var.a();
        }
        tua tuaVar = this.U.c;
        if (tuaVar != null) {
            tuaVar.d();
        }
        Iterator it2 = this.V.values().iterator();
        while (it2.hasNext()) {
            tua tuaVar2 = ((eq7) it2.next()).c;
            if (tuaVar2 != null) {
                tuaVar2.d();
            }
        }
        Iterator it3 = this.W.values().iterator();
        while (it3.hasNext()) {
            tua tuaVar3 = ((eq7) it3.next()).c;
            if (tuaVar3 != null) {
                tuaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        kp7 kp7Var = this.R;
        if (kp7Var != null) {
            gl.r(kp7Var);
        }
        getNotificationCenter().n(this, nr7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (dq7 dq7Var : this.b) {
            mp7 mp7Var = dq7Var.u;
            if (mp7Var != null) {
                gl.r(mp7Var);
                dq7Var.u.run();
            }
            dq7Var.f = null;
            dq7Var.g = null;
            dq7Var.h = null;
            dq7Var.i = null;
            dq7Var.j = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            e25 e25Var = this.a;
            if (e25Var != null) {
                e25Var.a(getThemedColor(ctb.d6));
            }
            lk3 lk3Var = this.y;
            if (lk3Var != null) {
                lk3Var.updateColors();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            x0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        sb sbVar = this.i0;
        if (sbVar == null || sbVar.getVisibility() != 0) {
            return;
        }
        sb sbVar2 = this.i0;
        if (z) {
            f = 1.0f - f;
        }
        sbVar2.setAlpha(f);
    }

    public final fc4 p0(int i, a87 a87Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-a87.B0(a87Var.k)));
        long B0 = a87.B0(a87Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        dq7[] dq7VarArr = this.b;
        Integer num = (Integer) dq7VarArr[i].e.get(S0(a87Var.k));
        return new fc4(B0, j, num != null ? num.intValue() : a87Var.e1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (dc4) dq7VarArr[i].d.get(S0(a87Var.k)), cc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout q0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(gl.M(220.0f));
        linearLayout.setMinimumHeight(gl.M(64.0f));
        int themedColor = getThemedColor(ctb.F8);
        int themedColor2 = getThemedColor(ctb.E8);
        int themedColor3 = getThemedColor(ctb.I5);
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 2) {
                return linearLayout;
            }
            boolean z = i2 == 0;
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(z ? R.drawable.msg_rate_up : R.drawable.msg_rate_down);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, uxe.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(ve6.M0(z ? 2131747983 : 2131747978, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, uxe.t(-2, -2, 1, 0, 3, 0, 0));
            float M = gl.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new lx2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, uxe.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void r0(int i, a87 a87Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-a87.B0(a87Var.k)));
        if (TextUtils.isEmpty(ae2.K(M0, false))) {
            sb = null;
        } else {
            String K = ae2.K(getMessagesController().M0(Long.valueOf(-a87.B0(a87Var.k))), false);
            String k = m00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = m00.l(k, "c/");
                l.append(-a87.B0(a87Var.k));
                l.append("/");
                l.append(a87Var.e1());
                sb = l.toString();
            } else {
                StringBuilder p = yo8.p(k, K, "/");
                p.append(a87Var.e1());
                sb = p.toString();
            }
        }
        ija ijaVar = new ija(getParentActivity(), arrayList, null, ae2.V(M0), sb, false, this.resourceProvider);
        ijaVar.j2 = new jp((Object) this, i, (Object) a87Var, (byte) 11);
        showDialog(ijaVar);
    }

    public final int s0() {
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (kqaVar.getOccupyStatusBar() ? gl.m : 0);
    }

    public final int t0(int i) {
        int M = gl.M((z0() ? 60 : 0) + 72) + this.G;
        return i == 2 ? Math.max(M, this.O) : M;
    }

    @Override // lm6
    public final void u() {
        int currentPosition;
        dq7 dq7Var;
        cq7 cq7Var;
        if (this.N) {
            currentPosition = 2;
        } else {
            vr1 vr1Var = this.w;
            currentPosition = vr1Var != null ? vr1Var.getCurrentPosition() : -1;
        }
        if (currentPosition < 0 || (cq7Var = (dq7Var = this.b[currentPosition]).f) == null) {
            return;
        }
        if (cq7Var.f3.K0() < 2) {
            dq7Var.f.C0(0);
            return;
        }
        this.X[currentPosition] = null;
        lz6 lz6Var = dq7Var.g;
        if (lz6Var == null) {
            cq7 cq7Var2 = dq7Var.f;
            lz6Var = new lz6(cq7Var2, cq7Var2.f3);
            dq7Var.g = lz6Var;
        }
        lz6Var.o(1);
        dq7Var.g.n(0, 0, false, false);
    }

    public final int u0() {
        kqa kqaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - gl.M(48.0f)) / 2) + ((kqaVar == null || !kqaVar.getOccupyStatusBar()) ? 0 : gl.m);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void x0() {
        sb sbVar = this.i0;
        if (sbVar == null || sbVar.getVisibility() != 0) {
            return;
        }
        this.i0.setVisibility(8);
        this.i0.setBackground(null);
        Z0(true);
    }

    public final boolean y0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.Q)) {
            return false;
        }
        dq7 dq7Var = this.b[i];
        if (!dq7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !dq7Var.q) {
            return dq7Var.l || !dq7Var.m;
        }
        return false;
    }

    public final boolean z0() {
        if (this.f) {
            return true;
        }
        HashSet hashSet = this.d;
        return (hashSet.isEmpty() || hashSet.equals(this.e)) ? false : true;
    }

    @Override // b7d
    public final void w() {
    }
}
