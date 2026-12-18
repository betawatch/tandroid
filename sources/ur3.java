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
import org.telegram.messenger.CallReceiver;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ur3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ ur3(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 0;
        switch (this.a) {
            case 0:
                yr3[] yr3VarArr = DictationAsr.a;
                ArrayList arrayList = new ArrayList(DictationAsr.h);
                int size = arrayList.size();
                while (b < size) {
                    ((Runnable) arrayList.get(b)).run();
                    b++;
                }
                return;
            case 1:
                DictationLid.c();
                return;
            case 2:
                return;
            case 3:
                EglBase10Impl.EglConnection.lambda$new$1();
                return;
            case 4:
                EglBase14Impl.EglConnection.lambda$new$1();
                return;
            case 5:
                v18.e().k(v18.n4, new Object[0]);
                return;
            case 6:
                hwa.z1 = !hwa.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", hwa.z1);
                cm.d0(LaunchActivity.L1.B0.getRootView(), new ao0((byte) 12));
                return;
            case 7:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (j6c.O0(string) == null || j6c.O0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (j6c.O0(string2) == null || !j6c.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                i6c i6cVar = j6c.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (i6cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    cm.g3(new vs4(j6c.I.o() ? j6c.O0(str) : j6c.O0(str2), b), 200L);
                    return;
                }
                str2 = string;
                cm.g3(new vs4(j6c.I.o() ? j6c.O0(str) : j6c.O0(str2), b), 200L);
                return;
            case 8:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    vh0 vh0Var = new vh0();
                    vh0Var.a = true;
                    Q.showAsSheet(new PremiumPreviewFragment(0, "gifts"), vh0Var);
                    return;
                }
                return;
            case 9:
                e S = LaunchActivity.S();
                if (S != null) {
                    w41 I = d51.b0(S).I(R.raw.contact_check, on6.M0(2131742708, null), on6.M0(2131742706, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 10:
                CopyOnWriteArrayList copyOnWriteArrayList = ge5.j;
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
            case 11:
                rk5 rk5Var = rk5.r5;
                if (rk5Var != null) {
                    rk5Var.show();
                    return;
                }
                return;
            case 12:
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(false, true, false);
                    return;
                }
                return;
            case 13:
                v18.e().k(v18.G2, new Object[0]);
                return;
            case 14:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 15:
                im5.f();
                return;
            case 16:
                return;
            case 17:
                KeepAliveJob.a();
                return;
            case 18:
                if (KeepAliveJob.b || KeepAliveJob.a != null) {
                    return;
                }
                try {
                    if (g31.a) {
                        pj4.b("starting keep-alive job");
                    }
                    synchronized (KeepAliveJob.c) {
                        KeepAliveJob.b = true;
                    }
                    JobIntentService.enqueueWork(a.b, KeepAliveJob.class, 1000, new Intent());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 19:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 20:
                try {
                    try {
                        udf.a();
                        return;
                    } catch (Exception e) {
                        pj4.g(e, false);
                        return;
                    }
                } catch (IllegalStateException unused2) {
                    ts7.d(a.b);
                    udf.a();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, false);
                    return;
                }
            case 21:
                String str3 = LaunchActivity.G1;
                a.I = false;
                a.K = System.currentTimeMillis();
                return;
            case 22:
                return;
            case 23:
                int i = -1;
                try {
                    BatteryManager batteryManager = (BatteryManager) a.b.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        i = batteryManager.getIntProperty(4);
                    }
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                fk6.l = SystemClock.elapsedRealtime();
                fk6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                fk6.l = SystemClock.elapsedRealtime();
                if (fk6.k != i) {
                    fk6.k = i;
                    cm.f3(new ur3((byte) 24));
                    return;
                }
                return;
            case 24:
                fk6.d(false);
                return;
            case 25:
                v18.e().k(v18.C4, new Object[0]);
                return;
            case 26:
                v18.e().k(v18.J4, new Object[0]);
                return;
            case 27:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    jp6.f(i3).t();
                }
                return;
            case 28:
                return;
            default:
                CallReceiver.a();
                return;
        }
    }

    public /* synthetic */ ur3(View view, ni6 ni6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ ur3(Object obj, byte b) {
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
