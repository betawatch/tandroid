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
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fq {
    public static boolean a;
    public static AtomicInteger b;
    public static boolean c;
    public static int d;
    public static ng1 e;
    public static String f;
    public static int g;
    public static Boolean h;

    public static void A(Notification.Action.Builder builder, int i) {
        builder.setSemanticAction(i);
    }

    public static void B(float f2) {
        BasePendingResult basePendingResult;
        gq9 e2 = e();
        if (e2 == null) {
            return;
        }
        AtomicInteger atomicInteger = b;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        double d2 = f2;
        t2h.e("Must be called from the main thread.");
        if (e2.w()) {
            fmf fmfVar = new fmf(e2, d2, (byte) 1);
            gq9.x(fmfVar);
            basePendingResult = fmfVar;
        } else {
            basePendingResult = gq9.t();
        }
        basePendingResult.b(new lg1((byte) 4));
    }

    public static void C(float f2) {
        BasePendingResult basePendingResult;
        gq9 e2 = e();
        if (e2 == null) {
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
        t2h.e("Must be called from the main thread.");
        if (e2.w()) {
            fmf fmfVar = new fmf(e2, d2, b2);
            gq9.x(fmfVar);
            basePendingResult = fmfVar;
        } else {
            basePendingResult = gq9.t();
        }
        basePendingResult.b(new lg1((byte) 2));
    }

    public static boolean D(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    public static void E() {
        AtomicInteger atomicInteger;
        xc7 e2;
        boolean z = a;
        if (!z) {
            PhotoViewer.s0().t2();
            return;
        }
        if (z) {
            MediaController x = MediaController.x();
            if (x.y0 != null) {
                x.K1 = true;
                if (w() && ((atomicInteger = b) == null || atomicInteger.get() <= 0)) {
                    gq9 e3 = e();
                    long a2 = e3 == null ? -1L : e3.a();
                    long z2 = x.z(x.y0);
                    if (z2 >= 0 && a2 >= 0 && Math.abs(z2 - a2) > 1000) {
                        x.g0(x.y0, a2);
                    }
                    gq9 e4 = e();
                    boolean m = e4 == null ? false : !a ? !e4.l() : e4.m();
                    hh7 hh7Var = x.y0;
                    if (m) {
                        x.Q(hh7Var);
                    } else {
                        x.P(hh7Var, true);
                    }
                    gq9 e5 = e();
                    float f2 = 1.0f;
                    if (e5 != null && (e2 = e5.e()) != null) {
                        f2 = (float) e2.d;
                    }
                    x.k0(true, f2);
                }
                x.l0();
                x.K1 = false;
            }
        }
    }

    public static void F(long j) {
        if (j >= 0) {
            gq9 e2 = e();
            long a2 = e2 == null ? -1L : e2.a();
            if (a2 == -1 || Math.abs(a2 - j) > 1500) {
                x(j);
            }
        }
    }

    public static Person G(sm8 sm8Var) {
        Person.Builder name = new Person.Builder().setName(sm8Var.a);
        IconCompat iconCompat = sm8Var.b;
        return name.setIcon(iconCompat != null ? svg.a(iconCompat, null) : null).setUri(sm8Var.c).setKey(sm8Var.d).setBot(sm8Var.e).setImportant(sm8Var.f).build();
    }

    public static boolean H() {
        Boolean bool = h;
        if (bool == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bool = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object invoke = Process.class.getDeclaredMethod("isIsolated", null).invoke(null, null);
                    Object[] objArr = new Object[0];
                    if (invoke == null) {
                        throw new ju2(uhh.a("expected a non-null reference", objArr));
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
        gg1 c2;
        a = i;
        if (c) {
            return;
        }
        try {
            if (f() == null || (c2 = gg1.c(f())) == null) {
                return;
            }
            c2.b().a(new n16(i));
            c = true;
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    public static Handler c(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static void d(boolean z) {
        Context f2;
        AudioManager audioManager;
        ng1 ng1Var = e;
        if ((ng1Var != null) != z) {
            if (!z) {
                if (ng1Var == null || (f2 = f()) == null) {
                    return;
                }
                f2.getContentResolver().unregisterContentObserver(e);
                e = null;
                AudioManager audioManager2 = (AudioManager) f2.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                if (audioManager2 != null) {
                    audioManager2.setStreamVolume(3, d, 0);
                    E();
                    return;
                }
                return;
            }
            Context f3 = f();
            if (f3 == null || (audioManager = (AudioManager) f3.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)) == null) {
                return;
            }
            d = audioManager.getStreamVolume(3);
            ContentResolver contentResolver = f3.getContentResolver();
            Uri uri = Settings.System.CONTENT_URI;
            ng1 ng1Var2 = new ng1(new Handler(), (byte) 0);
            e = ng1Var2;
            contentResolver.registerContentObserver(uri, true, ng1Var2);
            C(g());
            audioManager.adjustStreamVolume(3, 0, 1);
        }
    }

    public static gq9 e() {
        kg1 c2;
        if (f() != null) {
            try {
                gg1 c3 = gg1.c(f());
                if (c3 != null && (c2 = c3.b().c()) != null && c2.b()) {
                    t2h.e("Must be called from the main thread.");
                    return c2.j;
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    public static Context f() {
        LaunchActivity launchActivity = LaunchActivity.N1;
        return launchActivity == null ? a.b : launchActivity;
    }

    public static float g() {
        AudioManager audioManager;
        Context f2 = f();
        if (f2 == null || (audioManager = (AudioManager) f2.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)) == null) {
            return 0.0f;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamMinVolume = Build.VERSION.SDK_INT >= 28 ? audioManager.getStreamMinVolume(3) : 0;
        return Utilities.l((streamVolume - streamMinVolume) / (streamMaxVolume - streamMinVolume));
    }

    public static String[] h(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static Executor i(Context context) {
        return context.getMainExecutor();
    }

    public static String j() {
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
                        t2h.h(readLine);
                        str2 = readLine.trim();
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        ovg.a(bufferedReader2);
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
            ovg.a(bufferedReader);
        }
        f = str2;
        return str2;
    }

    public static int k(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static String l(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static int m(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int n(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int o(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int p(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static int q(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    public static PrecomputedText.Params r(rs rsVar) {
        return rsVar.getTextMetricsParams();
    }

    public static int s(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri t(Object obj) {
        return ((Icon) obj).getUri();
    }

    public static final long u(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    public static ClassLoader v() {
        return WebView.getWebViewClassLoader();
    }

    public static boolean w() {
        kg1 c2;
        if (f() != null) {
            try {
                gg1 c3 = gg1.c(f());
                if (c3 != null && (c2 = c3.b().c()) != null) {
                    if (!c2.c()) {
                        if (c2.b()) {
                        }
                    }
                    return true;
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
                return false;
            }
        }
        return false;
    }

    public static void x(long j) {
        gq9 e2 = e();
        if (e2 == null) {
            return;
        }
        AtomicInteger atomicInteger = b;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        e2.q(new g97(j)).b(new lg1((byte) 3));
    }

    public static void y(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }

    public static void z(boolean z) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        gq9 e2 = e();
        if (e2 == null || z == e2.m()) {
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
            t2h.e("Must be called from the main thread.");
            if (e2.w()) {
                ngf ngfVar = new ngf(e2, (byte) 6);
                gq9.x(ngfVar);
                basePendingResult2 = ngfVar;
            } else {
                basePendingResult2 = gq9.t();
            }
            basePendingResult2.b(new lg1(b2));
            return;
        }
        t2h.e("Must be called from the main thread.");
        if (e2.w()) {
            ngf ngfVar2 = new ngf(e2, (byte) 5);
            gq9.x(ngfVar2);
            basePendingResult = ngfVar2;
        } else {
            basePendingResult = gq9.t();
        }
        basePendingResult.b(new lg1((byte) 1));
    }
}
