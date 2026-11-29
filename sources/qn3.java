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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ qn3(byte b) {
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
                un3[] un3VarArr = DictationAsr.a;
                ArrayList arrayList = new ArrayList(DictationAsr.g);
                int size = arrayList.size();
                while (b < size) {
                    ((Runnable) arrayList.get(b)).run();
                    b++;
                }
                return;
            case 1:
                DictationAsr.c0(true);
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
                op7.e().k(op7.l4, new Object[0]);
                return;
            case 7:
                rha.z1 = !rha.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", rha.z1);
                hm.c0(LaunchActivity.H1.y0.getRootView(), new bn0((byte) 12));
                return;
            case 8:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (brb.O0(string) == null || brb.O0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (brb.O0(string2) == null || !brb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                arb arbVar = brb.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (arbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    hm.d3(new jm4(brb.I.o() ? brb.O0(str) : brb.O0(str2), b), 200L);
                    return;
                }
                str2 = string;
                hm.d3(new jm4(brb.I.o() ? brb.O0(str) : brb.O0(str2), b), 200L);
                return;
            case 9:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    ch0 ch0Var = new ch0();
                    ch0Var.a = true;
                    Q.showAsSheet(new PremiumPreviewFragment(0, "gifts"), ch0Var);
                    return;
                }
                return;
            case 10:
                e S = LaunchActivity.S();
                if (S != null) {
                    v31 I = d41.b0(S).I(R.raw.contact_check, nd6.M0(2131742810, null), nd6.M0(2131742808, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 11:
                CopyOnWriteArrayList copyOnWriteArrayList = d55.j;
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
                db5 db5Var = db5.s5;
                if (db5Var != null) {
                    db5Var.show();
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
                op7.e().k(op7.E2, new Object[0]);
                return;
            case 15:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 16:
                wc5.e();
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
                    if (f21.a) {
                        fd4.b("starting keep-alive job");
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
                    fd4.g(th, true);
                }
                ga6.l = SystemClock.elapsedRealtime();
                ga6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                ga6.l = SystemClock.elapsedRealtime();
                if (ga6.k != i) {
                    ga6.k = i;
                    hm.c3(new qn3((byte) 24));
                    return;
                }
                return;
            case 24:
                ga6.d(false);
                return;
            case 25:
                op7.e().k(op7.A4, new Object[0]);
                return;
            case 26:
                op7.e().k(op7.H4, new Object[0]);
                return;
            case 27:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    hf6.f(i3).t();
                }
                return;
            case 28:
                return;
            default:
                CallReceiver.a();
                return;
        }
    }

    public /* synthetic */ qn3(View view, o86 o86Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ qn3(Object obj, byte b) {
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
