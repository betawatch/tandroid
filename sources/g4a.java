// default package

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g4a implements bl, ag7, gy0, uga, w68, h3b, rs7, kf7, xca, aw1, mo8, kl1, wh5, ag4, nda, t83, sn6 {
    public static g4a c;
    public static final h4a d = new h4a(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile g4a f;
    public final /* synthetic */ byte a;
    public Object b;

    public g4a(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new CopyOnWriteArrayList();
                break;
            case 12:
                this.b = new LongSparseArray();
                break;
            case 28:
                this.b = new zl8(e45.l, (byte) 12);
                break;
            default:
                this.b = new sa7[il.values().length];
                break;
        }
    }

    public static synchronized g4a C() {
        g4a g4aVar;
        synchronized (g4a.class) {
            g4aVar = c;
            if (g4aVar == null) {
                g4aVar = new g4a((byte) 0, false);
                c = g4aVar;
            }
        }
        return g4aVar;
    }

    public static g4a M(Context context) {
        g4a g4aVar;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                g4a g4aVar2 = new g4a((byte) 1, false);
                us4 us4Var = new us4((byte) 11);
                us4Var.b = applicationContext;
                us4Var.c = applicationContext.getContentResolver();
                g4aVar2.b = us4Var;
                f = g4aVar2;
            }
            g4aVar = f;
        }
        return g4aVar;
    }

    @Override // wh5
    public final void A() {
        ((ChatAttachAlertPhotoLayout) this.b).T.P0(true);
    }

    public final LongSparseArray B(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // kl1
    public final View B0() {
        return (oue) this.b;
    }

    @Override // ag7
    public final boolean C0(hf7 hf7Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (hf7Var != e9Var.c) {
                    lf7 lf7Var = ((byb) hf7Var).A;
                    ag7 ag7Var = e9Var.e;
                    if (ag7Var != null) {
                        return ag7Var.C0(hf7Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((ar) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(e38.s1, hf7Var);
                return true;
        }
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                a1 a1Var = (a1) this.b;
                a1Var.i1(i, i2, z);
                a1Var.dismiss();
                break;
            default:
                an.i3(new bf((Object) this, i, (byte) 7), 50L);
                break;
        }
    }

    @Override // wh5
    public final int E(Object obj) {
        if (!(obj instanceof o25)) {
            int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
            return indexOf >= 0 ? indexOf : TLObject.FLAG_31;
        }
        l25 l25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
        if (l25Var == null) {
            return TLObject.FLAG_31;
        }
        o25 o25Var = (o25) obj;
        o25[] o25VarArr = l25Var.e;
        for (int i = 0; i < o25VarArr.length; i++) {
            o25 o25Var2 = o25VarArr[i];
            if (o25Var2 == o25Var || o25Var2.d(o25Var)) {
                return ChatAttachAlertPhotoLayout.U1.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // nda
    public final fv6 F() {
        return null;
    }

    @Override // wh5
    public final void G(zh5 zh5Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        p42 p42Var = chatAttachAlertPhotoLayout.f1;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        g92Var.b();
        boolean z = g92Var.e;
        boolean z2 = false;
        int M = (z && chatAttachAlertPhotoLayout.j1) ? an.M(56.0f) : 0;
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, g92Var.s - g92Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        zh5Var.j = z2;
        zh5Var.k = z3;
        zh5Var.l = max;
        zh5Var.m = M;
        zh5Var.n = paddingBottom;
        int i = zh5Var.a;
        while (i <= zh5Var.b) {
            p42Var.b(chatAttachAlertPhotoLayout.g1, an.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
            int i2 = p42Var.c;
            int i3 = p42Var.b;
            int i4 = p42Var.d;
            int i5 = p42Var.a;
            int i6 = i;
            zh5Var.p(i6, i2, i2, i3, i4, xr1.i(i5, 1, i3, i2 * i5), chatAttachAlertPhotoLayout.y0(i, i2, chatAttachAlertPhotoLayout.h1));
            i = i6 + 1;
        }
    }

    @Override // nda
    public final fv6 H() {
        return null;
    }

    @Override // wh5
    public final float I() {
        int topScrollOffset;
        topScrollOffset = ((ChatAttachAlertPhotoLayout) this.b).getTopScrollOffset();
        return topScrollOffset + r1.d1.c.m;
    }

    @Override // nda
    public final boolean J(int i) {
        return true;
    }

    @Override // wh5
    public final int K() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    @Override // wh5
    public final void N(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = kq7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = q82Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = q82Var.getChildAt(i3);
            if ((childAt instanceof uo8) && (childAt.getTag() instanceof Integer)) {
                g92Var.L((uo8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (g92Var.b() > 30 && t42Var.V0) {
            chatAttachAlertPhotoLayout.g0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.m0();
        t42Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.i0();
        q82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // t83
    public final void O() {
        ((e83) this.b).d.invalidate();
    }

    @Override // ag4
    public final void P(int i, float f2, float f3, bg4 bg4Var) {
        ((nc2) this.b).r0(f2);
    }

    public final boolean Q(tb7 tb7Var) {
        us4 us4Var = (us4) this.b;
        wb7 wb7Var = tb7Var.a;
        us4Var.getClass();
        int i = wb7Var.c;
        String str = wb7Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) us4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || us4Var.W(wb7Var, "android.permission.STATUS_BAR_SERVICE") || us4Var.W(wb7Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) us4Var.c, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                        if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            rmf.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void R(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    public final Object S(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    public final void T(int i, Object obj, bca bcaVar) {
        gp2 gp2Var = (gp2) this.b;
        gp2Var.A(i, 3);
        bcaVar.g((p3) obj, gp2Var.a);
        gp2Var.A(i, 4);
    }

    @Override // w68
    public final void V0(Object obj) {
        tl0 tl0Var = (tl0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (tl0Var.S()) {
                tl0Var.X(tl0Var.q(R.string.fingerprint_not_recognized));
            }
            em0 em0Var = tl0Var.p0;
            if (em0Var.l) {
                Executor executor = em0Var.b;
                if (executor == null) {
                    executor = new rl0((byte) 1);
                }
                executor.execute(new kl0(tl0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            em0 em0Var2 = tl0Var.p0;
            lx7 lx7Var = em0Var2.s;
            if (lx7Var == null) {
                lx7Var = new lx7();
                em0Var2.s = lx7Var;
            }
            em0.f(lx7Var, Boolean.FALSE);
        }
    }

    @Override // sn6
    public final void b() {
        fb3 fb3Var = (fb3) this.b;
        fb3Var.F.b();
        IOException iOException = fb3Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // h3b
    public final float b0() {
        return w50.d(9.66f, wi0.h(((x91) this.b).T), 0);
    }

    @Override // wh5
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // xca
    public final void d(int i, boolean z) {
        rj1 rj1Var = ((pj1) this.b).f;
        rj1Var.H = i;
        rj1Var.d(true);
    }

    @Override // kl1
    public final void d0(boolean z) {
        ((oue) this.b).setEditPillHidden(z);
    }

    @Override // ag7
    public final void e(hf7 hf7Var, boolean z) {
        switch (this.a) {
            case 3:
                if (hf7Var instanceof byb) {
                    ((byb) hf7Var).z.k().c(false);
                }
                ag7 ag7Var = ((e9) this.b).e;
                if (ag7Var != null) {
                    ag7Var.e(hf7Var, z);
                    break;
                }
                break;
            default:
                ((ar) this.b).g(hf7Var);
                break;
        }
    }

    @Override // ag4
    public final void e0(float f2, int i) {
        nc2 nc2Var = (nc2) this.b;
        nc2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !nc2Var.S) {
            nc2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                nc2Var.I.setFocusableInTouchMode(false);
            }
        }
        e38.e().k(e38.m1, 512);
    }

    @Override // h3b
    public final int f0() {
        return ((x91) this.b).U;
    }

    @Override // wh5
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        pp9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override // kl1
    public final void g0(RectF rectF) {
        ((oue) this.b).l(rectF);
    }

    @Override // uga
    public final CharSequence getContentDescription() {
        y40 y40Var = (y40) this.b;
        return qo6.a0("AccDescrPlayerDuration", null, 2131754801, qo6.G(y40Var.v2 / 60, "Minutes", new Object[0]) + ' ' + qo6.G(y40Var.v2 % 60, "Seconds", new Object[0]), qo6.G(y40Var.w2 / 60, "Minutes", new Object[0]) + ' ' + qo6.G(y40Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override // uga
    public final int h0() {
        return 0;
    }

    @Override // wh5
    public final Object i(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        int size = arrayList.size();
        if (i < size) {
            return arrayList.get(i);
        }
        int i2 = i - size;
        l25 l25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
        if (l25Var == null) {
            return null;
        }
        o25[] o25VarArr = l25Var.e;
        if (i2 < o25VarArr.length) {
            return o25VarArr[i2];
        }
        return null;
    }

    @Override // kf7
    public final void j(hf7 hf7Var, lf7 lf7Var) {
        ((eg1) this.b).f.removeCallbacksAndMessages(hf7Var);
    }

    @Override // nda
    public final void k(int i) {
        an.h3(new xc2(this, (byte) 7));
    }

    @Override // aw1
    public final void m(String str) {
        ((rx1) ((wp0) this.b).c).Da(str, false);
    }

    @Override // uga
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f2);
        }
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var == null || !vh7Var.U3()) {
            return;
        }
        ((y40) this.b).S0(vh7Var, false);
    }

    @Override // rs7
    public final void p(boolean z) {
        yw5 yw5Var;
        yw5 yw5Var2;
        yw5 yw5Var3;
        yw5 yw5Var4;
        ib1 ib1Var = (ib1) this.b;
        ib1Var.finishFragment();
        yw5Var = ((e) ib1Var).parentLayout;
        if (yw5Var != null) {
            yw5Var2 = ((e) ib1Var).parentLayout;
            if (yw5Var2.getFragmentStack().size() >= 2) {
                yw5Var3 = ((e) ib1Var).parentLayout;
                List fragmentStack = yw5Var3.getFragmentStack();
                yw5Var4 = ((e) ib1Var).parentLayout;
                e eVar = (e) fragmentStack.get(yw5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof rx1) {
                    ((rx1) eVar).q6(ib1Var.T, ib1Var.U + 86400, z);
                    return;
                }
                return;
            }
        }
        rx1 rx1Var = ib1Var.R;
        if (rx1Var != null) {
            rx1Var.q6(ib1Var.T, ib1Var.U + 86400, z);
        }
    }

    @Override // xca
    public final boolean p1(int i, View view) {
        return false;
    }

    @Override // wh5
    public final void q() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // h3b
    public final void r(boolean z) {
        bp0 bp0Var = ((x91) this.b).X;
        if (bp0Var == null || bp0Var.f == z) {
            return;
        }
        bp0Var.a(z, true);
    }

    @Override // wh5
    public final void s() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // kf7
    public final void t(hf7 hf7Var, lf7 lf7Var) {
        eg1 eg1Var = (eg1) this.b;
        Handler handler = eg1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = eg1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (hf7Var == ((dg1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new cg1(this, i2 < arrayList.size() ? (dg1) arrayList.get(i2) : null, lf7Var, hf7Var), hf7Var, SystemClock.uptimeMillis() + 200);
    }

    public final void u(am0 am0Var, zl0 zl0Var) {
        cz4 cz4Var = (cz4) this.b;
        if (cz4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (cz4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        cz4 cz4Var2 = (cz4) this.b;
        tl0 tl0Var = (tl0) cz4Var2.D("androidx.biometric.BiometricFragment");
        if (tl0Var == null) {
            tl0Var = new tl0();
            cg0 cg0Var = new cg0(cz4Var2);
            cg0Var.f(0, tl0Var, "androidx.biometric.BiometricFragment");
            cg0Var.e(true, true);
            cz4Var2.A(true);
            cz4Var2.E();
        }
        by4 k = tl0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        tl0Var.p0.d = am0Var;
        int a = b0g.a(am0Var, zl0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && zl0Var == null) {
            tl0Var.p0.e = cpg.a();
        } else {
            tl0Var.p0.e = zl0Var;
        }
        boolean R = tl0Var.R();
        em0 em0Var = tl0Var.p0;
        if (R) {
            em0Var.i = tl0Var.q(R.string.confirm_device_credential_password);
        } else {
            em0Var.i = null;
        }
        if (tl0Var.R() && new xl0(new wl0(k, (byte) 0)).a(e38.d4) != 0) {
            tl0Var.p0.l = true;
            tl0Var.T();
        } else if (tl0Var.p0.n) {
            tl0Var.o0.postDelayed(new sl0(tl0Var), 600L);
        } else {
            tl0Var.Y();
        }
    }

    @Override // wh5
    public final void v(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        g92Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = g92Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        g92Var.b();
        boolean z2 = g92Var.f;
        p42 p42Var = chatAttachAlertPhotoLayout.b1;
        p42Var.b(chatAttachAlertPhotoLayout.g1, an.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
        chatAttachAlertPhotoLayout.Z0 = p42Var.c;
        p52 p52Var = chatAttachAlertPhotoLayout.U;
        p52Var.x1(i);
        int i5 = p42Var.d;
        int i6 = p42Var.e;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        if (q82Var.getPaddingLeft() != i5 || q82Var.getPaddingRight() != i6) {
            q82Var.setPadding(i5, q82Var.getPaddingTop(), i6, q82Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    g92Var.j(i4, i);
                } else {
                    g92Var.s(i4);
                }
            } else if (z2) {
                g92Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (y0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = y0;
            g92Var.g(g92Var.b() - 1);
        }
        boolean z3 = g92Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f3 = f2 - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        p52Var.g1(i3, Math.round(f3) - q82Var.getPaddingTop());
    }

    @Override // wh5
    public final boolean w(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        if (!chatAttachAlertPhotoLayout.K0 || chatAttachAlertPhotoLayout.k1 || chatAttachAlertPhotoLayout.o1 == null || chatAttachAlertPhotoLayout.g1 <= 0 || chatAttachAlertPhotoLayout.q0 || chatAttachAlertPhotoLayout.s0 || chatAttachAlertPhotoLayout.f0) {
            return false;
        }
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        return (t42Var.Q || t42Var.K1 != chatAttachAlertPhotoLayout || t42Var.L1 != null || q82Var.getTranslationY() != 0.0f || q82Var.getFastScroll().n || q82Var.getFastScroll().p0 || PhotoViewer.s0().W0()) ? false : true;
    }

    @Override // mo8
    public final void x0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((rx1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c5, code lost:
    
        if (r1 == r3) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0348, code lost:
    
        throw dx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x034d, code lost:
    
        throw dx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x035b, code lost:
    
        throw dx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x03d2, code lost:
    
        throw dx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x03d7, code lost:
    
        throw dx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0402, code lost:
    
        throw dx4.a();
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
    public final we3 y(mq4 mq4Var) {
        int i;
        hu7 hu7Var;
        int d2;
        int d3;
        bje B = mq4Var.B();
        nb4 nb4Var = mq4Var.A().a;
        ex4 A = mq4Var.A();
        bje B2 = mq4Var.B();
        int i2 = g19.G(8)[A.b];
        jm0 jm0Var = (jm0) mq4Var.b;
        int i3 = jm0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (sw2.a(i2, i5, i6)) {
                    jm0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = B2.a << 2;
        int i9 = i8 + 17;
        int i10 = B2.d;
        jm0 jm0Var2 = new jm0(i9, i9);
        jm0Var2.e(0, 0, 9, 9);
        int i11 = i8 + 9;
        jm0Var2.e(i11, 0, 8, 9);
        jm0Var2.e(0, i11, 9, 8);
        int[] iArr = B2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    jm0Var2.e(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        byte b = 1;
        jm0Var2.e(6, 9, 1, i8);
        jm0Var2.e(9, 6, i8, 1);
        if (B2.a > 6) {
            int i18 = i8 + 6;
            jm0Var2.e(i18, 0, 3, 6);
            jm0Var2.e(0, i18, 6, 3);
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
                    if (!jm0Var2.b(i28, i25)) {
                        i22++;
                        i23 <<= 1;
                        if (jm0Var.b(i28, i25)) {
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
            throw dx4.a();
        }
        if (i10 != B.d) {
            lf8.d();
            return null;
        }
        lrf lrfVar = B.c[nb4Var.ordinal()];
        aje[] ajeVarArr = (aje[]) lrfVar.b;
        byte b4 = lrfVar.a;
        int i29 = 0;
        for (aje ajeVar : ajeVarArr) {
            i29 += ajeVar.a;
        }
        lrf[] lrfVarArr = new lrf[i29];
        int i30 = 0;
        for (aje ajeVar2 : ajeVarArr) {
            int i31 = 0;
            while (i31 < ajeVar2.a) {
                byte b5 = ajeVar2.b;
                lrfVarArr[i30] = new lrf(b5, new byte[b4 + b5]);
                i31++;
                i30++;
            }
        }
        int length2 = ((byte[]) lrfVarArr[0].b).length;
        int i32 = i29 - 1;
        while (i32 >= 0 && ((byte[]) lrfVarArr[i32].b).length != length2) {
            i32--;
        }
        int i33 = i32 + 1;
        int i34 = length2 - b4;
        int i35 = 0;
        for (int i36 = 0; i36 < i34; i36++) {
            int i37 = 0;
            while (i37 < i30) {
                ((byte[]) lrfVarArr[i37].b)[i36] = bArr[i35];
                i37++;
                i35++;
            }
        }
        int i38 = i33;
        while (i38 < i30) {
            ((byte[]) lrfVarArr[i38].b)[i34] = bArr[i35];
            i38++;
            i35++;
        }
        int length3 = ((byte[]) lrfVarArr[0].b).length;
        while (i34 < length3) {
            int i39 = i35;
            int i40 = 0;
            while (i40 < i30) {
                ((byte[]) lrfVarArr[i40].b)[i40 < i33 ? i34 : i34 + 1] = bArr[i39];
                i40++;
                i39++;
            }
            i34++;
            i35 = i39;
        }
        int i41 = 0;
        for (int i42 = 0; i42 < i29; i42++) {
            i41 += lrfVarArr[i42].a;
        }
        byte[] bArr2 = new byte[i41];
        byte b6 = B.a;
        if (b6 != b3) {
            nb4 nb4Var2 = nb4.b;
            if (b6 != 2) {
                if (b6 == 3) {
                }
            }
            i = 0;
        } else {
            int ordinal = nb4Var.ordinal();
            if (ordinal == 0) {
                i = 3;
            }
        }
        int i43 = 0;
        int i44 = 0;
        for (int i45 = 0; i45 < i29; i45++) {
            lrf lrfVar2 = lrfVarArr[i45];
            byte[] bArr3 = (byte[]) lrfVar2.b;
            byte b7 = lrfVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i46 = 0; i46 < length4; i46++) {
                iArr2[i46] = bArr3[i46] & 255;
            }
            int length5 = bArr3.length - b7;
            try {
                int b8 = ((zl8) this.b).b(iArr2, length5);
                if ((b8 << 1) > length5 - i) {
                    cl2 cl2Var = cl2.c;
                    if (om9.a) {
                        throw new cl2();
                    }
                    throw cl2.c;
                }
                if (b8 > 0) {
                    for (int i47 = 0; i47 < b7; i47++) {
                        bArr3[i47] = (byte) iArr2[i47];
                    }
                }
                i43 += b8;
                System.arraycopy(bArr3, 0, bArr2, i44, b7);
                i44 += b7;
            } catch (vp9 unused) {
                cl2 cl2Var2 = cl2.c;
                if (om9.a) {
                    throw new cl2();
                }
                throw cl2.c;
            }
        }
        km0 km0Var = new km0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        jn1 jn1Var = null;
        int i48 = -1;
        int i49 = -1;
        while (true) {
            try {
                int a = km0Var.a();
                hu7 hu7Var2 = hu7.c;
                nb4 nb4Var3 = nb4Var;
                if (a < 4 || (d3 = km0Var.d(4)) == 0) {
                    hu7Var = hu7Var2;
                } else if (d3 == 1) {
                    hu7Var = hu7.d;
                } else if (d3 == 2) {
                    hu7Var = hu7.e;
                } else if (d3 == 3) {
                    hu7Var = hu7.f;
                } else if (d3 == 4) {
                    hu7Var = hu7.h;
                } else if (d3 == 5) {
                    hu7Var = hu7.s;
                } else if (d3 == 7) {
                    hu7Var = hu7.n;
                } else if (d3 == 8) {
                    hu7Var = hu7.r;
                } else if (d3 == 9) {
                    hu7Var = hu7.w;
                } else {
                    if (d3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    hu7Var = hu7.x;
                }
                int ordinal2 = hu7Var.ordinal();
                int i50 = i43;
                if (ordinal2 != 0) {
                    if (ordinal2 == 3) {
                        if (i48 != -1 || km0Var.a() < 16) {
                            break;
                        }
                        i48 = km0Var.d(8);
                        if ((i48 >>> 4) > (i48 & 15)) {
                            throw dx4.a();
                        }
                        i49 = km0Var.d(8);
                    } else if (ordinal2 == 5) {
                        int d4 = km0Var.d(8);
                        if ((d4 & 128) != 0) {
                            if ((d4 & e38.V2) != 128) {
                                if ((d4 & e38.A3) != 192) {
                                    throw dx4.a();
                                }
                                d2 = ((d4 & 31) << 16) | km0Var.d(16);
                                if (d2 < 16384 || d2 > 999999) {
                                    break;
                                }
                            } else {
                                d2 = ((d4 & 63) << 8) | km0Var.d(8);
                                if (d2 < 128) {
                                    throw dx4.a();
                                }
                            }
                        } else {
                            d2 = d4 & e38.K1;
                        }
                        HashMap hashMap = jn1.d;
                        if (d2 < 0 || d2 >= 900) {
                            break;
                        }
                        jn1 jn1Var2 = (jn1) jn1.d.get(Integer.valueOf(d2));
                        if (jn1Var2 != null) {
                            if (!(jn1Var2.b != null || Charset.isSupported(jn1Var2.name()))) {
                                jn1Var = null;
                                if (jn1Var == null) {
                                    throw dx4.a();
                                }
                            }
                        }
                        jn1Var = jn1Var2;
                        if (jn1Var == null) {
                        }
                    } else if (ordinal2 == 7) {
                        if (z2 || z3) {
                            break;
                        }
                        z2 = true;
                        z4 = true;
                    } else if (ordinal2 == 8) {
                        if (z2 || z3) {
                            break;
                        }
                        int d5 = km0Var.d(8);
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
                        z2 = true;
                        z5 = true;
                    } else if (ordinal2 != 9) {
                        int d6 = km0Var.d(hu7Var.a(B));
                        int ordinal3 = hu7Var.ordinal();
                        if (ordinal3 == 1) {
                            q28.e(km0Var, sb, d6);
                        } else if (ordinal3 == 2) {
                            q28.a(km0Var, sb, d6, z2);
                        } else if (ordinal3 == 4) {
                            q28.b(km0Var, sb, d6, jn1Var, arrayList);
                        } else {
                            if (ordinal3 != 6) {
                                throw dx4.a();
                            }
                            q28.d(km0Var, sb, d6);
                        }
                        z3 = true;
                    } else {
                        if (km0Var.d(4) != 1) {
                            throw dx4.a();
                        }
                        q28.c(km0Var, sb, km0Var.d(hu7Var.a(B)));
                        z3 = true;
                    }
                }
                if (hu7Var == hu7Var2) {
                    we3 we3Var = new we3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, nb4Var3.toString(), i48, i49, jn1Var != null ? z4 ? 4 : z5 ? 6 : 2 : z4 ? 3 : z5 ? 5 : 1);
                    we3Var.d = Integer.valueOf(i50);
                    return we3Var;
                }
                nb4Var = nb4Var3;
                i43 = i50;
            } catch (IllegalArgumentException unused2) {
                throw dx4.a();
            }
        }
    }

    @Override // wh5
    public final void z() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        chatAttachAlertPhotoLayout.c1 = (t42Var.m() || t42Var.o()) ? 4 : 3;
        vn9 fastScroll = q82Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.g0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new v5((Object) this, (Object) fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.h0();
        int childCount = q82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = q82Var.getChildAt(i);
            if (childAt instanceof uo8) {
                childAt.setClipToOutline(false);
            }
        }
        q82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // t83
    public final void A0() {
    }

    @Override // xca
    public final void f() {
    }

    @Override // uga
    public final void x() {
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
    }

    @Override // t83
    public final void Y(boolean z) {
    }

    @Override // xca
    public final void a(float f2) {
    }

    @Override // mo8
    public final void h(ArrayList arrayList) {
    }

    @Override // aw1
    public final void n(int i) {
    }

    @Override // t83
    public final void v0(boolean z) {
    }

    @Override // aw1
    public final void l(boolean z, boolean z2) {
    }

    public /* synthetic */ g4a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public g4a(gp2 gp2Var) {
        this.a = (byte) 25;
        Charset charset = d46.a;
        this.b = gp2Var;
        gp2Var.a = this;
    }

    public /* synthetic */ g4a(byte b, boolean z) {
        this.a = b;
    }

    public g4a(LaunchActivity launchActivity, Executor executor, v0g v0gVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            po6.j("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            cz4 t = launchActivity.t();
            em0 em0Var = (em0) new qs8(launchActivity).V0(em0.class);
            this.b = t;
            em0Var.b = executor;
            em0Var.c = v0gVar;
            return;
        }
        po6.j("Executor must not be null.");
        throw null;
    }
}
