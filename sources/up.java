// default package

import android.app.Application;
import android.app.Notification;
import android.app.Person;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.provider.Settings;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class up {
    public static boolean a;
    public static AtomicInteger b;
    public static boolean c;
    public static int d;
    public static le1 e;
    public static String f;
    public static int g;
    public static Boolean h;

    public static void A(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }

    public static void B(boolean z) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        pa9 f2 = f();
        if (f2 == null || z == f2.m()) {
            return;
        }
        AtomicInteger atomicInteger = b;
        byte b2 = 0;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        if (z) {
            c7i.e("Must be called from the main thread.");
            if (f2.w()) {
                mjg mjgVar = new mjg(f2, (byte) 6);
                pa9.x(mjgVar);
                basePendingResult2 = mjgVar;
            } else {
                basePendingResult2 = pa9.t();
            }
            basePendingResult2.b(new je1(b2));
            return;
        }
        c7i.e("Must be called from the main thread.");
        if (f2.w()) {
            mjg mjgVar2 = new mjg(f2, (byte) 5);
            pa9.x(mjgVar2);
            basePendingResult = mjgVar2;
        } else {
            basePendingResult = pa9.t();
        }
        basePendingResult.b(new je1((byte) 1));
    }

    public static void C(Notification.Action.Builder builder, int i) {
        builder.setSemanticAction(i);
    }

    public static void D(float f2) {
        BasePendingResult basePendingResult;
        pa9 f3 = f();
        if (f3 == null) {
            return;
        }
        AtomicInteger atomicInteger = b;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        double d2 = f2;
        c7i.e("Must be called from the main thread.");
        if (f3.w()) {
            gpg gpgVar = new gpg(f3, d2, (byte) 1);
            pa9.x(gpgVar);
            basePendingResult = gpgVar;
        } else {
            basePendingResult = pa9.t();
        }
        basePendingResult.b(new je1((byte) 4));
    }

    public static void E(float f2) {
        BasePendingResult basePendingResult;
        pa9 f3 = f();
        if (f3 == null) {
            return;
        }
        AtomicInteger atomicInteger = b;
        byte b2 = 0;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        double d2 = f2;
        c7i.e("Must be called from the main thread.");
        if (f3.w()) {
            gpg gpgVar = new gpg(f3, d2, b2);
            pa9.x(gpgVar);
            basePendingResult = gpgVar;
        } else {
            basePendingResult = pa9.t();
        }
        basePendingResult.b(new je1((byte) 2));
    }

    public static boolean F(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    public static void G() {
        AtomicInteger atomicInteger;
        q17 e2;
        boolean z = a;
        if (!z) {
            PhotoViewer.s0().t2();
            return;
        }
        if (z) {
            MediaController x = MediaController.x();
            if (x.y0 != null) {
                x.K1 = true;
                if (x() && ((atomicInteger = b) == null || atomicInteger.get() <= 0)) {
                    pa9 f2 = f();
                    long a2 = f2 == null ? -1L : f2.a();
                    long z2 = x.z(x.y0);
                    if (z2 >= 0 && a2 >= 0 && Math.abs(z2 - a2) > 1000) {
                        x.g0(x.y0, a2);
                    }
                    pa9 f3 = f();
                    boolean m = f3 == null ? false : !a ? !f3.l() : f3.m();
                    n57 n57Var = x.y0;
                    if (m) {
                        x.Q(n57Var);
                    } else {
                        x.P(n57Var, true);
                    }
                    pa9 f4 = f();
                    float f5 = 1.0f;
                    if (f4 != null && (e2 = f4.e()) != null) {
                        f5 = (float) e2.d;
                    }
                    x.k0(true, f5);
                }
                x.l0();
                x.K1 = false;
            }
        }
    }

    public static void H(long j) {
        if (j >= 0) {
            pa9 f2 = f();
            long a2 = f2 == null ? -1L : f2.a();
            if (a2 == -1 || Math.abs(a2 - j) > 1500) {
                z(j);
            }
        }
    }

    public static Person I(t98 t98Var) {
        Person.Builder name = new Person.Builder().setName(t98Var.a);
        IconCompat iconCompat = t98Var.b;
        return name.setIcon(iconCompat != null ? t0i.a(iconCompat, null) : null).setUri(t98Var.c).setKey(t98Var.d).setBot(t98Var.e).setImportant(t98Var.f).build();
    }

    public static boolean J() {
        Boolean bool = h;
        if (bool == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bool = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object invoke = Process.class.getDeclaredMethod("isIsolated", null).invoke(null, null);
                    Object[] objArr = new Object[0];
                    if (invoke == null) {
                        throw new kp2(uoi.a("expected a non-null reference", objArr));
                    }
                    bool = (Boolean) invoke;
                } catch (ReflectiveOperationException unused) {
                    bool = Boolean.FALSE;
                }
            }
            h = bool;
        }
        return bool.booleanValue();
    }

    public static void a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(int i) {
        ee1 c2;
        a = i;
        if (c) {
            return;
        }
        try {
            if (g() == null || (c2 = ee1.c(g())) == null) {
                return;
            }
            c2.b().a(new tq5(i));
            c = true;
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public static void c(Context context, int i, qjf qjfVar) {
        if (i21.i) {
            context.getClass();
            m13 m13Var = new m13(context);
            bf bfVar = new bf(3, null, context);
            bfVar.r(500L);
            ConnectionsManager.getInstance(i).sendRequestTyped(new jwd((byte) 12), new mc((byte) 0), new k75(bfVar, qjfVar, m13Var, context, i));
        }
    }

    public static Handler d(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static void e(boolean z) {
        Context g2;
        AudioManager audioManager;
        le1 le1Var = e;
        if ((le1Var != null) != z) {
            if (!z) {
                if (le1Var == null || (g2 = g()) == null) {
                    return;
                }
                g2.getContentResolver().unregisterContentObserver(e);
                e = null;
                AudioManager audioManager2 = (AudioManager) g2.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                if (audioManager2 != null) {
                    audioManager2.setStreamVolume(3, d, 0);
                    G();
                    return;
                }
                return;
            }
            Context g3 = g();
            if (g3 == null || (audioManager = (AudioManager) g3.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)) == null) {
                return;
            }
            d = audioManager.getStreamVolume(3);
            ContentResolver contentResolver = g3.getContentResolver();
            Uri uri = Settings.System.CONTENT_URI;
            le1 le1Var2 = new le1(new Handler(), (byte) 0);
            e = le1Var2;
            contentResolver.registerContentObserver(uri, true, le1Var2);
            E(h());
            audioManager.adjustStreamVolume(3, 0, 1);
        }
    }

    public static pa9 f() {
        ie1 c2;
        if (g() != null) {
            try {
                ee1 c3 = ee1.c(g());
                if (c3 != null && (c2 = c3.b().c()) != null && c2.b()) {
                    c7i.e("Must be called from the main thread.");
                    return c2.j;
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    public static Context g() {
        LaunchActivity launchActivity = LaunchActivity.N1;
        return launchActivity == null ? a.b : launchActivity;
    }

    public static float h() {
        AudioManager audioManager;
        Context g2 = g();
        if (g2 == null || (audioManager = (AudioManager) g2.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)) == null) {
            return 0.0f;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamMinVolume = Build.VERSION.SDK_INT >= 28 ? audioManager.getStreamMinVolume(3) : 0;
        return Utilities.l((streamVolume - streamMinVolume) / (streamMaxVolume - streamMinVolume));
    }

    public static String[] i(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static Executor j(Context context) {
        return context.getMainExecutor();
    }

    public static String k() {
        BufferedReader bufferedReader;
        String str = f;
        if (str != null) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = Application.getProcessName();
            f = processName;
            return processName;
        }
        int i = g;
        if (i == 0) {
            i = Process.myPid();
            g = i;
        }
        String str2 = null;
        str2 = null;
        str2 = null;
        BufferedReader bufferedReader2 = null;
        if (i > 0) {
            try {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 14);
                sb.append("/proc/");
                sb.append(i);
                sb.append("/cmdline");
                String sb2 = sb.toString();
                StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    bufferedReader = new BufferedReader(new FileReader(sb2));
                    try {
                        String readLine = bufferedReader.readLine();
                        c7i.h(readLine);
                        str2 = readLine.trim();
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        n0i.a(bufferedReader2);
                        throw th;
                    }
                } finally {
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                }
            } catch (IOException unused2) {
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
            }
            n0i.a(bufferedReader);
        }
        f = str2;
        return str2;
    }

    public static int l(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static String m(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static int n(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int o(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int p(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int q(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static int r(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    public static PrecomputedText.Params s(gs gsVar) {
        return gsVar.getTextMetricsParams();
    }

    public static int t(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri u(Object obj) {
        return ((Icon) obj).getUri();
    }

    public static final long v(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    public static ClassLoader w() {
        return WebView.getWebViewClassLoader();
    }

    public static boolean x() {
        ie1 c2;
        if (g() != null) {
            try {
                ee1 c3 = ee1.c(g());
                if (c3 != null && (c2 = c3.b().c()) != null) {
                    if (!c2.c()) {
                        if (c2.b()) {
                        }
                    }
                    return true;
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
                return false;
            }
        }
        return false;
    }

    public static void y(boolean[] zArr, ij6 ij6Var, boolean z, m13 m13Var, Context context, int i, Runnable[] runnableArr, ogd ogdVar, bvb bvbVar) {
        if (zArr[0]) {
            return;
        }
        if (bvbVar != null) {
            ij6Var.a(0L, null, bvbVar.text);
            return;
        }
        try {
            ow4 ow4Var = new ow4(new JSONObject(ogdVar.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(ow4Var);
            jw4 jw4Var = new jw4(dl2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                m13Var.d(context, jw4Var, cancellationSignal, context.getMainExecutor(), new yq((Object) ij6Var, (Object) context, i, (byte) 12));
                runnableArr[0] = new sh4(cancellationSignal, (byte) 3);
            } catch (Exception e2) {
                ij6Var.a(0L, null, e2.getMessage());
            }
        } catch (Exception e3) {
            xc4.g(e3, true);
            ij6Var.a(0L, null, e3.getMessage());
        }
    }

    public static void z(long j) {
        pa9 f2 = f();
        if (f2 == null) {
            return;
        }
        AtomicInteger atomicInteger = b;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        f2.q(new zx6(j)).b(new je1((byte) 3));
    }
}
