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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class cp3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ cp3(byte b) {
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
                hp3[] hp3VarArr = DictationAsr.a;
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
                ov7.e().k(ov7.n4, new Object[0]);
                return;
            case 6:
                doa.z1 = !doa.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", doa.z1);
                bm.d0(LaunchActivity.I1.y0.getRootView(), new jn0((byte) 12));
                return;
            case 7:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (vxb.O0(string) == null || vxb.O0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (vxb.O0(string2) == null || !vxb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                uxb uxbVar = vxb.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (uxbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    bm.g3(new ap4(vxb.I.o() ? vxb.O0(str) : vxb.O0(str2), b), 200L);
                    return;
                }
                str2 = string;
                bm.g3(new ap4(vxb.I.o() ? vxb.O0(str) : vxb.O0(str2), b), 200L);
                return;
            case 8:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new PremiumPreviewFragment(0, "gifts"), kh0Var);
                    return;
                }
                return;
            case 9:
                e S = LaunchActivity.S();
                if (S != null) {
                    e41 I = m41.b0(S).I(R.raw.contact_check, fi6.M0(2131742744, null), fi6.M0(2131742742, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 10:
                CopyOnWriteArrayList copyOnWriteArrayList = n95.j;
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
                sf5 sf5Var = sf5.o5;
                if (sf5Var != null) {
                    sf5Var.show();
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
                ov7.e().k(ov7.G2, new Object[0]);
                return;
            case 14:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 15:
                kh5.d();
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
                    if (o21.a) {
                        zf4.b("starting keep-alive job");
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
                        r2f.a();
                        return;
                    } catch (Exception e) {
                        zf4.g(e, false);
                        return;
                    }
                } catch (IllegalStateException unused2) {
                    wm7.d(a.b);
                    r2f.a();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, false);
                    return;
                }
            case 21:
                String str3 = LaunchActivity.D1;
                a.F = false;
                a.H = System.currentTimeMillis();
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
                    zf4.g(th, true);
                }
                we6.l = SystemClock.elapsedRealtime();
                we6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                we6.l = SystemClock.elapsedRealtime();
                if (we6.k != i) {
                    we6.k = i;
                    bm.f3(new cp3((byte) 24));
                    return;
                }
                return;
            case 24:
                we6.d(false);
                return;
            case 25:
                ov7.e().k(ov7.C4, new Object[0]);
                return;
            case 26:
                ov7.e().k(ov7.J4, new Object[0]);
                return;
            case 27:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    zj6.f(i3).t();
                }
                return;
            case 28:
                return;
            default:
                CallReceiver.a();
                return;
        }
    }

    public /* synthetic */ cp3(View view, ed6 ed6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ cp3(Object obj, byte b) {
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
