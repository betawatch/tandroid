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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class esa extends pg0 {
    public static final esa[] e = new esa[4];
    public static volatile long f;
    public static volatile boolean h;
    public final gsa a;
    public volatile TL_account.simBindState b;
    public int c;
    public csa d;

    public esa(int i) {
        super(i);
        this.a = new gsa(i);
    }

    public static esa b(int i) {
        esa esaVar;
        esa[] esaVarArr = e;
        esa esaVar2 = esaVarArr[i];
        if (esaVar2 != null) {
            return esaVar2;
        }
        synchronized (esa.class) {
            esaVar = esaVarArr[i];
            if (esaVar == null) {
                esaVar = new esa(i);
                esaVarArr[i] = esaVar;
            }
        }
        return esaVar;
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
                es.n(context, new gs((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
            } catch (Throwable th) {
                ef4.g(th, true);
            }
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager != null) {
                    dsa dsaVar = new dsa();
                    dsaVar.a = true;
                    if (Build.VERSION.SDK_INT >= 30) {
                        subscriptionManager.addOnSubscriptionsChangedListener(context.getMainExecutor(), dsaVar);
                    } else {
                        subscriptionManager.addOnSubscriptionsChangedListener(dsaVar);
                    }
                }
            } catch (Throwable th2) {
                ef4.g(th2, true);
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
        b48 d = hsa.d(context);
        int[] iArr = new int[1];
        inputsimbinddiagnosticevent.subscriptions = hsa.e(context, iArr);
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
        Utilities.d.b(new r3a((Object) this, (Object) updatesimbindstate, (byte) 24));
    }
}
