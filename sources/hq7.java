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
import androidx.recyclerview.widget.RecyclerView;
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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hq7 extends e implements km6, kr7, c7d {
    public static final cc4 l0 = new cc4(null, 0, null);
    public lk3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public bw8 I;
    public o51 J;
    public Boolean K;
    public xp7 L;
    public sqa M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public kp7 S;
    public rqa T;
    public boolean U;
    public final fq7 V;
    public final HashMap W;
    public final HashMap X;
    public final aq7[] Y;
    public final ac4[] Z;
    public d25 a;
    public final kp7 a0;
    public final eq7[] b;
    public final kc4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public final jq7[] f0;
    public t69 g0;
    public boolean h;
    public t69 h0;
    public final HashMap i0;
    public final int[] j0;
    public sb k0;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public vr1 x;
    public vp7 y;

    public hq7() {
        super(null);
        byte b = 0;
        this.b = new eq7[]{new eq7(), new eq7(), new eq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = wja.S0;
        this.R = "";
        boolean z = fg7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new fq7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new aq7[3];
        this.Z = new ac4[3];
        this.a0 = new kp7(this, (byte) 7);
        this.b0 = new kc4(new dt3((byte) 23), new vb4(bc4.i(this.currentAccount), b));
        this.e0 = -1;
        this.f0 = new jq7[2];
        this.i0 = new HashMap();
        this.j0 = new int[]{-1, -1, -1};
    }

    public static float C0(View view, float f) {
        int height;
        if (view instanceof mb4) {
            mb4 mb4Var = (mb4) view;
            if (f < 0.0f) {
                f = mb4Var.getProgress();
            }
            height = gl.V1(Math.max(0.0f, Math.min(1.0f, f)), mb4Var.W, mb4Var.a0);
        } else {
            if (view instanceof xa4) {
                xa4 xa4Var = (xa4) view;
                if (f < 0.0f) {
                    f = xa4Var.getProgress();
                }
                return (1.0f - xa4Var.g0) * gl.V1(Math.max(0.0f, Math.min(1.0f, f)), xa4Var.S.p, xa4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static boolean H0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static TLRPC.Message X0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.Message message = (TLRPC.Message) obj;
            if (message != null && !TextUtils.isEmpty(message.message)) {
                return message;
            }
        }
        return (TLRPC.Message) arrayList.get(0);
    }

    public static String Z0(int i, z77 z77Var) {
        return i + "_" + z77.B0(z77Var.k) + "_" + z77Var.e1();
    }

    public static String c1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(z77.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void h0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(q53.h).withEndAction(z ? null : new ja7(viewGroup, (byte) 10)).start();
    }

    public static void i0(eq7 eq7Var, List list, cc4 cc4Var) {
        HashMap hashMap = eq7Var.d;
        if (cc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(c1(message))) {
                    hashMap.put(c1(message), cc4Var);
                }
            }
        }
    }

    public static void p1(eq7 eq7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = eq7Var.a;
            HashSet hashSet = eq7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof z77) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                z77 z77Var = (z77) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) eq7Var.c.remove(z77Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        z77 z77Var2 = (z77) obj;
                        if (z77Var2 != null && z77Var2.k != null) {
                            hashSet.remove(z77.B0(z77Var2.k) + ":" + z77Var2.k.id);
                        }
                    }
                } else if (z77Var.k != null) {
                    hashSet.remove(z77.B0(z77Var.k) + ":" + z77Var.k.id);
                }
                i = i3;
            }
            i++;
        }
    }

    public static void q1(eq7 eq7Var) {
        dq7 dq7Var = eq7Var.g;
        if (dq7Var != null) {
            dq7Var.g3.O(true);
        }
    }

    @Override // km6
    public final g25 A() {
        return getBaseSimpleGlass().f();
    }

    public final int A0() {
        lqa lqaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - gl.M(48.0f)) / 2) + ((lqaVar == null || !lqaVar.getOccupyStatusBar()) ? 0 : gl.m);
    }

    public final void B0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void D0() {
        sb sbVar = this.k0;
        if (sbVar == null || sbVar.getVisibility() != 0) {
            return;
        }
        this.k0.setVisibility(8);
        this.k0.setBackground(null);
        l1(true);
    }

    public final boolean E0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return false;
        }
        eq7 eq7Var = this.b[i];
        if ((i != 2 && !eq7Var.A) || !eq7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !eq7Var.x) {
            return eq7Var.s || !eq7Var.t;
        }
        return false;
    }

    public final boolean F0() {
        if (this.f) {
            return true;
        }
        HashSet hashSet = this.d;
        return (hashSet.isEmpty() || hashSet.equals(this.e)) ? false : true;
    }

    @Override // km6
    public final void G() {
        m0();
        vr1 vr1Var = this.x;
        if (vr1Var != null) {
            T0(vr1Var.getCurrentPosition());
        }
    }

    public final boolean G0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((fq7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((fq7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean I0(int i, z77 z77Var) {
        fq7 fq7Var = (fq7) this.W.get(Z0(i, z77Var));
        return (fq7Var != null ? fq7Var.b : this.V.b) > 0.5f;
    }

    public final boolean J0(boolean z) {
        dq7 dq7Var;
        eq7 eq7Var;
        if (ue6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        eq7[] eq7VarArr = this.b;
        if (z2) {
            eq7Var = eq7VarArr[2];
        } else {
            vr1 vr1Var = this.x;
            if (vr1Var == null) {
                dq7Var = null;
                return zo8.A(dq7Var) && dq7Var.o3;
            }
            eq7Var = eq7VarArr[vr1Var.getCurrentPosition()];
        }
        dq7Var = eq7Var.g;
        if (zo8.A(dq7Var)) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0185, code lost:
    
        if (r19 != 2) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(int i, eq7 eq7Var, Context context, ArrayList arrayList) {
        int i2;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        jq7 f0 = f0(i);
        boolean z3 = f0 != null;
        HashMap hashMap = new HashMap();
        if (f0 != null) {
            ArrayList arrayList3 = f0.d;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                iq7 iq7Var = (iq7) obj;
                if (!iq7Var.j && (str = iq7Var.i) != null) {
                    hashMap.put(str, iq7Var);
                }
            }
        }
        wa4 wa4Var = new wa4();
        wa4Var.a = z3;
        wa4Var.c = nld.c[0];
        wa4Var.d = false;
        wa4Var.b = (byte) 4;
        ArrayList arrayList4 = eq7Var.a;
        int size2 = arrayList4.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList4.get(i4);
            i4++;
            if (obj2 instanceof z77) {
                z77 z77Var = (z77) obj2;
                ArrayList arrayList5 = (ArrayList) eq7Var.c.get(z77Var);
                int i5 = hb4.b;
                hdc L = hdc.L(hb4.class);
                L.H = z77Var;
                L.I = arrayList5 == null ? null : new ArrayList(arrayList5);
                L.d = z77Var.e1();
                arrayList2 = arrayList4;
                L.C = z77.B0(z77Var.k);
                arrayList.add(L);
                iq7 iq7Var2 = (!z3 || hashMap.isEmpty()) ? null : (iq7) hashMap.get(c1(z77Var.k));
                if (iq7Var2 != null) {
                    int i6 = ta4.b;
                    hdc L2 = hdc.L(ta4.class);
                    L2.H = iq7Var2;
                    L2.I = wa4Var;
                    z2 = z3;
                    L2.d = (int) (-(iq7Var2.a + 1000));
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
                    int i7 = ya4.b;
                    hdc L3 = hdc.L(ya4.class);
                    L3.H = new za4(arrayList6, this.d, vl7Var);
                    arrayList.add(L3);
                } else if (this.r) {
                    arrayList.add(hdc.e(-2, ue6.M0(2131745766, null)));
                }
            }
            arrayList4 = arrayList2;
            z3 = z2;
        }
        if (E0(i)) {
            if (eq7Var.q == null) {
                rm4 rm4Var = new rm4(context, this.resourceProvider);
                eq7Var.q = rm4Var;
                rm4Var.setViewType(39);
                z = false;
                eq7Var.q.setIsSingleCell(false);
            } else {
                z = false;
            }
            arrayList.add(hdc.r(eq7Var.q, z));
        } else if ((i == 2 || (!eq7Var.x && eq7Var.A)) && (eq7Var.s || !eq7Var.t)) {
            arrayList.add(hdc.q(-10, 39));
        } else if (eq7Var.v) {
            ViewGroup viewGroup = eq7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? q0(context) : p0(context, eq7Var.r);
                eq7Var.p = viewGroup;
            }
            arrayList.add(hdc.r(viewGroup, true));
        } else if (!eq7Var.s && eq7Var.t) {
            if (!arrayList.isEmpty()) {
                i2 = eq7Var.u ? 2 : 2;
            }
            if (eq7Var.p == null) {
                eq7Var.p = i == i2 ? q0(context) : p0(context, eq7Var.r);
            }
            if (arrayList.isEmpty()) {
                arrayList.add(hdc.r(eq7Var.p, true));
            } else {
                ((hdc) m00.g(1, arrayList)).j = true;
                ViewGroup viewGroup2 = eq7Var.p;
                hdc hdcVar = new hdc(-1);
                hdcVar.c = viewGroup2;
                hdcVar.A = -2;
                arrayList.add(hdcVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((hdc) m00.g(1, arrayList)).j = true;
    }

    public final void L0(int i, eq7 eq7Var, hdc hdcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof xa4) {
            xa4 xa4Var = (xa4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = xa4Var.Q;
            ua4 ua4Var = xa4Var.S;
            float f4 = ua4Var.i;
            ua4 ua4Var2 = xa4Var.T;
            float S1 = gl.S1(f4, ua4Var2.i, f3);
            float S12 = gl.S1(ua4Var.j, ua4Var2.j, f3);
            RectF rectF = xa4Var.y;
            rectF.set(S1 - gl.M(8.0f), S12 - gl.M(16.0f), S1 + xa4Var.b0 + gl.M(8.0f), S12 + gl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && xa4Var.K.b != 4) {
                xa4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!xa4Var.a() || xa4Var.K.b != 3 || !xa4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = ua4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        xa4.l(f3, rectF, ua4Var.e[i3], rectFArr[i3]);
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
                n1(xa4Var);
                return;
            }
            if (i2 == 1) {
                wg5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            iq7 ad = xa4Var.getAd();
            if (ad != null) {
                W0(ad);
                return;
            }
            return;
        }
        Object obj = hdcVar.H;
        int i4 = -1;
        if (!(obj instanceof z77)) {
            int i5 = hdcVar.d;
            if (i5 == -1) {
                R0(i, eq7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    Q0();
                    return;
                }
                return;
            }
        }
        z77 z77Var = (z77) obj;
        mb4 mb4Var = view instanceof mb4 ? (mb4) view : null;
        if (mb4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            fb4 fb4Var = mb4Var.E;
            if (mb4Var.T >= 1.0f && fb4Var.getVisibility() == 0 && floatValue4 >= fb4Var.getTop() && floatValue4 <= fb4Var.getBottom()) {
                float scrollX = (floatValue3 + fb4Var.getScrollX()) - mb4.j();
                int i6 = 0;
                while (true) {
                    int[] iArr = mb4Var.h0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + mb4Var.i0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(mb4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = bc4.f((z77) arrayList.get(i4));
            z77 message = mb4Var.getMessage();
            ec4 t0 = f5 != null ? t0(i, message, "open_media", f5) : null;
            z77 z77Var2 = (z77) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, z77.B0(z77Var2.k), 0L, 0L, new up7(this, i, message)) || t0 == null) {
                return;
            }
            j0(t0, true, null);
            return;
        }
        if (mb4Var != null && mb4Var.T > 0.5f && mb4Var.N && mb4Var.d0 > mb4Var.e0 && mb4Var.U < 1.0f) {
            String Z0 = Z0(i, z77Var);
            HashMap hashMap = this.X;
            fq7 fq7Var = (fq7) hashMap.get(Z0);
            if (fq7Var == null || fq7Var.b < 1.0f) {
                d1(t0(i, z77Var, "expand", null));
            }
            if (fq7Var == null) {
                fq7Var = new fq7(this, 0.0f, 0.0f);
                hashMap.put(Z0, fq7Var);
            }
            fq7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = z77.B0(z77Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", z77Var.e1());
        bundle.putBoolean("from_news", true);
        bundle.putBoolean("for_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            ov1 ov1Var = new ov1(bundle);
            ov1Var.vb = z77Var;
            this.b0.b();
            b1(ov1Var, i, z77Var);
            presentFragment(ov1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean M0(final int i, hdc hdcVar, View view) {
        hx5 hx5Var;
        boolean z;
        byte b;
        final hq7 hq7Var = this;
        final byte b2 = 1;
        final byte b3 = 0;
        if (view instanceof xa4) {
            hq7Var.n1((xa4) view);
        } else {
            Object obj = hdcVar.H;
            if (!(obj instanceof z77) || !(view instanceof mb4)) {
                return Boolean.FALSE;
            }
            mb4 mb4Var = (mb4) view;
            final z77 z77Var = (z77) obj;
            ArrayList arrayList = (ArrayList) hdcVar.I;
            fq7 fq7Var = (fq7) hq7Var.W.get(Z0(i, z77Var));
            if (fq7Var == null) {
                fq7Var = hq7Var.V;
            }
            if (!fq7Var.b() && hq7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(z77Var));
                }
                ArrayList arrayList2 = arrayList;
                if (hq7Var.I0(i, z77Var)) {
                    final hx5 K = hx5.K(hq7Var, mb4Var);
                    if (z2) {
                        final byte b4 = 0;
                        Runnable runnable = new Runnable(hq7Var) { // from class: pp7
                            public final /* synthetic */ hq7 b;

                            {
                                this.b = hq7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                z77 z77Var2 = z77Var;
                                int i2 = i;
                                hx5 hx5Var2 = K;
                                hq7 hq7Var2 = this.b;
                                hq7Var2.getClass();
                                switch (b5) {
                                    case 0:
                                        hx5Var2.v();
                                        hq7Var2.k1(i2, z77Var2, true);
                                        break;
                                    default:
                                        hx5Var2.v();
                                        hq7Var2.k1(i2, z77Var2, false);
                                        break;
                                }
                            }
                        };
                        final byte b5 = 1;
                        hq7Var = this;
                        Runnable runnable2 = new Runnable(hq7Var) { // from class: pp7
                            public final /* synthetic */ hq7 b;

                            {
                                this.b = hq7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                z77 z77Var2 = z77Var;
                                int i2 = i;
                                hx5 hx5Var2 = K;
                                hq7 hq7Var2 = this.b;
                                hq7Var2.getClass();
                                switch (b52) {
                                    case 0:
                                        hx5Var2.v();
                                        hq7Var2.k1(i2, z77Var2, true);
                                        break;
                                    default:
                                        hx5Var2.v();
                                        hq7Var2.k1(i2, z77Var2, false);
                                        break;
                                }
                            }
                        };
                        hx5Var = K;
                        z77Var = z77Var;
                        hx5Var.q(hq7Var.u0(22, runnable, runnable2));
                        hx5Var.k();
                    } else {
                        hx5Var = K;
                    }
                    hx5Var.b(R.drawable.msg_share, ue6.M0(2131745174, null), new qp7(hq7Var, i, z77Var, arrayList2, (byte) 0), false);
                    int M = gl.M(16.0f) + gl.M(48.0f) + (z2 ? gl.M(72.0f) : 0);
                    int[] iArr = new int[2];
                    hq7Var.fragmentView.getLocationInWindow(iArr);
                    int x0 = hq7Var.x0() + iArr[1];
                    int M2 = gl.M(72.0f) + ((hq7Var.fragmentView.getRootView().getHeight() - iArr[1]) - hq7Var.fragmentView.getHeight()) + hq7Var.H;
                    int height = (hq7Var.fragmentView.getRootView().getHeight() - x0) - M2;
                    float x = rw6.x((height - M) - gl.M(16.0f), mb4Var.getHeight(), (r5 - gl.M(16.0f)) / mb4Var.getWidth(), 0.3f);
                    float M3 = gl.M(22.0f) / x;
                    hx5Var.Z(new bq7(M3, x, hq7Var.getThemedColor(etb.d6)));
                    hx5Var.A = gl.M(22.0f);
                    z = true;
                    hx5Var.x = true;
                    hx5Var.y = true;
                    hx5Var.B = 0.5f;
                    hx5Var.l = (int) M3;
                    hx5Var.k = 0;
                    hx5Var.u = true;
                    hx5Var.v = true;
                    hx5Var.Q = true;
                    hx5Var.Z = x;
                    hx5Var.Y = true;
                    hx5Var.U = x0;
                    hx5Var.V = M2;
                    hx5Var.h0 = true;
                    hx5Var.a0 = true;
                    hx5Var.c0();
                } else if (hq7Var.getParentActivity() != null) {
                    Point point = gl.q;
                    if (point.x <= point.y) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -z77.B0(z77Var.k));
                        bundle.putInt("message_id", z77Var.e1());
                        if (hq7Var.getMessagesController().C(bundle, hq7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, hq7Var.resourceProvider, hq7Var.getParentActivity());
                            byte b6 = 12;
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(hq7Var.u0(12, new Runnable(hq7Var) { // from class: tp7
                                    public final /* synthetic */ hq7 b;

                                    {
                                        this.b = hq7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b3;
                                        z77 z77Var2 = z77Var;
                                        int i2 = i;
                                        hq7 hq7Var2 = this.b;
                                        switch (b7) {
                                            case 0:
                                                hq7Var2.finishPreviewFragment();
                                                hq7Var2.k1(i2, z77Var2, true);
                                                break;
                                            default:
                                                hq7Var2.finishPreviewFragment();
                                                hq7Var2.k1(i2, z77Var2, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(hq7Var) { // from class: tp7
                                    public final /* synthetic */ hq7 b;

                                    {
                                        this.b = hq7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b2;
                                        z77 z77Var2 = z77Var;
                                        int i2 = i;
                                        hq7 hq7Var2 = this.b;
                                        switch (b7) {
                                            case 0:
                                                hq7Var2.finishPreviewFragment();
                                                hq7Var2.k1(i2, z77Var2, true);
                                                break;
                                            default:
                                                hq7Var2.finishPreviewFragment();
                                                hq7Var2.k1(i2, z77Var2, false);
                                                break;
                                        }
                                    }
                                }), vxe.o(-1, 64));
                                b = 1;
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(hq7Var.getParentActivity(), hq7Var.resourceProvider), vxe.o(-1, 8));
                            } else {
                                b = 1;
                            }
                            String M0 = ue6.M0(2131745174, null);
                            qp7 qp7Var = new qp7(hq7Var, i, z77Var, arrayList2, (byte) 1);
                            a8 a8Var = new a8(0, hq7Var.resourceProvider, hq7Var.getParentActivity(), !z2, true);
                            a8Var.j(M0, R.drawable.msg_share, null);
                            a8Var.setMinimumWidth(or7.p2);
                            a8Var.setOnClickListener(new wy5(hq7Var, qp7Var, b6));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                            hq7Var.B0();
                            View view2 = hq7Var.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (hq7Var.k0 == null) {
                                    sb sbVar = new sb((byte) 22, hq7Var.getParentActivity(), hq7Var);
                                    hq7Var.k0 = sbVar;
                                    sbVar.setForeground(new ColorDrawable(yn2.o(hq7Var.getThemedColor(etb.d6), 100)));
                                    hq7Var.k0.setImportantForAccessibility(2);
                                    hq7Var.k0.setOnClickListener(new jp7(hq7Var, b));
                                    ((FrameLayout) hq7Var.fragmentView).addView(hq7Var.k0, vxe.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (hq7Var.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (hq7Var.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(hq7Var.getThemedColor(etb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                hq7Var.k0.setVisibility(8);
                                hq7Var.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / or7.J2));
                                hq7Var.k0.setBackground(new BitmapDrawable(hq7Var.getParentActivity().getResources(), createBitmap));
                                hq7Var.k0.setAlpha(0.0f);
                                hq7Var.k0.setVisibility(0);
                                hq7Var.k0.bringToFront();
                                hq7Var.l1(false);
                            }
                            ov1 ov1Var = new ov1(bundle);
                            if (hq7Var.presentFragmentAsPreviewWithMenu(ov1Var, actionBarPopupWindow$ActionBarPopupWindowLayout)) {
                                z = true;
                                ov1Var.ia = true;
                            } else {
                                hq7Var.D0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof dq7) {
                    dq7 dq7Var = (dq7) view.getParent();
                    dq7Var.t3 = z;
                    dq7Var.u3 = false;
                    dq7Var.G0();
                    if (dq7Var.getParent() != null) {
                        dq7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof dq7) {
        }
        return Boolean.TRUE;
    }

    public final void N0() {
        wg5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void O0(hx5 hx5Var, iq7 iq7Var) {
        hx5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = iq7Var.b;
            p31 b0 = p31.b0(this);
            atb atbVar = this.resourceProvider;
            kp7 kp7Var = new kp7(this, (byte) 6);
            sp7 sp7Var = new sp7(this, iq7Var, (byte) 3);
            int i2 = ig9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new f45(parentActivity, atbVar, 0L, bArr, sp7Var, b0, kp7Var, i));
        }
    }

    public final /* synthetic */ void P0() {
        this.glassEngine.g();
    }

    @Override // c7d
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        r1(false);
    }

    public final void Q0() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new np7(this, (byte) 0)), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        wp7 wp7Var;
        eq7 eq7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (eq7Var.s) {
            eq7Var.w |= z;
            return;
        }
        if (z || !eq7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !eq7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            eq7Var.x = z;
            eq7Var.y = z;
            if (z) {
                eq7Var.f.clear();
                eq7Var.D = false;
                if (i == 0 || i == 1) {
                    eq7Var.E = System.currentTimeMillis();
                    t1(i, true);
                }
            } else if (!eq7Var.t && (i == 0 || i == 1)) {
                eq7Var.E = System.currentTimeMillis();
            }
            if (z && (wp7Var = eq7Var.i) != null) {
                wp7Var.setRefreshing(true);
            }
            eq7Var.s = true;
            eq7Var.v = false;
            q1(eq7Var);
            if (z) {
                e1(i);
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
                tL_feed_getFeed.offset_position = z ? null : eq7Var.F;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new be7(this, eq7Var, i, str, z)), this.classGuid);
        }
    }

    @Override // c7d
    public final View S() {
        return this.fragmentView;
    }

    public final void S0(eq7 eq7Var) {
        dq7 dq7Var;
        int i;
        int i2;
        if (this.h || (dq7Var = eq7Var.g) == null) {
            return;
        }
        int K0 = dq7Var.f3.K0();
        int M0 = eq7Var.g.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                hdc G = eq7Var.g.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof z77) {
                        TLRPC.Message message2 = ((z77) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                feedPosition.date = message.date;
                feedPosition.peer = message.peer_id;
                feedPosition.id = message.id;
                if (H0(feedPosition, eq7Var.G)) {
                    eq7Var.G = feedPosition;
                    vi7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.c(new ah7(messagesStorage, eq7Var.F, eq7Var.G, (byte) 5));
                    byte b = 1;
                    t1(1, true);
                    op7 op7Var = eq7Var.H;
                    if (op7Var != null) {
                        gl.r(op7Var);
                    }
                    op7 op7Var2 = new op7(this, eq7Var, b);
                    eq7Var.H = op7Var2;
                    gl.e3(op7Var2, 500L);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T0(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            eq7[] eq7VarArr = this.b;
            eq7 eq7Var = eq7VarArr[i];
            if (!eq7Var.A) {
                eq7Var.C = true;
                return;
            }
            ArrayList arrayList = eq7Var.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj instanceof z77) {
                    if (eq7Var.s || eq7Var.B) {
                        eq7Var.C = false;
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = eq7Var.E;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            eq7Var.C = false;
                            return;
                        }
                    }
                    eq7Var.C = false;
                    eq7Var.E = currentTimeMillis;
                    if (this.h) {
                        return;
                    }
                    if (i == 0 || i == 1) {
                        eq7 eq7Var2 = eq7VarArr[i];
                        if (eq7Var2.B || eq7Var2.s) {
                            return;
                        }
                        eq7Var2.B = true;
                        if (i == 0) {
                            TL_feed.TL_feed_getForYou tL_feed_getForYou = new TL_feed.TL_feed_getForYou();
                            tL_feed_getForYou.limit = 30;
                            tL_feed_getFeed = tL_feed_getForYou;
                        } else {
                            TL_feed.TL_feed_getFeed tL_feed_getFeed2 = new TL_feed.TL_feed_getFeed();
                            tL_feed_getFeed2.limit = 30;
                            tL_feed_getFeed2.offset_position = null;
                            tL_feed_getFeed = tL_feed_getFeed2;
                        }
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new se7(this, eq7Var2, i)), this.classGuid);
                        return;
                    }
                    return;
                }
            }
            eq7Var.C = false;
            eq7Var.E = System.currentTimeMillis();
        }
    }

    public final void U0() {
        View m;
        int i = 0;
        while (true) {
            eq7[] eq7VarArr = this.b;
            if (i >= eq7VarArr.length) {
                return;
            }
            dq7 dq7Var = eq7VarArr[i].g;
            if (dq7Var != null) {
                for (int i2 = 0; i2 < dq7Var.getChildCount(); i2++) {
                    View childAt = dq7Var.getChildAt(i2);
                    if (childAt instanceof mb4) {
                        ((mb4) childAt).u();
                    } else if (childAt instanceof xa4) {
                        ((xa4) childAt).p();
                    }
                }
                aq7 aq7Var = this.Y[i];
                dq7 dq7Var2 = eq7VarArr[i].g;
                if (aq7Var != null && dq7Var2 != null && (m = dq7Var2.f3.m(aq7Var.e)) != null) {
                    if (!aq7Var.d) {
                        aq7Var.b = Math.round(r5) - ((aq7Var.f + aq7Var.g) - (C0(m, this.V.b) / 2.0f));
                        aq7Var.d = true;
                    }
                    float C0 = ((aq7Var.f + aq7Var.g) - (C0(m, -1.0f) / 2.0f)) + aq7Var.b;
                    aq7Var.a = C0;
                    aq7Var.c = true;
                    dq7Var2.f3.g1(aq7Var.e, Math.round(C0));
                }
            }
            i++;
        }
    }

    public final void V0(int i) {
        if (i == 0 || i == 1) {
            eq7 eq7Var = this.b[i];
            if (i == 1 && eq7Var.D) {
                eq7Var.D = false;
                t1(1, true);
                R0(1, true);
            } else {
                eq7Var.f.clear();
                t1(i, true);
                h1(i);
            }
        }
    }

    public final void W0(iq7 iq7Var) {
        jq7 jq7Var;
        if (TextUtils.isEmpty(iq7Var.f) || getParentActivity() == null) {
            return;
        }
        jq7[] jq7VarArr = this.f0;
        int length = jq7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                jq7Var = null;
                break;
            }
            jq7Var = jq7VarArr[i];
            if (jq7Var != null && (jq7Var.d.contains(iq7Var) || jq7Var.c.contains(iq7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (jq7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = iq7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(jq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        y01.t(getParentActivity(), Uri.parse(iq7Var.f), true, false, false, null, null, false, getMessagesController().l4.J2.f, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e, km6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (J0(z)) {
            return false;
        }
        if (!this.O) {
            vr1 vr1Var = this.x;
            if (vr1Var == null || vr1Var.q()) {
                return false;
            }
            this.simpleActionBar.getLocationOnScreen(new int[2]);
            if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + r0[1] && !z && this.x.getCurrentPosition() > 0) {
                return false;
            }
        }
        return true;
    }

    public final void Y0(int i) {
        dq7 dq7Var;
        int height;
        int i2;
        int i3;
        View view;
        Integer num;
        jq7 f0 = f0(i);
        eq7 eq7Var = this.b[i];
        if (f0 != null) {
            ArrayList arrayList = f0.d;
            ArrayList arrayList2 = f0.c;
            if (this.h) {
                return;
            }
            dq7 dq7Var2 = eq7Var.g;
            HashMap hashMap = eq7Var.I;
            if (dq7Var2 == null || !eq7Var.t) {
                return;
            }
            if ((eq7Var.s && eq7Var.x) || eq7Var.v || G0() || (height = (dq7Var = eq7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < dq7Var.getChildCount(); i4++) {
                View childAt = dq7Var.getChildAt(i4);
                if (childAt instanceof mb4) {
                    mb4 mb4Var = (mb4) childAt;
                    if (mb4Var.getMessage() != null) {
                        String c1 = c1(mb4Var.getMessage().k);
                        hashMap2.put(c1, childAt);
                        hashMap.put(c1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = eq7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof z77) {
                    arrayList3.add(c1(((z77) obj).k));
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
                iq7 iq7Var = arrayList.isEmpty() ? null : (iq7) m00.g(i6, arrayList);
                int indexOf = iq7Var == null ? -1 : arrayList3.indexOf(iq7Var.i);
                if (iq7Var == null) {
                    i2 = i6;
                    i3 = f0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = f0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (iq7Var == null || !eq7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (i10 < size4) {
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && iq7Var != null) {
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
                    if (i10 >= i9 && (iq7Var == null || f2 >= (height << 1))) {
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
                if (i10 < 0 && iq7Var == null && eq7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                iq7 iq7Var2 = (iq7) arrayList2.remove(0);
                iq7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(iq7Var2);
                i6 = i2;
                i8 = i6;
            }
            i2 = i6;
            if (i8 != 0) {
                q1(eq7Var);
            }
            iq7 iq7Var3 = arrayList.isEmpty() ? null : (iq7) m00.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (iq7Var3 == null || (arrayList3.indexOf(iq7Var3.i) <= i7 && !eq7Var.u)) {
                    e1(i);
                }
            }
        }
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
    public final void a1(int i) {
        qec qecVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<z77> arrayList;
        TLRPC.PhotoSize x;
        lb4 lb4Var;
        if (this.h || i < 0) {
            return;
        }
        eq7[] eq7VarArr = this.b;
        if (i < eq7VarArr.length) {
            eq7 eq7Var = eq7VarArr[i];
            dq7 dq7Var = eq7Var.g;
            ArrayList arrayList2 = eq7Var.a;
            if (dq7Var == null || (qecVar = dq7Var.g3) == null || arrayList2.isEmpty() || (M0 = dq7Var.f3.M0()) < 0) {
                return;
            }
            int[] iArr = this.j0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    hdc G = qecVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof z77) {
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
                ud4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof z77) {
                        i4++;
                        z77 z77Var = (z77) obj2;
                        ArrayList arrayList3 = (ArrayList) eq7Var.c.get(z77Var);
                        fq7 fq7Var = (fq7) this.W.get(Z0(i, z77Var));
                        if (fq7Var == null) {
                            fq7Var = this.V;
                        }
                        boolean z2 = fq7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(z77Var);
                        ?? r9 = z;
                        for (z77 z77Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = mb4.s0;
                                int Z0 = z2 ? gl.Z0(z) : gl.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo o = mb4.o(z77Var2);
                                eq7 eq7Var2 = eq7Var;
                                if (o != null) {
                                    TLRPC.PhotoSize x2 = ud4.x(o.sizes, Z0, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        lb4Var = new lb4(iq5.i(x2, o), x2);
                                    }
                                    lb4Var = null;
                                } else {
                                    TLRPC.Document F0 = z77Var2.F0();
                                    if (F0 != null && (x = ud4.x(F0.thumbs, Z0, z3, null, true)) != null && x.location != null) {
                                        lb4Var = new lb4(iq5.c(x, F0), x);
                                    }
                                    lb4Var = null;
                                }
                                if (lb4Var == null) {
                                    eq7Var = eq7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = lb4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s = ud4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s)) {
                                        HashMap hashMap = this.i0;
                                        if (!hashMap.containsKey(s)) {
                                            fileLoader.getClass();
                                            if (!ud4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s, new gq7(z77Var, photoSize, i));
                                                fileLoader.X(lb4Var.a, z77Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    eq7Var = eq7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    eq7Var = eq7Var;
                    z = false;
                }
            }
        }
    }

    public final void b1(ov1 ov1Var, int i, z77 z77Var) {
        ec4 t0 = t0(i, z77Var, "open_post", null);
        cc4 cc4Var = t0.f;
        if (cc4Var != null) {
            ov1Var.Cb = new fz0(cc4Var, new int[]{t0.d}, z77Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        ov1Var.Db = t0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.O = false;
        this.N = false;
        this.R = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 11));
        rqa F = this.simpleActionBar.F();
        this.T = F;
        byte b2 = 1;
        this.M = F.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        s1(false);
        f56 f56Var = new f56((byte) 5, context, this);
        ip7 ip7Var = new ip7(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(f56Var, ip7Var);
        int i = etb.d6;
        cub.h(i, getResourceProvider(), f56Var);
        this.fragmentView = f56Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        vr1 vr1Var = new vr1((byte) 4, context, this);
        this.x = vr1Var;
        vr1Var.setAllowDisallowInterceptTouch(false);
        byte b3 = 3;
        this.x.setAdapter(new mn0(b3, context, this));
        f56Var.addView(this.x, vxe.e(-1, -1, or7.D1));
        eq7[] eq7VarArr = this.b;
        eq7VarArr[2].g = r0(context, 2);
        eq7VarArr[2].g.setAlpha(0.0f);
        eq7VarArr[2].g.setVisibility(8);
        f56Var.addView(eq7VarArr[2].g, vxe.c(-1.0f, -1));
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        vr1 vr1Var2 = this.x;
        lqa lqaVar = this.simpleActionBar;
        atb atbVar = this.resourceProvider;
        baseSimpleGlass.m = f56Var;
        baseSimpleGlass.n = vr1Var2;
        baseSimpleGlass.a.c(vr1Var2);
        baseSimpleGlass.l(f56Var, lqaVar, atbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(izd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new og0(this, f56Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        xp7 xp7Var = new xp7(this, context);
        this.L = xp7Var;
        xp7Var.setImportantForAccessibility(2);
        f56Var.addView(this.L, f56Var.indexOfChild(this.simpleActionBar), vxe.e(-1, 0, 48));
        lk3 lk3Var = new lk3(context, this.resourceProvider, b2);
        lk3Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        lk3Var.setPivotX(0.0f);
        lk3Var.setPivotY(0.0f);
        String M0 = ue6.M0(2131745551, null);
        l7 l7Var = lk3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(ue6.M0(2131745551, null));
        ul0 c = getBaseSimpleGlass().c.c(lk3Var, null, false);
        c.q(izd.n(this.resourceProvider));
        lk3Var.setupBlurredBackground(c);
        lk3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ft0(this, (byte) 15));
        lk3Var.setCloseButtonOnClickListener(new kp7(this, b));
        lk3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new uk6(this, b3));
        this.E = lk3Var;
        f56Var.addView(lk3Var, f56Var.indexOfChild(this.L), vxe.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        vp7 vp7Var = new vp7(context, this.resourceProvider);
        ul0 c2 = getBaseSimpleGlass().c.c(vp7Var, null, false);
        c2.q(izd.r(this.resourceProvider));
        c2.s(gl.M(18.0f));
        c2.r(gl.M(6.666f));
        vp7Var.setBlurredBackground(c2);
        vp7Var.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        vp7Var.setDelegate(new li4((Object) this, (byte) 19));
        vp7Var.a(0, 0, ue6.M0(2131747981, null));
        vp7Var.a(1, 1, ue6.M0(2131754355, null));
        vp7Var.G.setItemAnimator(null);
        vp7Var.J.f();
        vp7Var.j(1.0f, 0);
        this.y = vp7Var;
        this.simpleActionBar.addView(vp7Var, vxe.e(-2, -2, 1));
        d25 d25Var = new d25();
        this.a = d25Var;
        d25Var.a(getThemedColor(i));
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        bw8 bw8Var = new bw8(context);
        this.I = bw8Var;
        ul0 c3 = wl0Var.c(bw8Var, new nl0(i, this.resourceProvider), false);
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        this.I.setBackground(c3);
        g4f.b(this.I, 0.02f, 1.2f);
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.J = o51Var;
        o51Var.setUseWrapContent(true);
        this.J.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(ue6.M0(2131747970, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, vxe.e(-2, -1, 17));
        this.I.setOnClickListener(new jp7(this, b));
        f56Var.addView(this.I, vxe.e(-2, 60, 81));
        this.K = null;
        r1(false);
        Q0();
        setBulletinDelegate(new fy(this, (byte) 13));
        return f56Var;
    }

    public final void d1(ec4 ec4Var) {
        this.b0.b();
        String i = bc4.i(this.currentAccount);
        if (i != null) {
            bc4.e.postRunnable(new ub4(i, ec4Var, (byte) 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @Override // kr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        dq7 dq7Var;
        dq7 dq7Var2;
        if (i == or7.Q) {
            R0(1, true);
            return;
        }
        if (i != 1) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
        if (!ae2.V(M0) || ae2.r0(M0)) {
            return;
        }
        eq7 eq7Var = this.b[1];
        boolean z = eq7Var.t;
        ArrayList arrayList = eq7Var.a;
        if (!z) {
            return;
        }
        if (eq7Var.s && eq7Var.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (dq7Var2 = eq7Var.g) == null || dq7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = eq7Var.g.f3.K0();
            View m = i3 >= 0 ? eq7Var.g.f3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - eq7Var.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((z77) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && g0(eq7Var, message, 0)) {
                        i5++;
                        if (!isEmpty && eq7Var.G == null) {
                            eq7Var.f.add(c1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (dq7Var = eq7Var.g) == null) {
                        q1(eq7Var);
                    } else {
                        dq7Var.g3.O(false);
                        if (i3 >= 0) {
                            eq7Var.g.f3.g1(i3 + size3, i4);
                        }
                        w1();
                        t1(1, true);
                    }
                    p1(eq7Var);
                    g1(1);
                    return;
                }
                return;
            }
        }
        i4 = 0;
        int size22 = arrayList.size();
        size = arrayList2.size();
        i5 = 0;
        i6 = 0;
        while (i6 < size) {
        }
        if (i5 <= 0) {
        }
    }

    public final void e1(int i) {
        jq7 f0 = f0(i);
        if (f0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        byte b = 0;
        lp7 lp7Var = new lp7(this, i, b);
        if (f0.g || f0.h || !f0.c.isEmpty()) {
            return;
        }
        f0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = f0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(f0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new hc(b), new td7(f0, lp7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final jq7 f0(int i) {
        if (i < 0) {
            return null;
        }
        jq7[] jq7VarArr = this.f0;
        if (i >= jq7VarArr.length) {
            return null;
        }
        if (jq7VarArr[i] == null) {
            jq7VarArr[i] = new jq7(this.currentAccount, i == 0);
        }
        return jq7VarArr[i];
    }

    public final void f1() {
        if (this.f) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet.isEmpty() || hashSet.equals(this.e)) {
            return;
        }
        this.f = true;
        r1(true);
        TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
        tL_feed_setInterestCategories.category_ids.addAll(hashSet);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new bp7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
    }

    public final boolean g0(eq7 eq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = z77.B0(message) + ":" + message.id;
            HashSet hashSet = eq7Var.b;
            ArrayList arrayList = eq7Var.a;
            if (hashSet.add(str)) {
                z77 z77Var = new z77(this.currentAccount, message, false, false);
                if (eq7Var == this.b[2]) {
                    z77Var.J5(this.R, true);
                }
                HashMap hashMap = eq7Var.e;
                String c1 = c1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(c1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(c1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = z77.B0(z77Var.k);
                    long j = z77Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = eq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof z77) {
                            z77 z77Var2 = (z77) obj;
                            TLRPC.Message message2 = z77Var2.k;
                            if (message2.grouped_id == j && z77.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(z77Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = nf4.u(z77Var2);
                                }
                                arrayList2.add(z77Var);
                                Collections.sort(arrayList2, new ic6((byte) 29));
                                if (!TextUtils.isEmpty(z77Var2.k.message) || TextUtils.isEmpty(z77Var.k.message)) {
                                    z77Var = z77Var2;
                                } else {
                                    identityHashMap.remove(z77Var2);
                                    arrayList.set(i2, z77Var);
                                }
                                identityHashMap.put(z77Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(z77Var);
                    return true;
                }
                arrayList.add(i, z77Var);
                return true;
            }
        }
        return false;
    }

    public final void g1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            eq7 eq7Var = this.b[i];
            vi7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = eq7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof z77) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    z77 z77Var = (z77) obj;
                    ArrayList arrayList3 = (ArrayList) eq7Var.c.get(z77Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = z77Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            z77 z77Var2 = (z77) obj2;
                            if (z77Var2 != null && (message = z77Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = eq7Var.F;
            TL_feed.FeedPosition feedPosition2 = eq7Var.G;
            messagesStorage.getClass();
            messagesStorage.a.c(new va7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    public final void h1(int i) {
        eq7 eq7Var;
        dq7 dq7Var;
        if (i >= 0) {
            eq7[] eq7VarArr = this.b;
            if (i >= eq7VarArr.length || (dq7Var = (eq7Var = eq7VarArr[i]).g) == null) {
                return;
            }
            if (dq7Var.f3.K0() < 2) {
                eq7Var.g.C0(0);
                return;
            }
            this.Y[i] = null;
            kz6 kz6Var = eq7Var.h;
            if (kz6Var == null) {
                dq7 dq7Var2 = eq7Var.g;
                kz6Var = new kz6(dq7Var2, dq7Var2.f3);
                eq7Var.h = kz6Var;
                kz6Var.n = new ip7(this);
                kz6Var.r = new jx3(this, (byte) 1);
            }
            kz6Var.p(1);
            eq7Var.h.o(0, 0, false, false);
        }
    }

    public final void i1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        eq7[] eq7VarArr = this.b;
        eq7 eq7Var = eq7VarArr[2];
        kp7 kp7Var = this.S;
        if (kp7Var != null) {
            gl.r(kp7Var);
        }
        this.S = null;
        eq7Var.a.clear();
        eq7Var.b.clear();
        eq7Var.c.clear();
        eq7Var.d.clear();
        l0(2);
        eq7Var.e.clear();
        eq7Var.p = null;
        eq7Var.t = false;
        eq7Var.v = false;
        eq7Var.u = false;
        eq7Var.w = false;
        q1(eq7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            dq7 dq7Var = eq7VarArr[2].g;
            h0(this.x, !z);
            h0(dq7Var, z);
            if (z) {
                dq7Var.z0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new mp7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kp7 kp7Var2 = new kp7(this, b);
        this.S = kp7Var2;
        gl.e3(kp7Var2, 500L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // km6
    public final g25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(ec4 ec4Var, boolean z, String str) {
        this.b0.a(ec4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        bc4.c(this.currentAccount, ec4Var, str);
    }

    public final float j1(int i) {
        dq7 dq7Var;
        View m;
        int M = gl.M(48.0f);
        if (i < 0 || i >= 2 || (dq7Var = this.b[i].g) == null || dq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (dq7Var.f3.K0() > 0 || (m = dq7Var.f3.m(0)) == null || (dq7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, dq7Var.getPaddingTop() - m.getY()));
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().j4(arrayList, false);
        getMessagesController().c4(arrayList2, false);
        getMessagesStorage().n1(arrayList, arrayList2, true, true);
    }

    public final void k1(int i, z77 z77Var, boolean z) {
        d1(t0(i, z77Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            et2.u(null, 2131747979, p31.b0(this), R.raw.news_thumb_up, 36);
        } else {
            gl.e3(new ah7(this, this.b[i], z77Var, (byte) 11), 420L);
            et2.u(null, 2131747972, p31.b0(this), R.raw.news_thumb_down, 36);
        }
    }

    public final void l0(int i) {
        this.j0[i] = -1;
        eq7 eq7Var = this.b[i];
        Iterator it = this.i0.entrySet().iterator();
        while (it.hasNext()) {
            gq7 gq7Var = (gq7) ((Map.Entry) it.next()).getValue();
            if (gq7Var.c == i) {
                ArrayList arrayList = eq7Var.a;
                z77 z77Var = gq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == z77Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(gq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void l1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof lm6) {
                    ((lm6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void m0() {
        int i = this.w;
        int i2 = wja.S0;
        if (i != i2) {
            this.w = i2;
            for (eq7 eq7Var : this.b) {
                dq7 dq7Var = eq7Var.g;
                if (dq7Var != null) {
                    dq7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < eq7Var.g.getChildCount(); i3++) {
                        View childAt = eq7Var.g.getChildAt(i3);
                        if (childAt instanceof mb4) {
                            mb4 mb4Var = (mb4) childAt;
                            if (mb4Var.g0 != wja.S0) {
                                z77 z77Var = mb4Var.K;
                                if (z77Var != null) {
                                    mb4Var.r(z77Var, mb4Var.L);
                                } else {
                                    mb4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void m1(boolean z) {
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            i1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new mp7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(q53.h);
        this.G.start();
        t1(0, true);
        t1(1, true);
    }

    public final void n0() {
        lk3 lk3Var = this.E;
        if (lk3Var == null || !this.N) {
            return;
        }
        lk3Var.post(new ja7(lk3Var, (byte) 12));
        this.E.r.getText().clear();
        gl.u1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        m1(false);
    }

    public final void n1(xa4 xa4Var) {
        final iq7 ad = xa4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final hx5 L = hx5.L(this, xa4Var);
                hx5 M = L.M();
                a8 a8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, ue6.M0(2131753741, null), new jo1(L, b), false);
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
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: rp7
                        public final /* synthetic */ hq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            iq7 iq7Var = ad;
                            hx5 hx5Var = L;
                            hq7 hq7Var = this.b;
                            switch (b3) {
                                case 0:
                                    hx5Var.v();
                                    hq7Var.W0(iq7Var);
                                    break;
                                default:
                                    hq7Var.O0(hx5Var, iq7Var);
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
                    M.b(R.drawable.msg_channel, str3, new sp7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new sp7(this, ad, b3), false);
                }
                L.b(R.drawable.msg_channel, ue6.M0(2131744892, null), new m10(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, ue6.M0(2131751724, null), new sp7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, ue6.M0(2131754939, null), new kp7(this, b2), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, ue6.M0(2131745944, null), new Runnable(this) { // from class: rp7
                        public final /* synthetic */ hq7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            iq7 iq7Var = ad;
                            hx5 hx5Var = L;
                            hq7 hq7Var = this.b;
                            switch (b32) {
                                case 0:
                                    hx5Var.v();
                                    hq7Var.W0(iq7Var);
                                    break;
                                default:
                                    hq7Var.O0(hx5Var, iq7Var);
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
                int x0 = x0() + iArr[1];
                int M3 = gl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - x0) - M3;
                int width = xa4Var.getWidth();
                int height2 = xa4Var.getHeight();
                float M4 = width - gl.M(16.0f);
                float f = width;
                float x = rw6.x((height - M2) - gl.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = gl.M(22.0f) / x;
                B0();
                L.Z(new bq7(M5, x, getThemedColor(etb.d6)));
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
                L.U = x0;
                L.V = M3;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    @Override // c7d
    public final void o(f8d f8dVar) {
        int i = f8dVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        r1(false);
    }

    public final void o0(String str) {
        if (gl.g(str)) {
            p31.b0(this).i(ue6.M0(2131743834, null)).j();
        }
    }

    public final void o1(int i) {
        dq7 dq7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            vr1 vr1Var = this.x;
            if (vr1Var == null || vr1Var.getCurrentPosition() == i) {
                eq7 eq7Var = this.b[i];
                HashSet hashSet = eq7Var.f;
                if (hashSet.isEmpty() || (dq7Var = eq7Var.g) == null || dq7Var.getChildCount() == 0) {
                    return;
                }
                dq7 dq7Var2 = eq7Var.g;
                int round = Math.round(z0(i));
                int height = dq7Var2.getHeight() - dq7Var2.getPaddingBottom();
                View m = dq7Var2.f3.m(0);
                if (m == null || m.getTop() < round - gl.M(1.0f)) {
                    int i2 = -1;
                    if (dq7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < dq7Var2.getChildCount(); i3++) {
                            View childAt = dq7Var2.getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && childAt.getTop() >= round - gl.M(1.0f) && childAt.getBottom() <= gl.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                i2 = S;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                hdc G = dq7Var2.g3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof z77) {
                                        String c1 = c1(((z77) obj).k);
                                        if (hashSet.contains(c1)) {
                                            hashSet2.add(c1);
                                        }
                                    }
                                }
                            }
                            hashSet.retainAll(hashSet2);
                            return;
                        }
                        return;
                    }
                }
                hashSet.clear();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        n0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        wn5 wn5Var = this.parentLayout;
        if (wn5Var == null || !((ActionBarLayout) wn5Var).w()) {
            D0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, or7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        while (true) {
            ac4[] ac4VarArr = this.Z;
            if (i >= ac4VarArr.length) {
                break;
            }
            ac4VarArr[i] = new ac4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        gl.e3(this.a0, 100L);
        String i2 = bc4.i(this.currentAccount);
        if (i2 != null) {
            bc4.e.postRunnable(new uv2(i2, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.i0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((gq7) it.next()).b);
        }
        hashMap.clear();
        D0();
        this.h = true;
        gl.r(this.a0);
        kc4 kc4Var = this.b0;
        kc4Var.e &= kc4Var.d;
        kc4Var.b();
        for (ac4 ac4Var : this.Z) {
            ac4Var.a.b(false);
            ac4Var.a();
        }
        uua uuaVar = this.V.c;
        if (uuaVar != null) {
            uuaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            uua uuaVar2 = ((fq7) it2.next()).c;
            if (uuaVar2 != null) {
                uuaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            uua uuaVar3 = ((fq7) it3.next()).c;
            if (uuaVar3 != null) {
                uuaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        kp7 kp7Var = this.S;
        if (kp7Var != null) {
            gl.r(kp7Var);
        }
        getNotificationCenter().n(this, or7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (eq7 eq7Var : this.b) {
            op7 op7Var = eq7Var.H;
            if (op7Var != null) {
                gl.r(op7Var);
                eq7Var.H.run();
            }
            eq7Var.g = null;
            eq7Var.h = null;
            eq7Var.i = null;
            eq7Var.j = null;
            eq7Var.k = null;
            eq7Var.l = null;
            eq7Var.m = null;
            eq7Var.n = null;
            eq7Var.o = null;
            eq7Var.p = null;
            eq7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        vr1 vr1Var;
        super.onResume();
        wn5 wn5Var = this.parentLayout;
        if (wn5Var == null || !((ActionBarLayout) wn5Var).w()) {
            D0();
        }
        m0();
        if (!this.d0 || (vr1Var = this.x) == null) {
            return;
        }
        T0(vr1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            d25 d25Var = this.a;
            if (d25Var != null) {
                d25Var.a(getThemedColor(etb.d6));
            }
            lk3 lk3Var = this.E;
            if (lk3Var != null) {
                lk3Var.updateColors();
            }
            int themedColor = getThemedColor(etb.n6);
            for (int i = 0; i < 2; i++) {
                eq7 eq7Var = this.b[i];
                TextView textView = eq7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = eq7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = eq7Var.l;
                if (linearLayout != null) {
                    linearLayout.setBackground(etb.Y(etb.p1(0.14f, themedColor), 18, 18));
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            D0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        sb sbVar = this.k0;
        if (sbVar == null || sbVar.getVisibility() != 0) {
            return;
        }
        sb sbVar2 = this.k0;
        if (z) {
            f = 1.0f - f;
        }
        sbVar2.setAlpha(f);
    }

    public final FrameLayout p0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(gl.M(24.0f), gl.M(24.0f), gl.M(24.0f), gl.M(24.0f));
        frameLayout.addView(linearLayout, vxe.e(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        linearLayout.addView(ne0Var, vxe.r(or7.N1, or7.N1, 1));
        nv6.d0(this.currentAccount).f2(ne0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(i == 1 ? 2131747987 : i == 2 ? 2131747988 : 2131747989, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        cub.X(textView, etb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = zo8.m(linearLayout, textView, vxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(ue6.M0(i == 1 ? 2131747990 : i == 2 ? 2131747991 : 2131747992, null));
        m.setTextSize(14.0f);
        cub.X(m, etb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, vxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final uh2 q0(Context context) {
        w69 w69Var = new w69(context);
        w69Var.f(R.raw.utyan_empty, or7.N1, or7.N1, null);
        w69Var.d();
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131745515, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        cub.X(textView, etb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ue6.M0(2131745522, null));
        textView2.setTextSize(14.0f);
        cub.X(textView2, etb.y6, getResourceProvider());
        textView2.setGravity(17);
        uh2 uh2Var = new uh2(context, textView, textView2, w69Var);
        uh2Var.setOrientation(1);
        uh2Var.setGravity(17);
        uh2Var.setPadding(gl.M(24.0f), gl.M(12.0f), gl.M(24.0f), gl.M(12.0f));
        uh2Var.addView(w69Var, vxe.t(or7.N1, or7.N1, 1, 0, 0, 0, 16));
        uh2Var.addView(textView, vxe.o(-1, -2));
        uh2Var.addView(textView2, vxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return uh2Var;
    }

    public final dq7 r0(Context context, int i) {
        eq7 eq7Var = this.b[i];
        dq7 dq7Var = new dq7(this, context, i, new f((Object) this, i, (Object) eq7Var, (Object) context, (byte) 7), new af((Object) this, i, (Object) eq7Var, (byte) 10), new vg((Object) this, i, (byte) 16));
        dq7Var.setClipToPadding(false);
        dq7Var.setPadding(0, x0(), 0, y0(i));
        dq7Var.j(new yp7(this, i, dq7Var, eq7Var));
        this.glassEngine.b(dq7Var);
        return dq7Var;
    }

    public final void r1(boolean z) {
        int y0;
        boolean F0 = F0();
        if (this.I != null) {
            Boolean bool = this.K;
            if (bool == null || bool.booleanValue() != F0) {
                this.K = Boolean.valueOf(F0);
                this.I.animate().cancel();
                bw8 bw8Var = this.I;
                if (!z) {
                    bw8Var.setAlpha(F0 ? 1.0f : 0.0f);
                    this.I.setScaleX(F0 ? 1.0f : 0.7f);
                    this.I.setScaleY(F0 ? 1.0f : 0.7f);
                    this.I.setTranslationY(F0 ? 0.0f : gl.M(10.0f));
                    this.I.setVisibility(F0 ? (byte) 0 : (byte) 8);
                } else if (F0) {
                    if (bw8Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(gl.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q53.h).withEndAction(null).start();
                } else {
                    bw8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(gl.M(10.0f)).setDuration(320L).setInterpolator(q53.h).withEndAction(new kp7(this, r4)).start();
                }
            }
            this.I.setEnabled(!this.f);
            this.J.setLoading(this.f);
            o51 o51Var = this.J;
            HashSet hashSet = this.d;
            o51Var.c(hashSet.size(), z);
            this.I.setContentDescription(ue6.M0(2131747970, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams.bottomMargin = gl.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams);
        }
        int i = 0;
        while (true) {
            eq7[] eq7VarArr = this.b;
            if (i >= eq7VarArr.length) {
                return;
            }
            eq7 eq7Var = eq7VarArr[i];
            if (eq7Var.g != null && eq7Var.g.getPaddingBottom() != (y0 = y0(i))) {
                dq7 dq7Var = eq7Var.g;
                dq7Var.setPadding(0, dq7Var.getPaddingTop(), 0, y0);
                ViewGroup viewGroup = eq7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i++;
        }
    }

    public final void s0(Context context, int i) {
        eq7 eq7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        bw8 bw8Var = new bw8(context);
        ul0 c = getBaseSimpleGlass().c.c(bw8Var, izd.n(this.resourceProvider), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(18.0f));
        bw8Var.setBackground(c);
        bw8Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        g4f.b(bw8Var, 0.06f, 1.5f);
        int themedColor = getThemedColor(etb.n6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        linearLayout.setBackground(etb.Y(etb.p1(0.14f, themedColor), 18, 18));
        ImageView k = nf4.k(context, R.drawable.news_arrow_up);
        k.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(k, vxe.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setTypeface(gl.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(ue6.M0(2131747975, null));
        linearLayout.addView(textView, vxe.t(-2, -2, 16, 5, 0, 0, 0));
        bw8Var.addView(linearLayout, vxe.e(-2, -1, 17));
        bw8Var.setOnClickListener(new w0(this, i, (byte) 13));
        bw8Var.setVisibility(8);
        bw8Var.setAlpha(0.0f);
        frameLayout.addView(bw8Var, vxe.e(-2, -1, 17));
        eq7Var.j = frameLayout;
        eq7Var.k = bw8Var;
        eq7Var.l = linearLayout;
        eq7Var.m = k;
        eq7Var.n = textView;
        eq7Var.o = Boolean.FALSE;
    }

    public final void s1(boolean z) {
        sqa sqaVar = this.M;
        if (sqaVar != null) {
            sqaVar.setContentDescription(ue6.M0(this.U ? 2131747985 : 2131747982, null));
            w69 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.g0 == null) {
                t69 t69Var = new t69(R.raw.media_shrink, gl.M(24.0f), gl.M(24.0f));
                t69Var.M(iconView);
                t69Var.E(true);
                t69Var.h = true;
                t69Var.F(0);
                this.g0 = t69Var;
                t69 t69Var2 = new t69(R.raw.media_enlarge, gl.M(24.0f), gl.M(24.0f));
                t69Var2.M(iconView);
                t69Var2.E(true);
                t69Var2.h = true;
                t69Var2.F(0);
                this.h0 = t69Var2;
            }
            t69 t69Var3 = this.U ? this.h0 : this.g0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                t69Var3.stop();
                t69Var3.I(t69Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(t69Var3);
            } else {
                this.g0.H(0);
                this.h0.H(0);
                iconView.setImageDrawable(t69Var3);
                t69Var3.start();
            }
        }
    }

    public final ec4 t0(int i, z77 z77Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-z77.B0(z77Var.k)));
        long B0 = z77.B0(z77Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        eq7[] eq7VarArr = this.b;
        Integer num = (Integer) eq7VarArr[i].e.get(c1(z77Var.k));
        return new ec4(B0, j, num != null ? num.intValue() : z77Var.e1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (cc4) eq7VarArr[i].d.get(c1(z77Var.k)), bc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        int v0;
        int v02;
        if (i != 0 && i != 1) {
            return;
        }
        eq7 eq7Var = this.b[i];
        bw8 bw8Var = eq7Var.k;
        HashSet hashSet = eq7Var.f;
        if (bw8Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && eq7Var.g != null && (v02 = v0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < v02; i3++) {
                        hdc G = eq7Var.g.g3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof z77) && hashSet.contains(c1(((z77) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = ue6.M0(2131747975, null);
                    }
                }
            } else if (eq7Var.D) {
                str = ue6.M0(2131747975, null);
            } else if (eq7Var.g != null && (v0 = v0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < v0; i5++) {
                    hdc G2 = eq7Var.g.g3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof z77) {
                            TLRPC.Message message = ((z77) obj2).k;
                            if (eq7Var.G != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!H0(feedPosition, eq7Var.G)) {
                                }
                                i4++;
                            } else {
                                if (!hashSet.contains(c1(message))) {
                                }
                                i4++;
                            }
                        }
                    }
                }
                if (i4 > 0) {
                    str = ue6.a0(null, null, 2131747974, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = eq7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    eq7Var.n.setText(str);
                }
                eq7Var.k.setContentDescription(str);
            }
            bool = eq7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            eq7Var.o = Boolean.valueOf(z2);
            eq7Var.k.animate().cancel();
            bw8 bw8Var2 = eq7Var.k;
            if (z) {
                bw8Var2.setAlpha(z2 ? 1.0f : 0.0f);
                eq7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                eq7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                eq7Var.k.setTranslationY(z2 ? 0.0f : -gl.M(10.0f));
                eq7Var.k.setVisibility(z2 ? 0 : 8);
                return;
            }
            if (!z2) {
                bw8Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-gl.M(10.0f)).setDuration(320L).setInterpolator(q53.h).withEndAction(new ja7(eq7Var, (byte) 11)).start();
                return;
            }
            if (bw8Var2.getVisibility() != 0) {
                eq7Var.k.setAlpha(0.0f);
                eq7Var.k.setScaleX(0.7f);
                eq7Var.k.setScaleY(0.7f);
                eq7Var.k.setTranslationY(-gl.M(10.0f));
            }
            eq7Var.k.setVisibility(0);
            eq7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q53.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = eq7Var.o;
        if (bool == null) {
        }
        eq7Var.o = Boolean.valueOf(z2);
        eq7Var.k.animate().cancel();
        bw8 bw8Var22 = eq7Var.k;
        if (z) {
        }
    }

    @Override // km6
    public final void u() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            vr1 vr1Var = this.x;
            currentPosition = vr1Var != null ? vr1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            eq7[] eq7VarArr = this.b;
            if (eq7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && eq7VarArr[1].D) {
                    V0(1);
                } else {
                    h1(currentPosition);
                }
            }
        }
    }

    public final LinearLayout u0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(gl.M(220.0f));
        linearLayout.setMinimumHeight(gl.M(64.0f));
        int themedColor = getThemedColor(etb.F8);
        int themedColor2 = getThemedColor(etb.E8);
        int themedColor3 = getThemedColor(etb.I5);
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
            linearLayout2.addView(imageView, vxe.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(ue6.M0(z ? 2131747980 : 2131747973, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, vxe.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout.addView(linearLayout2, vxe.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void u1(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].j) != null) {
            frameLayout.setTranslationY(z0(i));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final int v0(int i) {
        eq7 eq7Var = this.b[i];
        dq7 dq7Var = eq7Var.g;
        int i2 = -1;
        if (dq7Var != null && dq7Var.getChildCount() != 0) {
            int round = Math.round(z0(i));
            for (int i3 = 0; i3 < eq7Var.g.getChildCount(); i3++) {
                View childAt = eq7Var.g.getChildAt(i3);
                eq7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > gl.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void v1(int i) {
        eq7 eq7Var;
        String str;
        eq7 eq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        dq7 dq7Var = eq7Var2.g;
        int i2 = 0;
        while (dq7Var != null && i2 < dq7Var.getChildCount()) {
            View childAt = dq7Var.getChildAt(i2);
            if (childAt instanceof mb4) {
                mb4 mb4Var = (mb4) childAt;
                if (mb4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    z77 message = mb4Var.getMessage();
                    float y = childAt.getY() + dq7Var.getTranslationY();
                    cc4 cc4Var = (cc4) eq7Var2.d.get(c1(message.k));
                    long B0 = z77.B0(message.k);
                    Integer num = (Integer) eq7Var2.e.get(c1(message.k));
                    int intValue = num != null ? num.intValue() : message.e1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = dq7Var.getPaddingTop();
                    eq7Var = eq7Var2;
                    float height2 = dq7Var.getHeight() - Math.max(dq7Var.getPaddingBottom(), this.P);
                    if (cc4Var == null) {
                        cc4Var = l0;
                    }
                    z77 message2 = mb4Var.getMessage();
                    if (I0(i, message2)) {
                        fq7 fq7Var = (fq7) this.X.get(Z0(i, message2));
                        str = (!mb4Var.N || mb4Var.d0 <= mb4Var.e0 || (fq7Var != null && fq7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    dc4 a = zqe.a(B0, intValue, j, y, height, paddingTop, height2, new cc4(cc4Var.a, cc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    eq7Var2 = eq7Var;
                }
            }
            eq7Var = eq7Var2;
            i2++;
            eq7Var2 = eq7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final void w0(int i, z77 z77Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-z77.B0(z77Var.k)));
        if (TextUtils.isEmpty(ae2.K(M0, false))) {
            sb = null;
        } else {
            String K = ae2.K(getMessagesController().M0(Long.valueOf(-z77.B0(z77Var.k))), false);
            String k = m00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = m00.l(k, "c/");
                l.append(-z77.B0(z77Var.k));
                l.append("/");
                l.append(z77Var.e1());
                sb = l.toString();
            } else {
                StringBuilder p = zo8.p(k, K, "/");
                p.append(z77Var.e1());
                sb = p.toString();
            }
        }
        jja jjaVar = new jja(getParentActivity(), arrayList, null, ae2.V(M0), sb, false, this.resourceProvider);
        jjaVar.j2 = new jp((Object) this, i, (Object) z77Var, (byte) 11);
        showDialog(jjaVar);
    }

    public final void w1() {
        vr1 vr1Var;
        if (this.E == null || (vr1Var = this.x) == null) {
            return;
        }
        int currentPosition = vr1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float S1 = gl.S1(j1(currentPosition), j1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = gl.M(48.0f);
        float x0 = (x0() - gl.M(9.0f)) - S1;
        float A0 = A0();
        this.E.setTranslationY(gl.S1(x0, A0, this.F));
        this.x.setTranslationY((A0 - x0) * this.F);
        float S12 = gl.S1(1.0f - (S1 / M), 1.0f, this.F);
        this.E.setAlpha(S12);
        this.E.setVisibility(S12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? gl.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        vp7 vp7Var = this.y;
        if (vp7Var != null) {
            vp7Var.setAlpha(f2);
        }
        rqa rqaVar = this.T;
        if (rqaVar != null) {
            rqaVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.setMenuPillAlpha(f2);
        }
        u1(0);
        u1(1);
    }

    public final int x0() {
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (lqaVar.getOccupyStatusBar() ? gl.m : 0);
    }

    public final int y0(int i) {
        int M = gl.M((F0() ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final float z0(int i) {
        return Math.max(x0(), ((gl.M(48.0f) + (x0() - gl.M(9.0f))) - gl.M(4.0f)) - j1(i));
    }

    @Override // c7d
    public final void w() {
    }
}
