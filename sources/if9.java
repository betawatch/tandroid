// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class if9 implements lw7, dr, aw7, e4a, lb1, x57, bc9, kqa, wu5, sd9, vq2, f43, a63, s40, b1a, oj8 {
    public static if9 d;
    public final /* synthetic */ byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final xye e = new xye(1);

    public if9(byte b) {
        k5f k5fVar;
        this.a = b;
        switch (b) {
            case 3:
                if (Build.VERSION.SDK_INT < 26) {
                    this.b = new w4(this);
                    break;
                } else {
                    this.b = new x4(this);
                    break;
                }
            case 26:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                try {
                    k5fVar = (k5f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    k5fVar = e;
                }
                k5f[] k5fVarArr = {xye.b, k5fVar};
                c4f c4fVar = new c4f();
                c4fVar.a = k5fVarArr;
                Charset charset = nze.a;
                this.b = c4fVar;
                break;
        }
    }

    public static if9 I0() {
        if9 if9Var;
        synchronized (c) {
            if9Var = d;
            if (if9Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                if9 if9Var2 = new if9(handlerThread.getLooper());
                d = if9Var2;
                if9Var = if9Var2;
            }
        }
        return if9Var;
    }

    public static if9 J0(int i) {
        Point point = pl.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new if9(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new if9(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new if9(i2, i3, new int[0]) : new if9(i3, i2, new int[0]);
    }

    public static Task O0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzb.c(1, new cxd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override // s40
    public final void A0(long j, int i, long j2) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new j40((Object) bj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // oj8
    public final boolean B() {
        mx3 mx3Var = (mx3) this.b;
        return (mx3Var.J1 == mx3Var.h1 && mx3Var.t1 && "inapp".equals(ah7.s1(mx3Var.a).n4.S0.f)) ? false : true;
    }

    @Override // oj8
    public final boolean B0() {
        return false;
    }

    @Override // oj8
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return i == ((s2a) this.b).e0;
    }

    @Override // oj8
    public final boolean D() {
        return false;
    }

    @Override // b1a
    public final bm6 D0() {
        return null;
    }

    @Override // vq2
    public final void E(long j) {
        ((zp2) this.b).presentFragment(cw1.ga(j));
    }

    @Override // aw7
    public final void E0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ak0 ak0Var = (ak0) this.b;
        if (charSequence != null) {
            if (ak0Var.S()) {
                ak0Var.X(charSequence);
            }
            lk0 lk0Var = ak0Var.m0;
            sn7 sn7Var = lk0Var.q;
            if (sn7Var == null) {
                sn7Var = new sn7();
                lk0Var.q = sn7Var;
            }
            lk0.f(sn7Var, null);
        }
    }

    @Override // oj8
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override // oj8
    public final View G(LaunchActivity launchActivity) {
        return null;
    }

    public v4 G0(int i) {
        return null;
    }

    public v4 H0(int i) {
        return null;
    }

    @Override // lb1
    public final boolean I(String str, eb1 eb1Var) {
        return false;
    }

    @Override // s40
    public final void K(lj5 lj5Var) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new k40(bj2Var, lj5Var, (byte) 1));
        }
    }

    public final void L0(hd1 hd1Var, Thread thread, Throwable th) {
        v03 v03Var = (v03) this.b;
        synchronized (v03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            mle.a();
            try {
                try {
                    vic.a(((f23) v03Var.e.b).b(new t03(v03Var, System.currentTimeMillis(), th, thread, hd1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override // oj8
    public final View M() {
        return ((mx3) this.b).J1;
    }

    public boolean M0(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // oj8
    public final boolean N() {
        return false;
    }

    public final JSONObject N0() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.b;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(zo2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        zo2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    zo2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            zo2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            zo2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // oj8
    public final int P() {
        return 0;
    }

    @Override // a63
    public final void Q() {
        ((q53) this.b).e.invalidate();
    }

    @Override // oj8
    public final int S() {
        return ((mx3) this.b).K1;
    }

    @Override // vq2
    public final void U() {
        zp2 zp2Var = (zp2) this.b;
        dn0 dn0Var = zp2Var.a;
        wq2 wq2Var = zp2Var.w;
        dn0Var.a(wq2Var.n && wq2Var.l == 0, true);
        zp2Var.d.g3.O(true);
    }

    @Override // lb1
    public final String V() {
        return ((pw0) this.b).j0;
    }

    @Override // oj8
    public final boolean W() {
        return false;
    }

    @Override // oj8
    public final boolean X() {
        return false;
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
        s2a s2aVar = (s2a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            s2aVar.K.add(((a1a) arrayList.get(i)).a);
        }
        bl3 bl3Var = s2aVar.V;
        if (bl3Var != null) {
            bl3Var.d(s2aVar.E0 > 0, false);
        }
        s2aVar.f();
    }

    @Override // s40
    public final void Y() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override // x57
    public final Paint.FontMetricsInt Z() {
        return ((qc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // f43
    public final void a(Object obj) {
        t23 t23Var = (t23) obj;
        t23Var.getClass();
        wb1 wb1Var = (wb1) this.b;
        if (wb1Var.r() instanceof nr7) {
            wb1Var.resumeWith(new rj9(t23Var));
        }
    }

    @Override // oj8
    public final jl8 a0() {
        return null;
    }

    @Override // b1a
    public final bm6 a1() {
        return null;
    }

    @Override // oj8
    public final void b() {
        z4d z4dVar = ((mx3) this.b).i1;
        if (z4dVar == null || !z4dVar.x) {
            return;
        }
        z4dVar.a.f0();
        z4dVar.n();
        z4dVar.g0.d(true, true);
    }

    @Override // oj8
    public final boolean c0() {
        return false;
    }

    @Override // vq2
    public final void close() {
        ((zp2) this.b).finishFragment();
    }

    @Override // kqa
    public final float d0() {
        return a10.d(9.66f, dh0.h(((kk1) this.b).U0), 0);
    }

    @Override // oj8
    public final void e0() {
        mx3 mx3Var = (mx3) this.b;
        mx3Var.I1 = null;
        mx3Var.z0();
    }

    @Override // s40
    public final void f(int i) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new he((Object) bj2Var, i, (byte) 4));
        }
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // oj8
    public final boolean g() {
        return false;
    }

    @Override // s40
    public final void g0(Exception exc) {
        amd.d("DecoderAudioRenderer", "Audio sink error", exc);
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new h40(bj2Var, exc, (byte) 1));
        }
    }

    @Override // e4a
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 10:
                return null;
            default:
                return " ";
        }
    }

    @Override // oj8
    public final long getDuration() {
        return 0L;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        u87 messageObject;
        yg1 yg1Var = (yg1) this.b;
        HashSet hashSet = yg1Var.r0;
        if ((view instanceof fm1) && (messageObject = ((fm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                yg1Var.a1(true);
                yg1Var.O0();
                yg1Var.F.f();
                return;
            }
        }
        yg1Var.M0(view, f, f2);
    }

    @Override // kqa
    public final int h0() {
        kk1 kk1Var = (kk1) this.b;
        return kk1Var.V0 + kk1Var.W0;
    }

    @Override // s40
    public final void i(boolean z) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new xgc((byte) 3, bj2Var, z));
        }
    }

    @Override // e4a
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    @Override // s40
    public final void j0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override // oj8
    public final long k() {
        return 0L;
    }

    @Override // sd9
    public final void k0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof dd8)) {
            dd8 dd8Var = (dd8) view;
            dd8Var.y.d(dd8Var);
        }
    }

    @Override // s40
    public final void m(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        bj2 bj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new wt((Object) bj2Var, j, (byte) 2));
        }
    }

    @Override // e4a
    public final void n(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wl0.j1 = f;
                psa psaVar = ((wl0) obj).h1;
                psaVar.L();
                psaVar.N();
                break;
            default:
                jub jubVar = (jub) ((b01) obj);
                int i = (int) (wtb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                wtb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = jubVar.f.e;
                    wb9 wb9Var = (wb9) themeActivity.b.L(themeActivity.g0);
                    if (wb9Var != null) {
                        ((grb) wb9Var.a).setText(qf6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (wtb.q * 100.0f))));
                    }
                    wtb.E(true);
                    break;
                }
                break;
        }
    }

    @Override // oj8
    public final void n0() {
        ((mx3) this.b).A0();
    }

    @Override // b1a
    public final void o(int i) {
        s2a s2aVar = (s2a) this.b;
        s2aVar.E0--;
        s2aVar.f0 = i;
        if (s2aVar.g0 != i) {
            s2aVar.s.clear();
        }
        if (s2aVar.h0 != i) {
            s2aVar.J.clear();
        }
        s2aVar.O = true;
        bl3 bl3Var = s2aVar.V;
        if (bl3Var != null) {
            bl3Var.d(s2aVar.E0 > 0, true);
        }
        s2aVar.f();
        bl3 bl3Var2 = s2aVar.V;
        if (bl3Var2 != null) {
            bl3Var2.c();
        }
    }

    @Override // oj8
    public final int o0() {
        return ((mx3) this.b).L1;
    }

    @Override // lb1
    public final void onDismiss() {
        pw0 pw0Var = (pw0) this.b;
        pw0Var.v("scan_qr_popup_closed", null);
        pw0Var.i0 = false;
    }

    @Override // f43
    public final void onResult(Object obj) {
        b33 b33Var = (b33) obj;
        b33Var.getClass();
        wb1 wb1Var = (wb1) this.b;
        if (wb1Var.r() instanceof nr7) {
            wb1Var.resumeWith(b33Var);
        }
    }

    @Override // oj8
    public final int p() {
        return 0;
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        boolean z;
        int b;
        int c2;
        boolean z2;
        int d2 = d9dVar.d();
        op opVar = (op) this.b;
        Context context = opVar.e;
        int d3 = d9dVar.d();
        ActionBarContextView actionBarContextView = opVar.E;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) opVar.E.getLayoutParams();
            if (opVar.E.isShown()) {
                if (opVar.m0 == null) {
                    opVar.m0 = new Rect();
                    opVar.n0 = new Rect();
                }
                Rect rect = opVar.m0;
                Rect rect2 = opVar.n0;
                rect.set(d9dVar.b(), d9dVar.d(), d9dVar.c(), d9dVar.a());
                ViewGroup viewGroup = opVar.K;
                Method method = hpc.a;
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
                ViewGroup viewGroup2 = opVar.K;
                WeakHashMap weakHashMap = knc.a;
                d9d a = dnc.a(viewGroup2);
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
                if (i <= 0 || opVar.M != null) {
                    View view2 = opVar.M;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            opVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    opVar.M = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    opVar.K.addView(opVar.M, -1, layoutParams);
                }
                View view4 = opVar.M;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = opVar.M;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!opVar.R && r7) {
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
                opVar.E.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = opVar.M;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return knc.i(view, d2 != d3 ? d9dVar.f(d9dVar.b(), d3, d9dVar.c(), d9dVar.a()) : d9dVar);
    }

    @Override // sd9
    public final void q(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.i1(true);
    }

    @Override // oj8
    public final float q0() {
        return 0.0f;
    }

    @Override // s40
    public final void s(lj5 lj5Var) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new k40(bj2Var, lj5Var, (byte) 0));
        }
    }

    @Override // sd9
    public final boolean s0(int i) {
        ms6 M = ((ChatAttachAlertPhotoLayout) this.b).S.M(i);
        return M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C));
    }

    @Override // kqa
    public final void t(boolean z) {
        Runnable runnable = ((kk1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // oj8
    public final boolean u() {
        return false;
    }

    @Override // sd9
    public final boolean v(int i) {
        return ((ChatAttachAlertPhotoLayout) this.b).S.d(i) == 0;
    }

    @Override // lb1
    public final void w(String str) {
        pw0 pw0Var = (pw0) this.b;
        try {
            pw0Var.Q = System.currentTimeMillis();
            pw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            ve4.g(e2, true);
        }
    }

    @Override // e4a
    public final void x() {
        switch (this.a) {
            case 10:
                ((wl0) this.b).h1.N();
                break;
        }
    }

    @Override // oj8
    public final boolean x0() {
        return true;
    }

    @Override // s40
    public final void z() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override // x57
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        kc1 kc1Var = ((qc1) this.b).f;
        if (kc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                tx3.l(spannableStringBuilder, kc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            kc1Var.setText(spannableStringBuilder);
            kc1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    private final void K0() {
    }

    @Override // s40
    public final void A() {
    }

    @Override // oj8
    public final void R() {
    }

    @Override // oj8
    public final void j() {
    }

    @Override // s40
    public final void u0() {
    }

    @Override // a63
    public final void y0() {
    }

    @Override // oj8
    public final void C0(int i) {
    }

    @Override // x57
    public final void F0(String str) {
    }

    @Override // oj8
    public final void H(View view) {
    }

    @Override // oj8
    public final void L(View view) {
    }

    @Override // oj8
    public final void O(tj8 tj8Var) {
    }

    @Override // oj8
    public final void T(float f) {
    }

    @Override // a63
    public final void b0(boolean z) {
    }

    public void c(int i) {
    }

    @Override // oj8
    public final void d(long j) {
    }

    public void e(int i) {
    }

    @Override // oj8
    public final void l(View view) {
    }

    @Override // oj8
    public final void l0(View view) {
    }

    @Override // a63
    public final void r0(boolean z) {
    }

    @Override // lb1
    public final void v0(hm7 hm7Var) {
    }

    @Override // oj8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // oj8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }

    @Override // x57
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // oj8
    public final void w0(Canvas canvas, int i, int i2) {
    }

    @Override // x57
    public final void y(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public if9(Looper looper) {
        this.a = (byte) 1;
        le9 le9Var = new le9(looper);
        Looper.getMainLooper();
        this.b = le9Var;
    }

    public if9(Set set) {
        this.a = (byte) 0;
        this.b = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hf9 hf9Var = (hf9) it.next();
            HashMap hashMap = (HashMap) this.b;
            hf9Var.getClass();
            hashMap.put(n73.class, hf9Var.a);
        }
    }

    public /* synthetic */ if9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public if9(ag4 ag4Var) {
        this.a = (byte) 13;
        this.b = new File((File) ag4Var.c, "com.crashlytics.settings.json");
    }

    public if9(boolean z) {
        this.a = (byte) 6;
        this.b = new AtomicBoolean(z);
    }

    public if9(int i, int i2, int[] iArr) {
        this.a = (byte) 8;
        hv5[] hv5VarArr = new hv5[(iArr.length / 2) + 1];
        this.b = hv5VarArr;
        hv5 hv5Var = new hv5(i, i2);
        int i3 = 0;
        hv5VarArr[0] = hv5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((hv5[]) this.b)[i4] = new hv5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }
}
