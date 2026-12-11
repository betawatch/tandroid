// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.BatteryManager;
import android.os.Looper;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.KeepAliveJob;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.JobIntentService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class po3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ po3(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 0;
        switch (this.a) {
            case 0:
                uo3[] uo3VarArr = DictationAsr.a;
                ArrayList arrayList = new ArrayList(DictationAsr.h);
                int size = arrayList.size();
                while (b < size) {
                    ((Runnable) arrayList.get(b)).run();
                    b++;
                }
                return;
            case 1:
                DictationAsr.n0(true);
                return;
            case 2:
                DictationLid.c();
                return;
            case 3:
                return;
            case 4:
                EglBase10Impl.EglConnection.lambda$new$1();
                return;
            case 5:
                EglBase14Impl.EglConnection.lambda$new$1();
                return;
            case 6:
                ru7.e().k(ru7.n4, new Object[0]);
                return;
            case 7:
                uma.y1 = !uma.y1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", uma.y1);
                am.d0(LaunchActivity.I1.y0.getRootView(), new jn0((byte) 12));
                return;
            case 8:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (jwb.P0(string) == null || jwb.P0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (jwb.P0(string2) == null || !jwb.P0(string2).o()) {
                    string2 = "Dark Blue";
                }
                iwb iwbVar = jwb.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (iwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    am.g3(new mo4(jwb.I.o() ? jwb.P0(str) : jwb.P0(str2), b), 200L);
                    return;
                }
                str2 = string;
                am.g3(new mo4(jwb.I.o() ? jwb.P0(str) : jwb.P0(str2), b), 200L);
                return;
            case 9:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new PremiumPreviewFragment(0, "gifts"), kh0Var);
                    return;
                }
                return;
            case 10:
                e S = LaunchActivity.S();
                if (S != null) {
                    e41 I = m41.b0(S).I(R.raw.contact_check, jh6.M0(2131742761, null), jh6.M0(2131742759, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 11:
                CopyOnWriteArrayList copyOnWriteArrayList = w85.j;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    Runnable runnable = (Runnable) weakReference.get();
                    if (runnable == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        runnable.run();
                    }
                }
                return;
            case 12:
                xe5 xe5Var = xe5.o5;
                if (xe5Var != null) {
                    xe5Var.show();
                    return;
                }
                return;
            case 13:
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(false, true, false);
                    return;
                }
                return;
            case 14:
                ru7.e().k(ru7.G2, new Object[0]);
                return;
            case 15:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 16:
                pg5.g();
                return;
            case 17:
                return;
            case 18:
                KeepAliveJob.a();
                return;
            case 19:
                if (KeepAliveJob.b || KeepAliveJob.a != null) {
                    return;
                }
                try {
                    if (o21.a) {
                        lf4.b("starting keep-alive job");
                    }
                    synchronized (KeepAliveJob.c) {
                        KeepAliveJob.b = true;
                    }
                    JobIntentService.enqueueWork(a.b, KeepAliveJob.class, 1000, new Intent());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 20:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 21:
                try {
                    try {
                        x0f.a();
                        return;
                    } catch (Exception e) {
                        lf4.g(e, false);
                        return;
                    }
                } catch (IllegalStateException unused2) {
                    zl7.d(a.b);
                    x0f.a();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, false);
                    return;
                }
            case 22:
                String str3 = LaunchActivity.D1;
                a.F = false;
                a.H = System.currentTimeMillis();
                return;
            case 23:
                return;
            case 24:
                int i = -1;
                try {
                    BatteryManager batteryManager = (BatteryManager) a.b.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        i = batteryManager.getIntProperty(4);
                    }
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
                ae6.l = SystemClock.elapsedRealtime();
                ae6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                ae6.l = SystemClock.elapsedRealtime();
                if (ae6.k != i) {
                    ae6.k = i;
                    am.f3(new po3((byte) 25));
                    return;
                }
                return;
            case 25:
                ae6.d(false);
                return;
            case 26:
                ru7.e().k(ru7.C4, new Object[0]);
                return;
            case 27:
                ru7.e().k(ru7.J4, new Object[0]);
                return;
            case 28:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    dj6.f(i3).t();
                }
                return;
            default:
                return;
        }
    }

    public /* synthetic */ po3(View view, ic6 ic6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ po3(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
