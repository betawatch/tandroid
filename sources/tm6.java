// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class tm6 implements lx7, es, u2a, um0, lna, ni7, s57, gb9, jj1, w22, eb5, qk, hmf, rz9, j43, ce6, jj2 {
    public static tm6 d;
    public final /* synthetic */ byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final z0i e = new z0i(1);

    public tm6(byte b) {
        m7i m7iVar;
        this.a = b;
        byte b2 = 2;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.b = new y4(this);
                    break;
                } else {
                    this.b = new z4(this);
                    break;
                }
            case 25:
                this.b = new m59(ox4.l, b2);
                break;
            case 27:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                try {
                    m7iVar = (m7i) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    m7iVar = e;
                }
                m7i[] m7iVarArr = {z0i.b, m7iVar};
                d6i d6iVar = new d6i();
                d6iVar.a = m7iVarArr;
                Charset charset = p1i.a;
                this.b = d6iVar;
                break;
        }
    }

    public static tm6 A() {
        tm6 tm6Var;
        synchronized (c) {
            tm6Var = d;
            if (tm6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                tm6 tm6Var2 = new tm6(handlerThread.getLooper());
                d = tm6Var2;
                tm6Var = tm6Var2;
            }
        }
        return tm6Var;
    }

    public static Task E(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        emg.a(1, new kv4((Object) callable, (Object) taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        b82 b82Var = (b82) this.b;
        b82Var.W(z, i, i2, 0L, false);
        w97 w97Var = b82Var.o0;
        if (w97Var != null) {
            w97Var.g();
            b82Var.o0 = null;
        }
    }

    public final void C() {
        j35 j35Var;
        zs0 zs0Var = (zs0) this.b;
        vs0 vs0Var = zs0Var.n;
        j35Var = ((e) zs0Var).glassEngine;
        j35Var.g();
        o2a o2aVar = zs0Var.c;
        if (o2aVar != null) {
            o2aVar.invalidate();
        }
        if (zs0Var.s == null) {
            pm.r(vs0Var);
            pm.i3(vs0Var, 300L);
        }
    }

    @Override // um0
    public final int C0() {
        ld0 ld0Var = (ld0) this.b;
        hn0 hn0Var = ld0Var.e0;
        return en2.f(ld0Var.f0, 352321535, hn0Var.a(hn0Var.d));
    }

    public boolean D(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // um0
    public final float D0() {
        return -1.0f;
    }

    public final void F(int i, Object obj, gy9 gy9Var) {
        fl2 fl2Var = (fl2) this.b;
        fl2Var.A(i, 3);
        gy9Var.d((q3) obj, fl2Var.a);
        fl2Var.A(i, 4);
    }

    @Override // jj2
    public final boolean F0(float f, float f2) {
        return ((cl3) this.b).i0.isInPreviewMode();
    }

    @Override // um0
    public final float H0() {
        return -1.0f;
    }

    @Override // lna
    public final float I0() {
        int h;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                h = xh0.h(((h81) obj).T);
                break;
            default:
                h = xh0.h(((gk1) obj).X0);
                break;
        }
        return c50.d(9.66f, h, 0);
    }

    @Override // jj2
    public final void J(float f, float f2) {
        fo5 fo5Var;
        fo5Var = ((e) ((cl3) this.b).i0).parentLayout;
        ((ActionBarLayout) fo5Var).p();
    }

    @Override // jj1
    public final void K0(boolean z) {
        ((ywf) this.b).setEditPillHidden(z);
    }

    @Override // jj2
    public final boolean N0(View view, float f, float f2) {
        return false;
    }

    @Override // jj2
    public final boolean U() {
        return true;
    }

    @Override // rz9
    public final bm6 V() {
        return null;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        boolean z;
        int b;
        int c2;
        boolean z2;
        int d2 = qbgVar.d();
        pq pqVar = (pq) this.b;
        Context context = pqVar.e;
        int d3 = qbgVar.d();
        ActionBarContextView actionBarContextView = pqVar.H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pqVar.H.getLayoutParams();
            if (pqVar.H.isShown()) {
                if (pqVar.p0 == null) {
                    pqVar.p0 = new Rect();
                    pqVar.q0 = new Rect();
                }
                Rect rect = pqVar.p0;
                Rect rect2 = pqVar.q0;
                rect.set(qbgVar.b(), qbgVar.d(), qbgVar.c(), qbgVar.a());
                ViewGroup viewGroup = pqVar.N;
                Method method = esf.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = pqVar.N;
                WeakHashMap weakHashMap = fqf.a;
                qbg a = ypf.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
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
                if (i <= 0 || pqVar.P != null) {
                    View view2 = pqVar.P;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            pqVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    pqVar.P = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    pqVar.N.addView(pqVar.P, -1, layoutParams);
                }
                View view4 = pqVar.P;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = pqVar.P;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!pqVar.U && r7) {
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
                pqVar.H.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = pqVar.P;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return fqf.i(view, d2 != d3 ? qbgVar.f(qbgVar.b(), d3, qbgVar.c(), qbgVar.a()) : qbgVar);
    }

    @Override // w22
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((wu1) ((s12) this.b).n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override // um0
    public final int a0() {
        ld0 ld0Var = (ld0) this.b;
        hn0 hn0Var = ld0Var.e0;
        return en2.f(ld0Var.f0, 553648127, hn0Var.a(hn0Var.c));
    }

    @Override // eb5
    public final int b(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // lna
    public final int b1() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                return ((h81) obj).U;
            default:
                gk1 gk1Var = (gk1) obj;
                return gk1Var.Y0 + gk1Var.Z0;
        }
    }

    @Override // jj1
    public final View b2() {
        return (ywf) this.b;
    }

    @Override // ce6
    public final void c() {
        u63 u63Var = (u63) this.b;
        u63Var.F.c();
        IOException iOException = u63Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // um0
    public final float c1() {
        return 0.0f;
    }

    @Override // eb5
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override // jj2
    public final boolean d1() {
        return false;
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        z77 messageObject;
        vg1 vg1Var = (vg1) this.b;
        HashSet hashSet = vg1Var.u0;
        if ((view instanceof wl1) && (messageObject = ((wl1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                vg1Var.i1(true);
                vg1Var.W0();
                vg1Var.I.f();
                return;
            }
        }
        vg1Var.U0(view, f, f2);
    }

    @Override // um0
    public final int f1() {
        return 0;
    }

    @Override // s57
    public final void g(p57 p57Var, t57 t57Var) {
        ((he1) this.b).f.removeCallbacksAndMessages(p57Var);
    }

    @Override // u2a
    public final CharSequence getContentDescription() {
        gy gyVar = (gy) this.b;
        return String.valueOf(Math.round((gyVar.a.getProgress() * (gyVar.c - r0)) + gyVar.b));
    }

    @Override // jj2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // u2a
    public final int h0() {
        gy gyVar = (gy) this.b;
        return gyVar.c - gyVar.b;
    }

    @Override // w22
    public final void i(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        wu1 wu1Var = (wu1) ((s12) this.b).n1;
        if (wu1Var.y5()) {
            fba c2 = fba.c(tL_userContact_old2, wu1Var.q6, wu1Var.K5, wu1Var.q4, null, null, z, i, 0);
            c2.K = wu1Var.h7();
            c2.Q = 0L;
            c2.L = false;
            c2.S = j;
            c2.T = wu1Var.t7();
            c2.V = wu1Var.D5;
            wu1Var.getSendMessagesHelper().q0(c2);
            wu1Var.K4();
        }
    }

    @Override // hmf
    public final void invalidate() {
        ((hc2) ((yb2) this.b).b).invalidate();
    }

    @Override // um0
    public final int j() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ld0 ld0Var = (ld0) obj;
                hn0 hn0Var = ld0Var.e0;
                return ave.q1(ld0Var.f0, hn0Var.a(hn0Var.e));
            default:
                return ((ChatAttachAlertPhotoLayout) obj).d.i4;
        }
    }

    @Override // s57
    public final void k(p57 p57Var, t57 t57Var) {
        he1 he1Var = (he1) this.b;
        Handler handler = he1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = he1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (p57Var == ((ge1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new fe1(this, i2 < arrayList.size() ? (ge1) arrayList.get(i2) : null, t57Var, p57Var), p57Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // rz9
    public final boolean k1(int i) {
        return true;
    }

    public x4 l(int i) {
        return null;
    }

    @Override // u2a
    public final void n(boolean z, float f) {
        gy gyVar = (gy) this.b;
        int round = Math.round(((gyVar.c - r6) * f) + gyVar.b);
        if (round != oia.V0) {
            oia.V0 = round;
            SharedPreferences.Editor edit = gg7.g1().edit();
            edit.putInt("iv_font_size", oia.V0);
            edit.commit();
            gyVar.f.y0[0].getAdapter().H.clear();
            l lVar = gyVar.f;
            for (int i = 0; i < 2; i++) {
                lVar.y0[i].c.f();
                iy iyVar = lVar.y0[i].c;
                ArrayList arrayList = iyVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wjc wjcVar = (wjc) arrayList.get(i2);
                    if (wjcVar != null) {
                        wjcVar.cachedWidth = 0;
                        wjcVar.cachedHeight = 0;
                    }
                }
                Utilities.e.a(iyVar.P);
                Utilities.e.c(iyVar.P, 100L);
            }
            gyVar.invalidate();
        }
    }

    @Override // rz9
    public final bm6 o0() {
        return null;
    }

    @Override // um0
    public final int o1() {
        ld0 ld0Var = (ld0) this.b;
        hn0 hn0Var = ld0Var.e0;
        return ave.q1(ld0Var.f0, hn0Var.a(hn0Var.b));
    }

    @Override // rz9
    public final void r(int i) {
        pm.h3(new p92(this, (byte) 7));
    }

    @Override // ni7
    public final void s(boolean z) {
        fo5 fo5Var;
        fo5 fo5Var2;
        fo5 fo5Var3;
        fo5 fo5Var4;
        q91 q91Var = (q91) this.b;
        q91Var.finishFragment();
        fo5Var = ((e) q91Var).parentLayout;
        if (fo5Var != null) {
            fo5Var2 = ((e) q91Var).parentLayout;
            if (fo5Var2.getFragmentStack().size() >= 2) {
                fo5Var3 = ((e) q91Var).parentLayout;
                List fragmentStack = fo5Var3.getFragmentStack();
                fo5Var4 = ((e) q91Var).parentLayout;
                e eVar = (e) fragmentStack.get(fo5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof wu1) {
                    ((wu1) eVar).q6(q91Var.T, q91Var.U + 86400, z);
                    return;
                }
                return;
            }
        }
        wu1 wu1Var = q91Var.R;
        if (wu1Var != null) {
            wu1Var.q6(q91Var.T, q91Var.U + 86400, z);
        }
    }

    @Override // eb5
    public final int t() {
        return pm.M(16.0f);
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // eb5
    public final void v(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override // jj1
    public final void v1(RectF rectF) {
        ((ywf) this.b).l(rectF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c5, code lost:
    
        if (r1 == r3) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0348, code lost:
    
        throw rq4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x034d, code lost:
    
        throw rq4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x035b, code lost:
    
        throw rq4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x03d2, code lost:
    
        throw rq4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x03d7, code lost:
    
        throw rq4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0402, code lost:
    
        throw rq4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x01c8, code lost:
    
        if (r1 != r3) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x01d7, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x01d3, code lost:
    
        if (r2 != 1) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03c9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final la3 w(gk4 gk4Var) {
        int i;
        dk7 dk7Var;
        int d2;
        int d3;
        ilf O = gk4Var.O();
        x54 x54Var = gk4Var.N().a;
        sq4 N = gk4Var.N();
        ilf O2 = gk4Var.O();
        int i2 = qp8.G(8)[N.b];
        il0 il0Var = (il0) gk4Var.c;
        int i3 = il0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (os2.a(i2, i5, i6)) {
                    il0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = O2.a << 2;
        int i9 = i8 + 17;
        int i10 = O2.d;
        il0 il0Var2 = new il0(i9, i9);
        il0Var2.e(0, 0, 9, 9);
        int i11 = i8 + 9;
        il0Var2.e(i11, 0, 8, 9);
        il0Var2.e(0, i11, 9, 8);
        int[] iArr = O2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    il0Var2.e(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        byte b = 1;
        il0Var2.e(6, 9, 1, i8);
        il0Var2.e(9, 6, i8, 1);
        if (O2.a > 6) {
            int i18 = i8 + 6;
            il0Var2.e(i18, 0, 3, 6);
            il0Var2.e(0, i18, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i19 = i3 - 1;
        int i20 = i19;
        boolean z = true;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i20 > 0) {
            if (i20 == i17) {
                i20--;
            }
            int i24 = 0;
            while (i24 < i3) {
                int i25 = z ? i19 - i24 : i24;
                byte b2 = b;
                int i26 = 0;
                for (int i27 = i16; i26 < i27; i27 = 2) {
                    int i28 = i20 - i26;
                    if (!il0Var2.b(i28, i25)) {
                        i22++;
                        i23 <<= 1;
                        if (il0Var.b(i28, i25)) {
                            i23 |= 1;
                        }
                        if (i22 == 8) {
                            bArr[i21] = (byte) i23;
                            i21++;
                            i22 = 0;
                            i23 = 0;
                        }
                    }
                    i26++;
                }
                i24++;
                b = b2;
                i16 = 2;
            }
            z = !z;
            i20 -= 2;
            i16 = 2;
            i17 = 6;
        }
        byte b3 = b;
        if (i21 != i10) {
            throw rq4.a();
        }
        if (i10 != O.d) {
            h58.d();
            return null;
        }
        ctg ctgVar = O.c[x54Var.ordinal()];
        hlf[] hlfVarArr = (hlf[]) ctgVar.b;
        byte b4 = ctgVar.a;
        int i29 = 0;
        for (hlf hlfVar : hlfVarArr) {
            i29 += hlfVar.a;
        }
        ctg[] ctgVarArr = new ctg[i29];
        int i30 = 0;
        for (hlf hlfVar2 : hlfVarArr) {
            int i31 = 0;
            while (i31 < hlfVar2.a) {
                byte b5 = hlfVar2.b;
                ctgVarArr[i30] = new ctg(b5, new byte[b4 + b5]);
                i31++;
                i30++;
            }
        }
        int length2 = ((byte[]) ctgVarArr[0].b).length;
        int i32 = i29 - 1;
        while (i32 >= 0 && ((byte[]) ctgVarArr[i32].b).length != length2) {
            i32--;
        }
        int i33 = i32 + 1;
        int i34 = length2 - b4;
        int i35 = 0;
        for (int i36 = 0; i36 < i34; i36++) {
            int i37 = 0;
            while (i37 < i30) {
                ((byte[]) ctgVarArr[i37].b)[i36] = bArr[i35];
                i37++;
                i35++;
            }
        }
        int i38 = i33;
        while (i38 < i30) {
            ((byte[]) ctgVarArr[i38].b)[i34] = bArr[i35];
            i38++;
            i35++;
        }
        int length3 = ((byte[]) ctgVarArr[0].b).length;
        while (i34 < length3) {
            int i39 = i35;
            int i40 = 0;
            while (i40 < i30) {
                ((byte[]) ctgVarArr[i40].b)[i40 < i33 ? i34 : i34 + 1] = bArr[i39];
                i40++;
                i39++;
            }
            i34++;
            i35 = i39;
        }
        int i41 = 0;
        for (int i42 = 0; i42 < i29; i42++) {
            i41 += ctgVarArr[i42].a;
        }
        byte[] bArr2 = new byte[i41];
        byte b6 = O.a;
        if (b6 != b3) {
            x54 x54Var2 = x54.b;
            if (b6 != 2) {
                if (b6 == 3) {
                }
            }
            i = 0;
        } else {
            int ordinal = x54Var.ordinal();
            if (ordinal == 0) {
                i = 3;
            }
        }
        int i43 = 0;
        int i44 = 0;
        for (int i45 = 0; i45 < i29; i45++) {
            ctg ctgVar2 = ctgVarArr[i45];
            byte[] bArr3 = (byte[]) ctgVar2.b;
            byte b7 = ctgVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i46 = 0; i46 < length4; i46++) {
                iArr2[i46] = bArr3[i46] & 255;
            }
            int length5 = bArr3.length - b7;
            try {
                int z2 = ((m59) this.b).z(iArr2, length5);
                if ((z2 << 1) > length5 - i) {
                    dh2 dh2Var = dh2.c;
                    if (u99.a) {
                        throw new dh2();
                    }
                    throw dh2.c;
                }
                if (z2 > 0) {
                    for (int i47 = 0; i47 < b7; i47++) {
                        bArr3[i47] = (byte) iArr2[i47];
                    }
                }
                i43 += z2;
                System.arraycopy(bArr3, 0, bArr2, i44, b7);
                i44 += b7;
            } catch (yc9 unused) {
                dh2 dh2Var2 = dh2.c;
                if (u99.a) {
                    throw new dh2();
                }
                throw dh2.c;
            }
        }
        jl0 jl0Var = new jl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        gl1 gl1Var = null;
        int i48 = -1;
        int i49 = -1;
        while (true) {
            try {
                int a = jl0Var.a();
                dk7 dk7Var2 = dk7.c;
                x54 x54Var3 = x54Var;
                if (a < 4 || (d3 = jl0Var.d(4)) == 0) {
                    dk7Var = dk7Var2;
                } else if (d3 == 1) {
                    dk7Var = dk7.d;
                } else if (d3 == 2) {
                    dk7Var = dk7.e;
                } else if (d3 == 3) {
                    dk7Var = dk7.f;
                } else if (d3 == 4) {
                    dk7Var = dk7.h;
                } else if (d3 == 5) {
                    dk7Var = dk7.s;
                } else if (d3 == 7) {
                    dk7Var = dk7.n;
                } else if (d3 == 8) {
                    dk7Var = dk7.r;
                } else if (d3 == 9) {
                    dk7Var = dk7.w;
                } else {
                    if (d3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    dk7Var = dk7.x;
                }
                int ordinal2 = dk7Var.ordinal();
                int i50 = i43;
                if (ordinal2 != 0) {
                    if (ordinal2 == 3) {
                        if (i48 != -1 || jl0Var.a() < 16) {
                            break;
                        }
                        i48 = jl0Var.d(8);
                        if ((i48 >>> 4) > (i48 & 15)) {
                            throw rq4.a();
                        }
                        i49 = jl0Var.d(8);
                    } else if (ordinal2 == 5) {
                        int d4 = jl0Var.d(8);
                        if ((d4 & 128) != 0) {
                            if ((d4 & ws7.V2) != 128) {
                                if ((d4 & ws7.A3) != 192) {
                                    throw rq4.a();
                                }
                                d2 = ((d4 & 31) << 16) | jl0Var.d(16);
                                if (d2 < 16384 || d2 > 999999) {
                                    break;
                                }
                            } else {
                                d2 = ((d4 & 63) << 8) | jl0Var.d(8);
                                if (d2 < 128) {
                                    throw rq4.a();
                                }
                            }
                        } else {
                            d2 = d4 & ws7.K1;
                        }
                        HashMap hashMap = gl1.d;
                        if (d2 < 0 || d2 >= 900) {
                            break;
                        }
                        gl1 gl1Var2 = (gl1) gl1.d.get(Integer.valueOf(d2));
                        if (gl1Var2 != null) {
                            if (!(gl1Var2.b != null || Charset.isSupported(gl1Var2.name()))) {
                                gl1Var = null;
                                if (gl1Var == null) {
                                    throw rq4.a();
                                }
                            }
                        }
                        gl1Var = gl1Var2;
                        if (gl1Var == null) {
                        }
                    } else if (ordinal2 == 7) {
                        if (z3 || z4) {
                            break;
                        }
                        z3 = true;
                        z5 = true;
                    } else if (ordinal2 == 8) {
                        if (z3 || z4) {
                            break;
                        }
                        int d5 = jl0Var.d(8);
                        if (d5 < 100) {
                            sb.append((char) ((d5 / 10) + 48));
                            sb.append((char) ((d5 % 10) + 48));
                        } else {
                            int i51 = d5 - 100;
                            if ((i51 < 65 || i51 > 90) && (i51 < 97 || i51 > 122)) {
                                break;
                            }
                            sb.append((char) i51);
                        }
                        z3 = true;
                        z6 = true;
                    } else if (ordinal2 != 9) {
                        int d6 = jl0Var.d(dk7Var.a(O));
                        int ordinal3 = dk7Var.ordinal();
                        if (ordinal3 == 1) {
                            js7.e(jl0Var, sb, d6);
                        } else if (ordinal3 == 2) {
                            js7.a(jl0Var, sb, d6, z3);
                        } else if (ordinal3 == 4) {
                            js7.b(jl0Var, sb, d6, gl1Var, arrayList);
                        } else {
                            if (ordinal3 != 6) {
                                throw rq4.a();
                            }
                            js7.d(jl0Var, sb, d6);
                        }
                        z4 = true;
                    } else {
                        if (jl0Var.d(4) != 1) {
                            throw rq4.a();
                        }
                        js7.c(jl0Var, sb, jl0Var.d(dk7Var.a(O)));
                        z4 = true;
                    }
                }
                if (dk7Var == dk7Var2) {
                    la3 la3Var = new la3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, x54Var3.toString(), i48, i49, gl1Var != null ? z5 ? 4 : z6 ? 6 : 2 : z5 ? 3 : z6 ? 5 : 1);
                    la3Var.d = Integer.valueOf(i50);
                    return la3Var;
                }
                x54Var = x54Var3;
                i43 = i50;
            } catch (IllegalArgumentException unused2) {
                throw rq4.a();
            }
        }
    }

    @Override // lna
    public final void x(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                zn0 zn0Var = ((h81) obj).X;
                if (zn0Var != null && zn0Var.f != z) {
                    zn0Var.a(z, true);
                    break;
                }
                break;
            default:
                Runnable runnable = ((gk1) obj).V0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // um0
    public final int y0() {
        return 0;
    }

    public x4 z(int i) {
        return null;
    }

    @Override // j43
    public final void z0() {
        ((u33) this.b).d.invalidate();
    }

    @Override // j43
    public final void Y1() {
    }

    @Override // jj2
    public final void c0() {
    }

    @Override // jj2
    public final void i0() {
    }

    @Override // u2a
    public final void y() {
    }

    @Override // j43
    public final void S1(boolean z) {
    }

    @Override // j43
    public final void T0(boolean z) {
    }

    public void f(int i) {
    }

    public void h(int i) {
    }

    @Override // rz9
    public final void p1(ArrayList arrayList) {
    }

    @Override // jj2
    public final void p(float f, float f2) {
    }

    @Override // jj2
    public final void S0(View view, float f, float f2) {
    }

    @Override // jj2
    public final void m(View view, float f, float f2) {
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }

    @Override // jj2
    public final void q(View view, float f, float f2) {
    }

    public tm6(jo5 jo5Var) {
        this.a = (byte) 8;
        z6i.h(jo5Var);
        this.b = jo5Var;
    }

    public tm6(Looper looper) {
        this.a = (byte) 0;
        od9 od9Var = new od9(looper);
        Looper.getMainLooper();
        this.b = od9Var;
    }

    public /* synthetic */ tm6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tm6(fl2 fl2Var) {
        this.a = (byte) 22;
        Charset charset = gv5.a;
        this.b = fl2Var;
        fl2Var.a = this;
    }

    public tm6(EditText editText) {
        this.a = (byte) 29;
        this.b = new nw3(editText);
    }
}
