// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.BatteryManager;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.KeepAliveJob;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.JobIntentService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PremiumPreviewFragment;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ hp3(l56 l56Var) {
        this.a = (byte) 20;
    }

    private final void d() {
        LinkedList linkedList;
        boolean z;
        re6 re6Var;
        String str;
        int i = LocalTranslate.a;
        byte b = 1;
        try {
            Process.setThreadPriority(9);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        while (true) {
            synchronized (LocalTranslate.b) {
                while (true) {
                    linkedList = LocalTranslate.b;
                    boolean isEmpty = linkedList.isEmpty();
                    z = LocalTranslate.g;
                    if (!isEmpty) {
                        break;
                    }
                    if (z) {
                        LocalTranslate.e();
                        LocalTranslate.g = false;
                    }
                    try {
                        linkedList.wait(30000L);
                    } catch (InterruptedException unused) {
                    }
                    if (LocalTranslate.b.isEmpty()) {
                        LocalTranslate.e();
                    }
                }
                if (z) {
                    LocalTranslate.e();
                    LocalTranslate.g = false;
                }
                re6Var = (re6) linkedList.removeFirst();
            }
            if (!re6Var.f) {
                try {
                    str = LocalTranslate.k(re6Var);
                } catch (Throwable th) {
                    qe4.e("LocalTranslate: translation failed", th);
                    str = null;
                }
                if (!re6Var.f) {
                    pm.h3(new me6(re6Var, str, b));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0214  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                DictationLid.c();
                return;
            case 1:
                return;
            case 2:
                EglBase10Impl.EglConnection.lambda$new$1();
                return;
            case 3:
                EglBase14Impl.EglConnection.lambda$new$1();
                return;
            case 4:
                ws7.e().k(ws7.r4, new Object[0]);
                return;
            case 5:
                oia.z1 = !oia.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", oia.z1);
                pm.d0(LaunchActivity.N1.B0.getRootView(), new un0((byte) 12));
                return;
            case 6:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ave.Q0(string) == null || ave.Q0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ave.Q0(string2) == null || !ave.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                zue zueVar = ave.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (zueVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    pm.i3(new ln4(ave.I.o() ? ave.Q0(str) : ave.Q0(str2), b), 200L);
                    return;
                }
                str2 = string;
                pm.i3(new ln4(ave.I.o() ? ave.Q0(str) : ave.Q0(str2), b), 200L);
                return;
            case 7:
                e R = LaunchActivity.R();
                if (R != null) {
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    R.showAsSheet(new PremiumPreviewFragment(0, "gifts"), uh0Var);
                    return;
                }
                return;
            case 8:
                e T = LaunchActivity.T();
                if (T != null) {
                    c41 I = j41.b0(T).I(R.raw.contact_check, rf6.M0(2131742598, null), rf6.M0(2131742596, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 9:
                CopyOnWriteArrayList copyOnWriteArrayList = l85.j;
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
            case 10:
                rd5 rd5Var = rd5.r5;
                if (rd5Var != null) {
                    rd5Var.show();
                    return;
                }
                return;
            case 11:
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(false, true, false);
                    return;
                }
                return;
            case 12:
                ws7.e().k(ws7.G2, new Object[0]);
                return;
            case 13:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 14:
                xw0.h();
                return;
            case 15:
                return;
            case 16:
                KeepAliveJob.a();
                return;
            case 17:
                if (KeepAliveJob.b || KeepAliveJob.a != null) {
                    return;
                }
                try {
                    if (n21.a) {
                        qe4.b("starting keep-alive job");
                    }
                    synchronized (KeepAliveJob.c) {
                        KeepAliveJob.b = true;
                    }
                    JobIntentService.enqueueWork(a.b, KeepAliveJob.class, 1000, new Intent());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 18:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 19:
                String str3 = LaunchActivity.I1;
                a.I = false;
                a.K = System.currentTimeMillis();
                return;
            case 20:
                return;
            case 21:
                int i2 = -1;
                try {
                    BatteryManager batteryManager = (BatteryManager) a.b.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        i2 = batteryManager.getIntProperty(4);
                    }
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
                a3i.l = SystemClock.elapsedRealtime();
                a3i.m = false;
                if (i2 < 0 || i2 > 100) {
                    return;
                }
                a3i.l = SystemClock.elapsedRealtime();
                if (a3i.k != i2) {
                    a3i.k = i2;
                    pm.h3(new hp3((byte) 22));
                    return;
                }
                return;
            case 22:
                a3i.d(false);
                return;
            case 23:
                LocalTranslate.n();
                return;
            case 24:
                LocalTranslate.j = null;
                ArrayList arrayList = LocalTranslate.i;
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                LocalTranslate.h.clear();
                cf6.m.remove(LocalTranslate.k);
                id1 id1Var = LocalTranslate.j;
                if (id1Var != null) {
                    id1Var.b();
                    LocalTranslate.j = null;
                }
                int size = arrayList2.size();
                while (b < size) {
                    ((te6) arrayList2.get(b)).c.run();
                    b++;
                }
                return;
            case 25:
                d();
                return;
            case 26:
                ArrayList arrayList3 = new ArrayList(cf6.m);
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj = arrayList3.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                return;
            case 27:
                ws7.e().k(ws7.G4, new Object[0]);
                return;
            case 28:
                ws7.e().k(ws7.N4, new Object[0]);
                return;
            default:
                int i3 = LocationSharingService.d;
                for (int i4 = 0; i4 < 4; i4++) {
                    ih6.f(i4).t();
                }
                return;
        }
    }

    public /* synthetic */ hp3(byte b) {
        this.a = b;
    }

    public /* synthetic */ hp3(View view, ba6 ba6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
