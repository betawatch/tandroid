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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h3a implements bl, mf7, gy0, vfa, i68, i2b, ds7, we7, yba, zv1, mn8, jl1, uh5, zf4, oca, s83, qn6 {
    public static h3a c;
    public static final i3a d = new i3a(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile h3a f;
    public final /* synthetic */ byte a;
    public Object b;

    public h3a(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new CopyOnWriteArrayList();
                break;
            case 12:
                this.b = new LongSparseArray();
                break;
            case 28:
                this.b = new zk8(d45.l, (byte) 12);
                break;
            default:
                this.b = new ea7[il.values().length];
                break;
        }
    }

    public static synchronized h3a C() {
        h3a h3aVar;
        synchronized (h3a.class) {
            h3aVar = c;
            if (h3aVar == null) {
                h3aVar = new h3a((byte) 0, false);
                c = h3aVar;
            }
        }
        return h3aVar;
    }

    public static h3a M(Context context) {
        h3a h3aVar;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                h3a h3aVar2 = new h3a((byte) 1, false);
                ts4 ts4Var = new ts4((byte) 11);
                ts4Var.b = applicationContext;
                ts4Var.c = applicationContext.getContentResolver();
                h3aVar2.b = ts4Var;
                f = h3aVar2;
            }
            h3aVar = f;
        }
        return h3aVar;
    }

    @Override // uh5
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

    @Override // jl1
    public final View B0() {
        return (ate) this.b;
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

    @Override // uh5
    public final int E(Object obj) {
        if (!(obj instanceof n25)) {
            int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
            return indexOf >= 0 ? indexOf : TLObject.FLAG_31;
        }
        k25 k25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
        if (k25Var == null) {
            return TLObject.FLAG_31;
        }
        n25 n25Var = (n25) obj;
        n25[] n25VarArr = k25Var.e;
        for (int i = 0; i < n25VarArr.length; i++) {
            n25 n25Var2 = n25VarArr[i];
            if (n25Var2 == n25Var || n25Var2.d(n25Var)) {
                return ChatAttachAlertPhotoLayout.U1.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // mf7
    public final boolean E0(te7 te7Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (te7Var != e9Var.c) {
                    xe7 xe7Var = ((vwb) te7Var).A;
                    mf7 mf7Var = e9Var.e;
                    if (mf7Var != null) {
                        return mf7Var.E0(te7Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((ar) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(q28.s1, te7Var);
                return true;
        }
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    @Override // uh5
    public final void G(xh5 xh5Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        o42 o42Var = chatAttachAlertPhotoLayout.f1;
        f92 f92Var = chatAttachAlertPhotoLayout.V;
        f92Var.b();
        boolean z = f92Var.e;
        boolean z2 = false;
        int M = (z && chatAttachAlertPhotoLayout.j1) ? an.M(56.0f) : 0;
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, f92Var.s - f92Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        xh5Var.j = z2;
        xh5Var.k = z3;
        xh5Var.l = max;
        xh5Var.m = M;
        xh5Var.n = paddingBottom;
        int i = xh5Var.a;
        while (i <= xh5Var.b) {
            o42Var.b(chatAttachAlertPhotoLayout.g1, an.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
            int i2 = o42Var.c;
            int i3 = o42Var.b;
            int i4 = o42Var.d;
            int i5 = o42Var.a;
            int i6 = i;
            xh5Var.p(i6, i2, i2, i3, i4, wr1.i(i5, 1, i3, i2 * i5), chatAttachAlertPhotoLayout.y0(i, i2, chatAttachAlertPhotoLayout.h1));
            i = i6 + 1;
        }
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // uh5
    public final float I() {
        int topScrollOffset;
        topScrollOffset = ((ChatAttachAlertPhotoLayout) this.b).getTopScrollOffset();
        return topScrollOffset + r1.d1.c.m;
    }

    @Override // oca
    public final boolean J(int i) {
        return true;
    }

    @Override // uh5
    public final int K() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    @Override // uh5
    public final void N(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        f92 f92Var = chatAttachAlertPhotoLayout.V;
        p82 p82Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = wp7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = p82Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = p82Var.getChildAt(i3);
            if ((childAt instanceof un8) && (childAt.getTag() instanceof Integer)) {
                f92Var.L((un8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (f92Var.b() > 30 && s42Var.V0) {
            chatAttachAlertPhotoLayout.g0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.m0();
        s42Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.i0();
        p82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // s83
    public final void O() {
        ((d83) this.b).d.invalidate();
    }

    @Override // zf4
    public final void P(int i, float f2, float f3, ag4 ag4Var) {
        ((mc2) this.b).r0(f2);
    }

    public final boolean Q(fb7 fb7Var) {
        ts4 ts4Var = (ts4) this.b;
        ib7 ib7Var = fb7Var.a;
        ts4Var.getClass();
        int i = ib7Var.c;
        String str = ib7Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) ts4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || ts4Var.W(ib7Var, "android.permission.STATUS_BAR_SERVICE") || ts4Var.W(ib7Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) ts4Var.c, "enabled_notification_listeners");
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
            flf.b("MediaSessionManager", "Package " + str + " doesn't exist");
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

    public final void T(int i, Object obj, cba cbaVar) {
        fp2 fp2Var = (fp2) this.b;
        fp2Var.A(i, 3);
        cbaVar.g((p3) obj, fp2Var.a);
        fp2Var.A(i, 4);
    }

    @Override // i68
    public final void U0(Object obj) {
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
            xw7 xw7Var = em0Var2.s;
            if (xw7Var == null) {
                xw7Var = new xw7();
                em0Var2.s = xw7Var;
            }
            em0.f(xw7Var, Boolean.FALSE);
        }
    }

    @Override // qn6
    public final void b() {
        eb3 eb3Var = (eb3) this.b;
        eb3Var.F.b();
        IOException iOException = eb3Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // i2b
    public final float b0() {
        return w50.d(9.66f, wi0.h(((w91) this.b).T), 0);
    }

    @Override // uh5
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // yba, one
    public final void d(int i, boolean z) {
        qj1 qj1Var = ((oj1) this.b).f;
        qj1Var.H = i;
        qj1Var.d(true);
    }

    @Override // jl1
    public final void d0(boolean z) {
        ((ate) this.b).setEditPillHidden(z);
    }

    @Override // mf7
    public final void e(te7 te7Var, boolean z) {
        switch (this.a) {
            case 3:
                if (te7Var instanceof vwb) {
                    ((vwb) te7Var).z.k().c(false);
                }
                mf7 mf7Var = ((e9) this.b).e;
                if (mf7Var != null) {
                    mf7Var.e(te7Var, z);
                    break;
                }
                break;
            default:
                ((ar) this.b).g(te7Var);
                break;
        }
    }

    @Override // zf4
    public final void e0(float f2, int i) {
        mc2 mc2Var = (mc2) this.b;
        mc2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !mc2Var.S) {
            mc2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                mc2Var.I.setFocusableInTouchMode(false);
            }
        }
        q28.e().k(q28.m1, 512);
    }

    @Override // i2b
    public final int f0() {
        return ((w91) this.b).U;
    }

    @Override // uh5
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        qo9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override // vfa
    public final int g0() {
        return 0;
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        y40 y40Var = (y40) this.b;
        return oo6.a0("AccDescrPlayerDuration", null, 2131754801, oo6.G(y40Var.v2 / 60, "Minutes", new Object[0]) + ' ' + oo6.G(y40Var.v2 % 60, "Seconds", new Object[0]), oo6.G(y40Var.w2 / 60, "Minutes", new Object[0]) + ' ' + oo6.G(y40Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override // jl1
    public final void h0(RectF rectF) {
        ((ate) this.b).l(rectF);
    }

    @Override // uh5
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
        k25 k25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
        if (k25Var == null) {
            return null;
        }
        n25[] n25VarArr = k25Var.e;
        if (i2 < n25VarArr.length) {
            return n25VarArr[i2];
        }
        return null;
    }

    @Override // we7
    public final void j(te7 te7Var, xe7 xe7Var) {
        ((dg1) this.b).f.removeCallbacksAndMessages(te7Var);
    }

    @Override // oca
    public final void k(int i) {
        an.h3(new wc2(this, (byte) 7));
    }

    @Override // zv1
    public final void m(String str) {
        ((qx1) ((wp0) this.b).c).Da(str, false);
    }

    @Override // vfa
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f2);
        }
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var == null || !hh7Var.U3()) {
            return;
        }
        ((y40) this.b).S0(hh7Var, false);
    }

    @Override // yba
    public final boolean o1(int i, View view) {
        return false;
    }

    @Override // ds7
    public final void p(boolean z) {
        ww5 ww5Var;
        ww5 ww5Var2;
        ww5 ww5Var3;
        ww5 ww5Var4;
        hb1 hb1Var = (hb1) this.b;
        hb1Var.finishFragment();
        ww5Var = ((e) hb1Var).parentLayout;
        if (ww5Var != null) {
            ww5Var2 = ((e) hb1Var).parentLayout;
            if (ww5Var2.getFragmentStack().size() >= 2) {
                ww5Var3 = ((e) hb1Var).parentLayout;
                List fragmentStack = ww5Var3.getFragmentStack();
                ww5Var4 = ((e) hb1Var).parentLayout;
                e eVar = (e) fragmentStack.get(ww5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof qx1) {
                    ((qx1) eVar).q6(hb1Var.T, hb1Var.U + 86400, z);
                    return;
                }
                return;
            }
        }
        qx1 qx1Var = hb1Var.R;
        if (qx1Var != null) {
            qx1Var.q6(hb1Var.T, hb1Var.U + 86400, z);
        }
    }

    @Override // uh5
    public final void q() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // i2b
    public final void r(boolean z) {
        bp0 bp0Var = ((w91) this.b).X;
        if (bp0Var == null || bp0Var.f == z) {
            return;
        }
        bp0Var.a(z, true);
    }

    @Override // uh5
    public final void s() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // we7
    public final void t(te7 te7Var, xe7 xe7Var) {
        dg1 dg1Var = (dg1) this.b;
        Handler handler = dg1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = dg1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (te7Var == ((cg1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new bg1(this, i2 < arrayList.size() ? (cg1) arrayList.get(i2) : null, xe7Var, te7Var), te7Var, SystemClock.uptimeMillis() + 200);
    }

    public final void u(am0 am0Var, zl0 zl0Var) {
        bz4 bz4Var = (bz4) this.b;
        if (bz4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (bz4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        bz4 bz4Var2 = (bz4) this.b;
        tl0 tl0Var = (tl0) bz4Var2.D("androidx.biometric.BiometricFragment");
        if (tl0Var == null) {
            tl0Var = new tl0();
            cg0 cg0Var = new cg0(bz4Var2);
            cg0Var.f(0, tl0Var, "androidx.biometric.BiometricFragment");
            cg0Var.e(true, true);
            bz4Var2.A(true);
            bz4Var2.E();
        }
        ay4 k = tl0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        tl0Var.p0.d = am0Var;
        int a = nyf.a(am0Var, zl0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && zl0Var == null) {
            tl0Var.p0.e = ong.a();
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
        if (tl0Var.R() && new xl0(new wl0(k, (byte) 0)).a(q28.d4) != 0) {
            tl0Var.p0.l = true;
            tl0Var.T();
        } else if (tl0Var.p0.n) {
            tl0Var.o0.postDelayed(new sl0(tl0Var), 600L);
        } else {
            tl0Var.Y();
        }
    }

    @Override // uh5
    public final void v(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        f92 f92Var = chatAttachAlertPhotoLayout.V;
        f92Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = f92Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        f92Var.b();
        boolean z2 = f92Var.f;
        o42 o42Var = chatAttachAlertPhotoLayout.b1;
        o42Var.b(chatAttachAlertPhotoLayout.g1, an.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
        chatAttachAlertPhotoLayout.Z0 = o42Var.c;
        o52 o52Var = chatAttachAlertPhotoLayout.U;
        o52Var.x1(i);
        int i5 = o42Var.d;
        int i6 = o42Var.e;
        p82 p82Var = chatAttachAlertPhotoLayout.T;
        if (p82Var.getPaddingLeft() != i5 || p82Var.getPaddingRight() != i6) {
            p82Var.setPadding(i5, p82Var.getPaddingTop(), i6, p82Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    f92Var.j(i4, i);
                } else {
                    f92Var.s(i4);
                }
            } else if (z2) {
                f92Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (y0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = y0;
            f92Var.g(f92Var.b() - 1);
        }
        boolean z3 = f92Var.e;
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
        o52Var.g1(i3, Math.round(f3) - p82Var.getPaddingTop());
    }

    @Override // uh5
    public final boolean w(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        p82 p82Var = chatAttachAlertPhotoLayout.T;
        if (!chatAttachAlertPhotoLayout.K0 || chatAttachAlertPhotoLayout.k1 || chatAttachAlertPhotoLayout.o1 == null || chatAttachAlertPhotoLayout.g1 <= 0 || chatAttachAlertPhotoLayout.q0 || chatAttachAlertPhotoLayout.s0 || chatAttachAlertPhotoLayout.f0) {
            return false;
        }
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        return (s42Var.Q || s42Var.K1 != chatAttachAlertPhotoLayout || s42Var.L1 != null || p82Var.getTranslationY() != 0.0f || p82Var.getFastScroll().n || p82Var.getFastScroll().p0 || PhotoViewer.s0().W0()) ? false : true;
    }

    @Override // mn8
    public final void w0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((qx1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c5, code lost:
    
        if (r1 == r3) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0348, code lost:
    
        throw cx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x034d, code lost:
    
        throw cx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x035b, code lost:
    
        throw cx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x03d2, code lost:
    
        throw cx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x03d7, code lost:
    
        throw cx4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0402, code lost:
    
        throw cx4.a();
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
    public final ve3 y(lq4 lq4Var) {
        int i;
        tt7 tt7Var;
        int f2;
        int f3;
        mhe B = lq4Var.B();
        mb4 mb4Var = lq4Var.A().a;
        dx4 A = lq4Var.A();
        mhe B2 = lq4Var.B();
        int i2 = g09.G(8)[A.b];
        jm0 jm0Var = (jm0) lq4Var.b;
        int i3 = jm0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (rw2.a(i2, i5, i6)) {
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
            throw cx4.a();
        }
        if (i10 != B.d) {
            le8.d();
            return null;
        }
        wpf wpfVar = B.c[mb4Var.ordinal()];
        lhe[] lheVarArr = (lhe[]) wpfVar.b;
        byte b4 = wpfVar.a;
        int i29 = 0;
        for (lhe lheVar : lheVarArr) {
            i29 += lheVar.a;
        }
        wpf[] wpfVarArr = new wpf[i29];
        int i30 = 0;
        for (lhe lheVar2 : lheVarArr) {
            int i31 = 0;
            while (i31 < lheVar2.a) {
                byte b5 = lheVar2.b;
                wpfVarArr[i30] = new wpf(b5, new byte[b4 + b5]);
                i31++;
                i30++;
            }
        }
        int length2 = ((byte[]) wpfVarArr[0].b).length;
        int i32 = i29 - 1;
        while (i32 >= 0 && ((byte[]) wpfVarArr[i32].b).length != length2) {
            i32--;
        }
        int i33 = i32 + 1;
        int i34 = length2 - b4;
        int i35 = 0;
        for (int i36 = 0; i36 < i34; i36++) {
            int i37 = 0;
            while (i37 < i30) {
                ((byte[]) wpfVarArr[i37].b)[i36] = bArr[i35];
                i37++;
                i35++;
            }
        }
        int i38 = i33;
        while (i38 < i30) {
            ((byte[]) wpfVarArr[i38].b)[i34] = bArr[i35];
            i38++;
            i35++;
        }
        int length3 = ((byte[]) wpfVarArr[0].b).length;
        while (i34 < length3) {
            int i39 = i35;
            int i40 = 0;
            while (i40 < i30) {
                ((byte[]) wpfVarArr[i40].b)[i40 < i33 ? i34 : i34 + 1] = bArr[i39];
                i40++;
                i39++;
            }
            i34++;
            i35 = i39;
        }
        int i41 = 0;
        for (int i42 = 0; i42 < i29; i42++) {
            i41 += wpfVarArr[i42].a;
        }
        byte[] bArr2 = new byte[i41];
        byte b6 = B.a;
        if (b6 != b3) {
            mb4 mb4Var2 = mb4.b;
            if (b6 != 2) {
                if (b6 == 3) {
                }
            }
            i = 0;
        } else {
            int ordinal = mb4Var.ordinal();
            if (ordinal == 0) {
                i = 3;
            }
        }
        int i43 = 0;
        int i44 = 0;
        for (int i45 = 0; i45 < i29; i45++) {
            wpf wpfVar2 = wpfVarArr[i45];
            byte[] bArr3 = (byte[]) wpfVar2.b;
            byte b7 = wpfVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i46 = 0; i46 < length4; i46++) {
                iArr2[i46] = bArr3[i46] & 255;
            }
            int length5 = bArr3.length - b7;
            try {
                int b8 = ((zk8) this.b).b(iArr2, length5);
                if ((b8 << 1) > length5 - i) {
                    bl2 bl2Var = bl2.c;
                    if (pl9.a) {
                        throw new bl2();
                    }
                    throw bl2.c;
                }
                if (b8 > 0) {
                    for (int i47 = 0; i47 < b7; i47++) {
                        bArr3[i47] = (byte) iArr2[i47];
                    }
                }
                i43 += b8;
                System.arraycopy(bArr3, 0, bArr2, i44, b7);
                i44 += b7;
            } catch (wo9 unused) {
                bl2 bl2Var2 = bl2.c;
                if (pl9.a) {
                    throw new bl2();
                }
                throw bl2.c;
            }
        }
        km0 km0Var = new km0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        in1 in1Var = null;
        int i48 = -1;
        int i49 = -1;
        while (true) {
            try {
                int d2 = km0Var.d();
                tt7 tt7Var2 = tt7.c;
                mb4 mb4Var3 = mb4Var;
                if (d2 < 4 || (f3 = km0Var.f(4)) == 0) {
                    tt7Var = tt7Var2;
                } else if (f3 == 1) {
                    tt7Var = tt7.d;
                } else if (f3 == 2) {
                    tt7Var = tt7.e;
                } else if (f3 == 3) {
                    tt7Var = tt7.f;
                } else if (f3 == 4) {
                    tt7Var = tt7.h;
                } else if (f3 == 5) {
                    tt7Var = tt7.s;
                } else if (f3 == 7) {
                    tt7Var = tt7.n;
                } else if (f3 == 8) {
                    tt7Var = tt7.r;
                } else if (f3 == 9) {
                    tt7Var = tt7.w;
                } else {
                    if (f3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    tt7Var = tt7.x;
                }
                int ordinal2 = tt7Var.ordinal();
                int i50 = i43;
                if (ordinal2 != 0) {
                    if (ordinal2 == 3) {
                        if (i48 != -1 || km0Var.d() < 16) {
                            break;
                        }
                        i48 = km0Var.f(8);
                        if ((i48 >>> 4) > (i48 & 15)) {
                            throw cx4.a();
                        }
                        i49 = km0Var.f(8);
                    } else if (ordinal2 == 5) {
                        int f4 = km0Var.f(8);
                        if ((f4 & 128) != 0) {
                            if ((f4 & q28.V2) != 128) {
                                if ((f4 & q28.A3) != 192) {
                                    throw cx4.a();
                                }
                                f2 = ((f4 & 31) << 16) | km0Var.f(16);
                                if (f2 < 16384 || f2 > 999999) {
                                    break;
                                }
                            } else {
                                f2 = ((f4 & 63) << 8) | km0Var.f(8);
                                if (f2 < 128) {
                                    throw cx4.a();
                                }
                            }
                        } else {
                            f2 = f4 & q28.K1;
                        }
                        HashMap hashMap = in1.d;
                        if (f2 < 0 || f2 >= 900) {
                            break;
                        }
                        in1 in1Var2 = (in1) in1.d.get(Integer.valueOf(f2));
                        if (in1Var2 != null) {
                            if (!(in1Var2.b != null || Charset.isSupported(in1Var2.name()))) {
                                in1Var = null;
                                if (in1Var == null) {
                                    throw cx4.a();
                                }
                            }
                        }
                        in1Var = in1Var2;
                        if (in1Var == null) {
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
                        int f5 = km0Var.f(8);
                        if (f5 < 100) {
                            sb.append((char) ((f5 / 10) + 48));
                            sb.append((char) ((f5 % 10) + 48));
                        } else {
                            int i51 = f5 - 100;
                            if ((i51 < 65 || i51 > 90) && (i51 < 97 || i51 > 122)) {
                                break;
                            }
                            sb.append((char) i51);
                        }
                        z2 = true;
                        z5 = true;
                    } else if (ordinal2 != 9) {
                        int f6 = km0Var.f(tt7Var.a(B));
                        int ordinal3 = tt7Var.ordinal();
                        if (ordinal3 == 1) {
                            rd8.e(km0Var, sb, f6);
                        } else if (ordinal3 == 2) {
                            rd8.a(km0Var, sb, f6, z2);
                        } else if (ordinal3 == 4) {
                            rd8.b(km0Var, sb, f6, in1Var, arrayList);
                        } else {
                            if (ordinal3 != 6) {
                                throw cx4.a();
                            }
                            rd8.d(km0Var, sb, f6);
                        }
                        z3 = true;
                    } else {
                        if (km0Var.f(4) != 1) {
                            throw cx4.a();
                        }
                        rd8.c(km0Var, sb, km0Var.f(tt7Var.a(B)));
                        z3 = true;
                    }
                }
                if (tt7Var == tt7Var2) {
                    ve3 ve3Var = new ve3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, mb4Var3.toString(), i48, i49, in1Var != null ? z4 ? 4 : z5 ? 6 : 2 : z4 ? 3 : z5 ? 5 : 1);
                    ve3Var.d = Integer.valueOf(i50);
                    return ve3Var;
                }
                mb4Var = mb4Var3;
                i43 = i50;
            } catch (IllegalArgumentException unused2) {
                throw cx4.a();
            }
        }
    }

    @Override // uh5
    public final void z() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        p82 p82Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        chatAttachAlertPhotoLayout.c1 = (s42Var.m() || s42Var.o()) ? 4 : 3;
        wm9 fastScroll = p82Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.g0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new v5((Object) this, (Object) fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.h0();
        int childCount = p82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = p82Var.getChildAt(i);
            if (childAt instanceof un8) {
                childAt.setClipToOutline(false);
            }
        }
        p82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // s83
    public final void A0() {
    }

    @Override // yba
    public final void f() {
    }

    @Override // vfa
    public final void x() {
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
    }

    @Override // s83
    public final void Y(boolean z) {
    }

    @Override // yba, one
    public final void a(float f2) {
    }

    @Override // mn8
    public final void h(ArrayList arrayList) {
    }

    @Override // zv1
    public final void n(int i) {
    }

    @Override // s83
    public final void v0(boolean z) {
    }

    @Override // zv1
    public final void l(boolean z, boolean z2) {
    }

    public /* synthetic */ h3a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public h3a(fp2 fp2Var) {
        this.a = (byte) 25;
        Charset charset = b46.a;
        this.b = fp2Var;
        fp2Var.a = this;
    }

    public /* synthetic */ h3a(byte b, boolean z) {
        this.a = b;
    }

    public h3a(LaunchActivity launchActivity, Executor executor, kzf kzfVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            no6.j("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            bz4 t = launchActivity.t();
            em0 em0Var = (em0) new qr8(launchActivity).U0(em0.class);
            this.b = t;
            em0Var.b = executor;
            em0Var.c = kzfVar;
            return;
        }
        no6.j("Executor must not be null.");
        throw null;
    }
}
