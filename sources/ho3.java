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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ho3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ ho3(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 0;
        switch (this.a) {
            case 0:
                mo3[] mo3VarArr = DictationAsr.a;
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
                rt7.e().k(rt7.n4, new Object[0]);
                return;
            case 7:
                tla.y1 = !tla.y1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", tla.y1);
                pl.d0(LaunchActivity.H1.y0.getRootView(), new zm0((byte) 12));
                return;
            case 8:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (lvb.O0(string) == null || lvb.O0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (lvb.O0(string2) == null || !lvb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                kvb kvbVar = lvb.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (kvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    pl.f3(new ho4(lvb.I.o() ? lvb.O0(str) : lvb.O0(str2), b), 200L);
                    return;
                }
                str2 = string;
                pl.f3(new ho4(lvb.I.o() ? lvb.O0(str) : lvb.O0(str2), b), 200L);
                return;
            case 9:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    Q.showAsSheet(new PremiumPreviewFragment(0, "gifts"), zg0Var);
                    return;
                }
                return;
            case 10:
                e S = LaunchActivity.S();
                if (S != null) {
                    u31 I = c41.b0(S).I(R.raw.contact_check, ag6.M0(2131742783, null), ag6.M0(2131742781, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 11:
                CopyOnWriteArrayList copyOnWriteArrayList = m75.j;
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
                nd5 nd5Var = nd5.o5;
                if (nd5Var != null) {
                    nd5Var.show();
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
                rt7.e().k(rt7.G2, new Object[0]);
                return;
            case 15:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 16:
                ff5.f();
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
                    if (e21.a) {
                        ef4.b("starting keep-alive job");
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
                String str3 = LaunchActivity.C1;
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
                    ef4.g(th, true);
                }
                rc6.l = SystemClock.elapsedRealtime();
                rc6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                rc6.l = SystemClock.elapsedRealtime();
                if (rc6.k != i) {
                    rc6.k = i;
                    pl.e3(new ho3((byte) 24));
                    return;
                }
                return;
            case 24:
                rc6.d(false);
                return;
            case 25:
                rt7.e().k(rt7.C4, new Object[0]);
                return;
            case 26:
                rt7.e().k(rt7.J4, new Object[0]);
                return;
            case 27:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    uh6.f(i3).t();
                }
                return;
            case 28:
                return;
            default:
                CallReceiver.a();
                return;
        }
    }

    public /* synthetic */ ho3(View view, za6 za6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ ho3(Object obj, byte b) {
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
