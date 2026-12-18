// default package

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q2b extends kh0 {
    public static final q2b[] e = new q2b[4];
    public static volatile long f;
    public static volatile boolean h;
    public final s2b a;
    public volatile TL_account.simBindState b;
    public int c;
    public o2b d;

    public q2b(int i) {
        super(i);
        this.a = new s2b(i);
    }

    public static q2b b(int i) {
        q2b q2bVar;
        q2b[] q2bVarArr = e;
        q2b q2bVar2 = q2bVarArr[i];
        if (q2bVar2 != null) {
            return q2bVar2;
        }
        synchronized (q2b.class) {
            q2bVar = q2bVarArr[i];
            if (q2bVar == null) {
                q2bVar = new q2b(i);
                q2bVarArr[i] = q2bVar;
            }
        }
        return q2bVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0050 -> B:17:0x0053). Please report as a decompilation issue!!! */
    public static void c() {
        boolean z;
        if (h) {
            return;
        }
        h = true;
        Context context = a.b;
        try {
            z = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        } catch (Exception unused) {
            z = false;
        }
        if (z) {
            try {
                ud.w(context, new ts((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
            } catch (Throwable th) {
                pj4.g(th, true);
            }
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager != null) {
                    p2b p2bVar = new p2b();
                    p2bVar.a = true;
                    if (Build.VERSION.SDK_INT >= 30) {
                        subscriptionManager.addOnSubscriptionsChangedListener(context.getMainExecutor(), p2bVar);
                    } else {
                        subscriptionManager.addOnSubscriptionsChangedListener(p2bVar);
                    }
                }
            } catch (Throwable th2) {
                pj4.g(th2, true);
            }
        }
    }

    public final TL_account.inputSimBindDiagnosticEvent a(String str) {
        int i;
        Context context = a.b;
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = new TL_account.inputSimBindDiagnosticEvent();
        inputsimbinddiagnosticevent.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        inputsimbinddiagnosticevent.trigger = str;
        String str2 = "other";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
            NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
            if (networkCapabilities == null) {
                str2 = "offline";
            } else if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3)) {
                str2 = "wifi";
            } else if (networkCapabilities.hasTransport(0)) {
                str2 = "cellular";
            }
        } catch (Throwable unused) {
        }
        inputsimbinddiagnosticevent.network = str2;
        inputsimbinddiagnosticevent.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        zc8 d = t2b.d(context);
        int[] iArr = new int[1];
        inputsimbinddiagnosticevent.subscriptions = t2b.e(context, iArr);
        inputsimbinddiagnosticevent.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        inputsimbinddiagnosticevent.active_subscription_count = iArr[0];
        inputsimbinddiagnosticevent.flags |= 10;
        byte b = d.b;
        inputsimbinddiagnosticevent.sim_present = b == 1;
        if (b == 1) {
            TL_account.inputSimInfo inputsiminfo = new TL_account.inputSimInfo();
            int[] iArr2 = (int[]) d.c;
            if (iArr2.length == 1) {
                inputsiminfo.subscription_id = iArr2[0];
                inputsiminfo.flags |= 1;
            } else if (iArr2.length > 1) {
                inputsiminfo.ambiguous = true;
            }
            String str3 = (String) d.e;
            inputsiminfo.carrier = str3;
            inputsimbinddiagnosticevent.sim = ((inputsiminfo.flags & 1) == 0 && !inputsiminfo.ambiguous && TextUtils.isEmpty(str3)) ? null : inputsiminfo;
        }
        if (this.b != null && (i = this.c) > 0) {
            inputsimbinddiagnosticevent.cached_state_age_seconds = Math.max(0, Math.min(31536000, inputsimbinddiagnosticevent.client_date - i));
            inputsimbinddiagnosticevent.flags |= 512;
        }
        return inputsimbinddiagnosticevent;
    }

    public final void d(TL_account.updateSimBindState updatesimbindstate) {
        if (updatesimbindstate.state == null) {
            return;
        }
        Utilities.d.b(new gka((Object) this, (Object) updatesimbindstate, (byte) 17));
    }
}
