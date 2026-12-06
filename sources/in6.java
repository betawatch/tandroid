// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class in6 implements by7, ir, qx7, d2a, v22, zjb, pd1, kd2, vj, sw3, nmc, fk4, SuccessContinuation, qp4, kp3, qqa {
    public static in6 c;
    public Object a;
    public static final Object b = new Object();
    public static final s0f d = new s0f(1);

    public in6(byte b2) {
        f7f f7fVar;
        switch (b2) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.a = new w4(this);
                    break;
                } else {
                    this.a = new x4(this);
                    break;
                }
            case 19:
                this.a = new LinkedHashMap();
                break;
            case 28:
                this.a = new qm6();
                break;
            default:
                try {
                    f7fVar = (f7f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    f7fVar = d;
                }
                f7f[] f7fVarArr = {s0f.b, f7fVar};
                x5f x5fVar = new x5f();
                x5fVar.a = f7fVarArr;
                Charset charset = i1f.a;
                this.a = x5fVar;
                break;
        }
    }

    public static in6 D0(int i) {
        Point point = ul.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new in6(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new in6(i2, i3, i3, i2);
        }
        return (i == 1) == (i2 < i3) ? new in6(i2, i3, new int[0]) : new in6(i3, i2, new int[0]);
    }

    public static Task G0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pvb.c(1, new xyd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    public static in6 u0() {
        in6 in6Var;
        synchronized (b) {
            in6Var = c;
            if (in6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                in6 in6Var2 = new in6();
                ag9 ag9Var = new ag9(looper);
                Looper.getMainLooper();
                in6Var2.a = ag9Var;
                c = in6Var2;
                in6Var = in6Var2;
            }
        }
        return in6Var;
    }

    public final mj2 A0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (mj2 mj2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(mj2Var.b);
            arrayList2.add(mj2Var.c);
            arrayList3.add(mj2Var.d);
            arrayList4.add(mj2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        u4f.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new mj2(iArr3, l1f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), l1f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), l1f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        ((ix1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // zjb
    public final void C(long j, int i, nc8 nc8Var) {
        p91 p91Var = (p91) this.a;
        if (p91Var.b == null) {
            nc8Var.run();
        }
        p91Var.b.post(nc8Var);
    }

    @Override // kd2
    public final boolean C1(um umVar) {
        return false;
    }

    @Override // kd2
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public boolean E0(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    public v4 I(int i) {
        return null;
    }

    @Override // v22
    public final boolean I0() {
        return false;
    }

    @Override // kd2
    public final xk8 I1() {
        return null;
    }

    @Override // kd2
    public final boolean J() {
        return false;
    }

    public final void K0() {
        ((qy0) this.a).n0 = false;
    }

    @Override // kd2
    public final boolean K1(long j) {
        return false;
    }

    @Override // kd2
    public final boolean L() {
        return false;
    }

    public final void L0(qm1 qm1Var) {
        ((qy0) this.a).G0 = qm1Var;
    }

    @Override // kd2
    public final int M() {
        return 0;
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        return 0;
    }

    public final void P0() {
        ((qy0) this.a).show();
    }

    public final float Q0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        in6 in6Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                in6Var = this;
            } else {
                i12 = 0;
                in6Var = this;
                i13 = abs;
            }
            if (i12 == ((vk0) in6Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return s1f.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return s1f.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override // kd2
    public final pw1 R() {
        return null;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final float T0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        vk0 vk0Var = (vk0) this.a;
        float Q0 = Q0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = vk0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = vk0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (Q0(i, i2, (int) (((i5 - i) * f2) + i), i6) + Q0) - 1.0f;
    }

    @Override // d2a
    public final boolean U(int i, View view) {
        return false;
    }

    @Override // kd2
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override // qx7
    public final void W(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        fk0 fk0Var = (fk0) this.a;
        if (charSequence != null) {
            if (fk0Var.S()) {
                fk0Var.X(charSequence);
            }
            qk0 qk0Var = fk0Var.m0;
            jo7 jo7Var = qk0Var.q;
            if (jo7Var == null) {
                jo7Var = new jo7();
                qk0Var.q = jo7Var;
            }
            qk0.f(jo7Var, null);
        }
    }

    @Override // kd2
    public final boolean Y() {
        return false;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    public final zj a0(float f, float f2, int i, int i2) {
        zj b2;
        zj b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        vk0 vk0Var = (vk0) this.a;
        int min = Math.min(vk0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw it7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(vk0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw it7.a();
        }
        vk0 vk0Var2 = (vk0) this.a;
        ak akVar = new ak(vk0Var2, max, max2, min, min2, f);
        int i4 = akVar.e;
        int i5 = akVar.c;
        int i6 = i4 + i5;
        int i7 = akVar.f;
        int i8 = (i7 / 2) + akVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !vk0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!vk0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (akVar.a(iArr) && (b3 = akVar.b(i10, i11, iArr)) != null) {
                        return b3;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (akVar.a(iArr) && (b2 = akVar.b(i10, i6, iArr)) != null) {
                return b2;
            }
        }
        ArrayList arrayList = akVar.b;
        if (arrayList.isEmpty()) {
            throw it7.a();
        }
        return (zj) arrayList.get(0);
    }

    @Override // kd2
    public final boolean b() {
        return false;
    }

    @Override // kd2
    public final boolean b0() {
        return false;
    }

    @Override // d2a
    public final void c(int i, boolean z) {
        op0 op0Var = ((hp0) this.a).d;
        op0Var.e0 = i;
        op0Var.J0(true);
    }

    public v4 d0(int i) {
        return null;
    }

    @Override // fk4
    public final boolean e(yj4 yj4Var) {
        return false;
    }

    @Override // kd2
    public final boolean f() {
        return true;
    }

    @Override // kd2
    public final void g() {
        a.t();
        boolean z = j21.a;
        a.q();
        q11.u(((ah1) this.a).n.getParentActivity(), j21.g);
    }

    @Override // kd2
    public final boolean h2(int i) {
        return false;
    }

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    @Override // nmc
    public final void invalidate() {
        ((qd2) ((hd2) this.a).b).invalidate();
    }

    @Override // qp4
    public final Object j(rp4 rp4Var, bz2 bz2Var) {
        Object j = ((xp4) this.a).j(new da3(rp4Var, (byte) 0), bz2Var);
        return j == xz2.a ? j : chc.a;
    }

    @Override // kd2
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override // kd2
    public final utb k2() {
        return null;
    }

    @Override // zjb
    public final boolean l(long j, int i, int i2, int i3, akb akbVar) {
        p91 p91Var = (p91) this.a;
        if (p91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= p91Var.b.getChildCount()) {
                    break;
                }
                View childAt = p91Var.b.getChildAt(i4);
                if (childAt instanceof m91) {
                    m91 m91Var = (m91) childAt;
                    if (m91Var.n != null) {
                        for (int i5 = 0; i5 < m91Var.n.size(); i5++) {
                            ArrayList arrayList = ((n91) m91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = m91Var.n.keyAt(i5);
                                p91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) m91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    akbVar.c = imageReceiver;
                                    wh0 wh0Var = p91Var.j0;
                                    if (wh0Var == null) {
                                        wh0Var = new wh0(this, (byte) 24);
                                        p91Var.j0 = wh0Var;
                                    }
                                    akbVar.e = wh0Var;
                                    akbVar.a = m91Var;
                                    akbVar.g = p91Var.fragmentView;
                                    akbVar.h = ul.M(36.0f);
                                    akbVar.i = p91Var.fragmentView.getBottom();
                                    akbVar.b = null;
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    public final SparseIntArray l0(long j) {
        return (SparseIntArray) ((qm6) this.a).f(j);
    }

    @Override // kd2
    public final boolean l1() {
        return false;
    }

    @Override // kd2
    public final /* synthetic */ boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override // v22
    public final void n(p1 p1Var) {
        int i;
        i = ((e) ((k51) this.a)).currentAccount;
        yt7.f(i).d(p1Var);
    }

    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        return false;
    }

    @Override // fk4
    public final void p(k97 k97Var) {
        sq2 sq2Var = (sq2) this.a;
        sq2Var.p1.presentFragment(q4a.M(sq2Var.a, k97Var));
        sq2Var.dismiss();
    }

    @Override // kd2
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final int s0(boolean z) {
        b32 b32Var = (b32) this.a;
        int i = b32Var.o() ? b32Var.C3 : b32Var.B3;
        if (i <= 0) {
            i = qh7.d1().getInt(b32Var.o() ? "kbd_height_land3" : "kbd_height", ul.M(200.0f));
        }
        int i2 = i + b32Var.T.e;
        if (z) {
            i2 += ul.M(200.0f);
        }
        int i3 = b32Var.h0;
        if (i3 <= 0) {
            return i2;
        }
        tw3 j0 = b32Var.j0();
        return Math.max(ul.M(100.0f), Math.min(i2, ((i3 - b32Var.T.c) - b32Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // kd2
    public final String t(long j) {
        return null;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        mia miaVar = (mia) obj;
        z03 z03Var = ((x03) this.a).e;
        if (miaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        u03 u03Var = z03.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{z03Var.h(), z03Var.m.h((j23) z03Var.e.b, null)});
    }

    @Override // fk4
    public final boolean v() {
        return false;
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    public final void w(mj2 mj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = mj2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(mj2Var.e[0]), mj2Var);
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        boolean z;
        int b2;
        int c2;
        boolean z2;
        int d2 = zadVar.d();
        tp tpVar = (tp) this.a;
        Context context = tpVar.e;
        int d3 = zadVar.d();
        ActionBarContextView actionBarContextView = tpVar.E;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tpVar.E.getLayoutParams();
            if (tpVar.E.isShown()) {
                if (tpVar.m0 == null) {
                    tpVar.m0 = new Rect();
                    tpVar.n0 = new Rect();
                }
                Rect rect = tpVar.m0;
                Rect rect2 = tpVar.n0;
                rect.set(zadVar.b(), zadVar.d(), zadVar.c(), zadVar.a());
                ViewGroup viewGroup = tpVar.K;
                Method method = drc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = tpVar.K;
                WeakHashMap weakHashMap = gpc.a;
                zad a = zoc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b2 = 0;
                } else {
                    b2 = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || tpVar.M != null) {
                    View view2 = tpVar.M;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            tpVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    tpVar.M = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    tpVar.K.addView(tpVar.M, -1, layoutParams);
                }
                View view4 = tpVar.M;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = tpVar.M;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!tpVar.R && r7) {
                    d3 = 0;
                }
                z = r7;
                r7 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r7 = false;
            }
            if (r7) {
                tpVar.E.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = tpVar.M;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return gpc.i(view, d2 != d3 ? zadVar.f(zadVar.b(), d3, zadVar.c(), zadVar.a()) : zadVar);
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override // v22
    public final boolean x() {
        return false;
    }

    @Override // kd2
    public final boolean x0(long j) {
        return false;
    }

    public final float y(bl4 bl4Var, bl4 bl4Var2) {
        int i = (int) bl4Var.a;
        int i2 = (int) bl4Var.b;
        int i3 = (int) bl4Var2.a;
        int i4 = (int) bl4Var2.b;
        float T0 = T0(i, i2, i3, i4);
        float T02 = T0((int) bl4Var2.a, i4, (int) bl4Var.a, i2);
        return Float.isNaN(T0) ? T02 / 7.0f : Float.isNaN(T02) ? T0 / 7.0f : (T0 + T02) / 14.0f;
    }

    @Override // kd2
    public final boolean y1() {
        return false;
    }

    @Override // kd2
    public final void B1() {
    }

    @Override // v22
    public final void Q() {
    }

    @Override // kd2
    public final void S0() {
    }

    @Override // kd2
    public final void c2() {
    }

    @Override // d2a
    public final void d() {
    }

    @Override // v22
    public final void e0() {
    }

    @Override // fk4
    public final void i() {
    }

    @Override // kd2
    public final void j2() {
    }

    @Override // kd2
    public final void q() {
    }

    @Override // kd2
    public final void q0() {
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
    }

    @Override // kd2
    public final void B0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void F1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
    }

    @Override // kd2
    public final void S(k97 k97Var) {
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void X(int i) {
    }

    @Override // d2a
    public final void a(float f) {
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
    }

    @Override // kd2
    public final void c1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void f0(String str) {
    }

    @Override // zjb
    public final void h(boolean z) {
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
    }

    @Override // ir
    public void r(int i) {
    }

    @Override // ir
    public void s(int i) {
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void J1(String str, String str2) {
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void Z1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override // fk4
    public final void o(k97 k97Var, View view, int i) {
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    public /* synthetic */ in6(Object obj) {
        this.a = obj;
    }

    public in6(int i, int i2, int... iArr) {
        uv5[] uv5VarArr = new uv5[(iArr.length / 2) + 1];
        this.a = uv5VarArr;
        uv5 uv5Var = new uv5(i, i2);
        int i3 = 0;
        uv5VarArr[0] = uv5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((uv5[]) this.a)[i4] = new uv5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public in6(Context context, nvb nvbVar) {
        qy0 qy0Var = new qy0(1, nvbVar, context, false);
        this.a = qy0Var;
        qy0Var.F();
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // kd2
    public final void p0(qd2 qd2Var, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // kd2
    public final void H(qd2 qd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
