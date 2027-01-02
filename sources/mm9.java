// default package

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mm9 implements qk, y37, wv0, yt7, uu9, gb1, ky9, n81, ccb, gb2, yu3, c99, s84, n59, qo2, l13, g33, r50 {
    public static mm9 c;
    public static final nm9 d = new nm9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile mm9 f;
    public final /* synthetic */ byte a;
    public Object b;

    public mm9(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        dt5[] dt5VarArr = new dt5[(iArr.length / 2) + 1];
        this.b = dt5VarArr;
        dt5 dt5Var = new dt5(i, i2);
        int i3 = 0;
        dt5VarArr[0] = dt5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((dt5[]) this.b)[i4] = new dt5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public static synchronized mm9 E1() {
        mm9 mm9Var;
        synchronized (mm9.class) {
            mm9Var = c;
            if (mm9Var == null) {
                mm9Var = new mm9((byte) 0, false);
                c = mm9Var;
            }
        }
        return mm9Var;
    }

    public static mm9 G1(Context context) {
        mm9 mm9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                boolean z = false;
                mm9 mm9Var2 = new mm9((byte) 1, z);
                nf3 nf3Var = new nf3((byte) 22, z);
                nf3Var.b = applicationContext;
                nf3Var.c = applicationContext.getContentResolver();
                mm9Var2.b = nf3Var;
                f = mm9Var2;
            }
            mm9Var = f;
        }
        return mm9Var;
    }

    public static mm9 I1(int i) {
        Point point = pm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new mm9(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new mm9(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new mm9(i2, i3, new int[0]) : new mm9(i3, i2, new int[0]);
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // l13
    public final void B(Object obj) {
        c03 c03Var = (c03) obj;
        c03Var.getClass();
        rb1 rb1Var = (rb1) this.b;
        if (rb1Var.r() instanceof qp7) {
            rb1Var.resumeWith(new te9(c03Var));
        }
    }

    public final int B1(boolean z) {
        f12 f12Var = (f12) this.b;
        int i = f12Var.o() ? f12Var.F3 : f12Var.E3;
        if (i <= 0) {
            i = rd7.f1().getInt(f12Var.o() ? "kbd_height_land3" : "kbd_height", pm.M(200.0f));
        }
        int i2 = i + f12Var.W.e;
        if (z) {
            i2 += pm.M(200.0f);
        }
        int i3 = f12Var.k0;
        if (i3 <= 0) {
            return i2;
        }
        zu3 j0 = f12Var.j0();
        return Math.max(pm.M(100.0f), Math.min(i2, ((i3 - f12Var.W.c) - f12Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // yt7
    public final void D1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        sk0 sk0Var = (sk0) this.b;
        if (charSequence != null) {
            if (sk0Var.S()) {
                sk0Var.X(charSequence);
            }
            cl0 cl0Var = sk0Var.p0;
            sk7 sk7Var = cl0Var.q;
            if (sk7Var == null) {
                sk7Var = new sk7();
                cl0Var.q = sk7Var;
            }
            cl0.f(sk7Var, null);
        }
    }

    @Override // wv0
    public final String F(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // ky9
    public final int G0() {
        return 0;
    }

    @Override // wv0
    public final boolean H() {
        return false;
    }

    public final boolean H1(zz6 zz6Var) {
        nf3 nf3Var = (nf3) this.b;
        c07 c07Var = zz6Var.a;
        nf3Var.getClass();
        int i = c07Var.c;
        String str = c07Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) nf3Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || nf3Var.U(c07Var, "android.permission.STATUS_BAR_SERVICE") || nf3Var.U(c07Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) nf3Var.c, "enabled_notification_listeners");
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
            dog.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    @Override // gb1
    public final void J(String str) {
        sw0 sw0Var = (sw0) this.b;
        try {
            sw0Var.T = System.currentTimeMillis();
            sw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            xc4.g(e2, true);
        }
    }

    @Override // r50
    public final void J0() {
        ((FfmpegAudioRenderer) this.b).e0 = true;
    }

    public final void J1(e09 e09Var, Thread thread, Throwable th) {
        fy2 fy2Var = (fy2) this.b;
        synchronized (fy2Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            arh.a();
            try {
                try {
                    ckf.a(((pz2) fy2Var.e.b).b(new dy2(fy2Var, System.currentTimeMillis(), th, thread, e09Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override // s84
    public final void K(int i, float f2, float f3, t84 t84Var) {
        ((m82) this.b).r0(f2);
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // n81
    public final void M0() {
        b81 b81Var = (b81) this.b;
        f81 f81Var = b81Var.h0;
        if (f81Var == null || f81Var.j.size() <= 0) {
            return;
        }
        b81Var.h0.d();
        m71 m71Var = b81Var.Q;
        if (m71Var != null) {
            m71Var.f(false);
            b81Var.Q.e();
        }
    }

    @Override // qo2
    public final void O(long j) {
        ((vn2) this.b).presentFragment(ku1.ra(j));
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // r50
    public final void P0(hjh hjhVar) {
        xy6 xy6Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new i50(xy6Var, hjhVar, (byte) 0));
        }
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // ccb
    public final List Q(long j) {
        return j >= 0 ? (List) this.b : Collections.EMPTY_LIST;
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        nd2 nd2Var = (nd2) this.b;
        nd2Var.a.Hb(null, nd2Var.e, nd2Var.b, view, 0.0f, 0.0f, a69Var, false, z, z2, false);
        pm.h3(new w82(this, (byte) 4));
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // wv0
    public final void S() {
        k kVar = (k) this.b;
        l lVar = kVar.P;
        wx wxVar = lVar.O;
        if (wxVar == null) {
            if (lVar.y0[0] == kVar) {
                lVar.D();
            }
        } else {
            if (wxVar.h) {
                return;
            }
            wxVar.h = true;
            wxVar.release();
            wxVar.O.p();
        }
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // ccb
    public final int T() {
        return 1;
    }

    @Override // c99
    public final void V0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).c0 && (view instanceof qa8)) {
            qa8 qa8Var = (qa8) view;
            qa8Var.y.d(qa8Var);
        }
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // qo2
    public final void X() {
        vn2 vn2Var = (vn2) this.b;
        wn0 wn0Var = vn2Var.a;
        ro2 ro2Var = vn2Var.w;
        wn0Var.a(ro2Var.n && ro2Var.l == 0, true);
        vn2Var.d.j3.O(true);
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // ccb
    public final int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // y37
    public final void b(f37 f37Var, boolean z) {
        switch (this.a) {
            case 3:
                if (f37Var instanceof ubb) {
                    ((ubb) f37Var).z.k().c(false);
                }
                y37 y37Var = ((e9) this.b).e;
                if (y37Var != null) {
                    y37Var.b(f37Var, z);
                    break;
                }
                break;
            default:
                ((pq) this.b).g(f37Var);
                break;
        }
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    @Override // gb2
    public final boolean c() {
        return false;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // c99
    public final boolean c1(int i) {
        vp6 N = ((ChatAttachAlertPhotoLayout) this.b).V.N(i);
        return N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C));
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // n81
    public final void clear() {
        ((b81) this.b).p0();
    }

    @Override // qo2
    public final void close() {
        ((vn2) this.b).finishFragment();
    }

    @Override // r50
    public final void d(int i) {
        xy6 xy6Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new ze((Object) xy6Var, i, (byte) 5));
        }
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // s84
    public final void f0(float f2, int i) {
        m82 m82Var = (m82) this.b;
        m82Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !m82Var.S) {
            m82Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                m82Var.I.setFocusableInTouchMode(false);
            }
        }
        jq7.e().k(jq7.m1, 512);
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    @Override // uu9
    public final void g(int i, boolean z) {
        wp0 wp0Var = (wp0) ((d83) this.b).e;
        wp0Var.h0 = i;
        wp0Var.R0(true);
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // wv0
    public final void h() {
        wx wxVar = ((k) this.b).P.O;
        if (wxVar != null) {
            wxVar.a(true);
        }
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // r50
    public final void j(boolean z) {
        xy6 xy6Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new xhf(xy6Var, z, (byte) 3));
        }
    }

    @Override // r50
    public final void k(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.l0 = true;
        xy6 xy6Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new uu((Object) xy6Var, j, (byte) 2));
        }
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    @Override // r50
    public final void m0(hjh hjhVar) {
        xy6 xy6Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new i50(xy6Var, hjhVar, (byte) 1));
        }
    }

    @Override // wv0
    public final void m1() {
        k kVar = (k) this.b;
        l lVar = kVar.P;
        if (lVar.y0[0] == kVar) {
            lVar.D();
        }
    }

    @Override // ky9
    public final void n(boolean z, float f2) {
        qve qveVar = (qve) ((e01) this.b);
        int i = (int) (eve.q * 100.0f);
        int i2 = (int) (f2 * 100.0f);
        eve.q = f2;
        if (i != i2) {
            ThemeActivity themeActivity = qveVar.f.e;
            k79 k79Var = (k79) themeActivity.b.N(themeActivity.j0);
            if (k79Var != null) {
                ((mse) k79Var.a).setText(md6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (eve.q * 100.0f))));
            }
            eve.B(true);
        }
    }

    @Override // wv0
    public final ct0 n1() {
        return null;
    }

    @Override // wv0
    public final void o0(int i, boolean z) {
        ((k) this.b).g(i, z);
    }

    @Override // y37
    public final boolean o1(f37 f37Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (f37Var != e9Var.c) {
                    j37 j37Var = ((ubb) f37Var).A;
                    y37 y37Var = e9Var.e;
                    if (y37Var != null) {
                        return y37Var.o1(f37Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((pq) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(jq7.s1, f37Var);
                return true;
        }
    }

    @Override // gb1
    public final void onDismiss() {
        sw0 sw0Var = (sw0) this.b;
        sw0Var.v("scan_qr_popup_closed", null);
        sw0Var.l0 = false;
    }

    @Override // l13
    public final void onResult(Object obj) {
        j03 j03Var = (j03) obj;
        j03Var.getClass();
        rb1 rb1Var = (rb1) this.b;
        if (rb1Var.r() instanceof qp7) {
            rb1Var.resumeWith(j03Var);
        }
    }

    @Override // gb2
    public final void p() {
        a.t();
        boolean z = i21.a;
        a.q();
        i4h.u(((ng1) this.b).n.getParentActivity(), i21.g);
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // gb1
    public final boolean q0(String str, za1 za1Var) {
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // n81
    public final void r(u71 u71Var, e81 e81Var, boolean z) {
        HashSet hashSet;
        int i;
        b81 b81Var = (b81) this.b;
        if (u71Var == null) {
            if (e81Var != null) {
                b81Var.h0.i(e81Var);
                b81Var.Q.e();
                b81Var.F0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (b81Var.h0.j.size() > 0 || z) {
            f81 f81Var = b81Var.h0;
            HashSet hashSet2 = f81Var.j;
            HashSet hashSet3 = f81Var.l;
            long j = u71Var.a;
            SparseArray sparseArray = u71Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((v71) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        e81 e81Var2 = (e81) obj;
                        if (hashSet2.remove(e81Var2)) {
                            f81Var.k -= e81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((v71) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        e81 e81Var3 = (e81) obj2;
                        if (hashSet2.add(e81Var3)) {
                            f81Var.k += e81Var3.c;
                        }
                    }
                }
            }
            f81Var.c();
            b81Var.Q.e();
            b81Var.F0();
            return;
        }
        if (b81Var.K <= 0 || b81Var.getParentActivity() == null) {
            return;
        }
        u71Var.getClass();
        f81 f81Var2 = new f81(true);
        SparseArray sparseArray2 = u71Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = f81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((v71) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((v71) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = f81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((v71) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = f81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((v71) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = f81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((v71) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = f81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((e81) arrayList3.get(i6));
            if (((e81) arrayList3.get(i6)).d == 0) {
                f81Var2.r += ((e81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                f81Var2.s += ((e81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((e81) arrayList4.get(i7));
            f81Var2.t += ((e81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((e81) arrayList5.get(i8));
            f81Var2.u += ((e81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((e81) arrayList6.get(i9));
            f81Var2.v += ((e81) arrayList6.get(i9)).c;
        }
        f81Var2.m = true;
        f81Var2.n = true;
        f81Var2.o = true;
        f81Var2.p = true;
        f81Var2.q = true;
        byte b = 14;
        Collections.sort(arrayList3, new wa(b));
        Collections.sort(arrayList4, new wa(b));
        Collections.sort(arrayList5, new wa(b));
        Collections.sort(arrayList6, new wa(b));
        Collections.sort(f81Var2.h, new wa(b));
        vf3 vf3Var = new vf3(b81Var, u71Var, f81Var2, new xy6(b81Var, u71Var, z2, (byte) 11));
        b81Var.d0 = vf3Var;
        b81Var.showDialog(vf3Var);
    }

    @Override // g33
    public final void r0() {
        ((w23) this.b).e.invalidate();
    }

    @Override // r50
    public final void s0() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override // c99
    public final void t(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // ccb
    public final long v(int i) {
        d7i.f(i == 0);
        return 0L;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // c99
    public final boolean w(int i) {
        return ((ChatAttachAlertPhotoLayout) this.b).V.d(i) == 0;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // uu9
    public final boolean w1(int i, View view) {
        return false;
    }

    @Override // r50
    public final void x() {
        ((FfmpegAudioRenderer) this.b).k0 = true;
    }

    @Override // gb1
    public final String x0() {
        return ((sw0) this.b).m0;
    }

    @Override // r50
    public final void x1(long j, int i, long j2) {
        xy6 xy6Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new h50((Object) xy6Var, i, j, j2, (byte) 0));
        }
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                a1 a1Var = (a1) this.b;
                a1Var.i1(i, i2, z);
                a1Var.dismiss();
                break;
            default:
                ((qv1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
                break;
        }
    }

    @Override // r50
    public final void y0(Exception exc) {
        dog.e("DecoderAudioRenderer", "Audio sink error", exc);
        xy6 xy6Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new f50(xy6Var, exc, (byte) 1));
        }
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // n59
    public final void D0() {
    }

    @Override // r50
    public final void G() {
    }

    @Override // ky9
    public final void M() {
    }

    @Override // wv0
    public final void Q0() {
    }

    @Override // g33
    public final void S2() {
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // n81
    public final void dismiss() {
    }

    @Override // wv0
    public final void f() {
    }

    @Override // uu9
    public final void i() {
    }

    @Override // r50
    public final void i1() {
    }

    @Override // wv0
    public final void o() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // wv0
    public final void C(ArrayList arrayList) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // wv0
    public final void N(boolean z) {
    }

    @Override // wv0
    public final void O0(int i) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // g33
    public final void R0(boolean z) {
    }

    @Override // wv0
    public final void U(dsb dsbVar) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // wv0
    public final void W(boolean z) {
    }

    @Override // wv0
    public final void a1(boolean z) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // gb1
    public final void d1(dj7 dj7Var) {
    }

    @Override // uu9
    public final void e(float f2) {
    }

    @Override // wv0
    public final void g1(boolean z) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // g33
    public final void h2(boolean z) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // wv0
    public final void k1(int i) {
    }

    @Override // wv0
    public final void l0(int i) {
    }

    @Override // wv0
    public final void l1(boolean z) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // wv0
    public final void t0(boolean z) {
    }

    @Override // wv0
    public final void u(String str) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    public /* synthetic */ mm9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mm9(lm5 lm5Var) {
        this.a = (byte) 16;
        c7i.h(lm5Var);
        this.b = lm5Var;
    }

    public /* synthetic */ mm9(byte b, boolean z) {
        this.a = b;
    }

    public mm9(Context context) {
        this.a = (byte) 11;
        this.b = context.getApplicationContext();
    }

    public mm9(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new AtomicInteger(0);
                break;
            default:
                this.b = new xy6[xk.values().length];
                break;
        }
    }

    @Override // wv0
    public final void E(w8d w8dVar, String str, ArrayList arrayList) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // wv0
    public final void b1(int i, int i2, boolean z) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // wv0
    public final void m(n0c n0cVar, String str, TLObject tLObject) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    @Override // wv0
    public final void Y(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // wv0
    public final void N0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
