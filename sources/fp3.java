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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ fp3(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 0;
        switch (this.a) {
            case 0:
                np3[] np3VarArr = DictationAsr.a;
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
                xw7.e().k(xw7.q4, new Object[0]);
                return;
            case 6:
                hqa.A1 = !hqa.A1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", hqa.A1);
                bm.d0(LaunchActivity.L1.y0.getRootView(), new hn0((byte) 12));
                return;
            case 7:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (p0c.P0(string) == null || p0c.P0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (p0c.P0(string2) == null || !p0c.P0(string2).o()) {
                    string2 = "Dark Blue";
                }
                o0c o0cVar = p0c.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (o0cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    bm.h3(new bp4(p0c.I.o() ? p0c.P0(str) : p0c.P0(str2), b), 200L);
                    return;
                }
                str2 = string;
                bm.h3(new bp4(p0c.I.o() ? p0c.P0(str) : p0c.P0(str2), b), 200L);
                return;
            case 8:
                e R = LaunchActivity.R();
                if (R != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    R.showAsSheet(new PremiumPreviewFragment(0, "gifts"), kh0Var);
                    return;
                }
                return;
            case 9:
                e T = LaunchActivity.T();
                if (T != null) {
                    b41 I = j41.b0(T).I(R.raw.contact_check, wi6.M0(2131742663, null), wi6.M0(2131742661, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 10:
                CopyOnWriteArrayList copyOnWriteArrayList = y95.j;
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
                jg5 jg5Var = jg5.o5;
                if (jg5Var != null) {
                    jg5Var.show();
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
                xw7.e().k(xw7.G2, new Object[0]);
                return;
            case 14:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 15:
                ai5.f();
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
                    if (l21.a) {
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
                String str3 = LaunchActivity.G1;
                a.F = false;
                a.H = System.currentTimeMillis();
                return;
            case 21:
                return;
            case 22:
                int i = -1;
                try {
                    BatteryManager batteryManager = (BatteryManager) a.b.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        i = batteryManager.getIntProperty(4);
                    }
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
                nf6.l = SystemClock.elapsedRealtime();
                nf6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                nf6.l = SystemClock.elapsedRealtime();
                if (nf6.k != i) {
                    nf6.k = i;
                    bm.g3(new fp3((byte) 23));
                    return;
                }
                return;
            case 23:
                nf6.d(false);
                return;
            case 24:
                xw7.e().k(xw7.F4, new Object[0]);
                return;
            case 25:
                xw7.e().k(xw7.M4, new Object[0]);
                return;
            case 26:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    qk6.f(i3).t();
                }
                return;
            case 27:
                return;
            case 28:
                CallReceiver.a();
                return;
            default:
                CallReceiver.a();
                return;
        }
    }

    public /* synthetic */ fp3(View view, vd6 vd6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ fp3(Object obj, byte b) {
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
