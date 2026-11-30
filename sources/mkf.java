// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mkf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ fi0 c;

    public mkf(fi0 fi0Var, boolean z) {
        this.c = fi0Var;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        if (!this.a) {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter) {
        mkf mkfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    mkfVar = this;
                    context.registerReceiver(mkfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    mkfVar = this;
                    context.registerReceiver(mkfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                mkfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, gi0 gi0Var, int i, kte kteVar, long j, boolean z) {
        t6e c;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            fi0 fi0Var = this.c;
            if (byteArray == null) {
                ((ylc) fi0Var.d).k(esd.b(23, i, gi0Var, null, kteVar), j, z);
                return;
            }
            ylc ylcVar = (ylc) fi0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = t6e.a;
            synchronized (t6e.class) {
                try {
                    int i3 = t6e.a;
                    pje pjeVar = pje.c;
                    c = x8e.c();
                    int i4 = t6e.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ylcVar.k(lqe.n(byteArray2, c), j, z);
        } catch (Throwable unused) {
            dqd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        kte kteVar;
        gi0 e;
        long j;
        ArrayList arrayList;
        gi0 gi0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        kte kteVar2 = kte.d;
        kte kteVar3 = kte.c;
        kte kteVar4 = kte.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                kteVar = kteVar3;
            }
            kteVar = kte.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                kteVar = kteVar4;
            }
            kteVar = kte.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                kteVar = kteVar2;
            }
            kteVar = kte.b;
        }
        int i = (kteVar.equals(kteVar2) || kteVar.equals(kteVar4)) ? 2 : kteVar.equals(kteVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        fi0 fi0Var = this.c;
        if (extras == null) {
            dqd.h("BillingBroadcastManager", "Bundle is null.");
            ylc ylcVar = (ylc) fi0Var.d;
            gi0 gi0Var2 = wsd.f;
            ylcVar.i(esd.b(11, i, gi0Var2, null, kteVar));
            di0 di0Var = (di0) fi0Var.c;
            if (di0Var != null) {
                di0Var.m(gi0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = dqd.a;
            h1 a = gi0.a();
            a.a = dqd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                dqd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    dqd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = dqd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    dqd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = dqd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = dqd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!kteVar.equals(kteVar3) && !kteVar.equals(kteVar2)) {
            if (kteVar.equals(kteVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, kteVar, j2, z);
                    di0 di0Var2 = (di0) fi0Var.c;
                    ynd yndVar = kod.b;
                    di0Var2.m(e, tqd.e, null);
                    return;
                }
                fi0Var.getClass();
                dqd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                ylc ylcVar2 = (ylc) fi0Var.d;
                gi0 gi0Var3 = wsd.f;
                ylcVar2.k(esd.b(77, i, gi0Var3, null, kteVar), j2, z);
                di0 di0Var3 = (di0) fi0Var.c;
                ynd yndVar2 = kod.b;
                di0Var3.m(gi0Var3, tqd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = dqd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                dqd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    ylc ylcVar3 = (ylc) fi0Var.d;
                    lre c = esd.c(i, kteVar);
                    ylcVar3.getClass();
                    try {
                        tqe tqeVar = (tqe) c.g();
                        mwe mweVar = (mwe) c.n().g();
                        mweVar.b();
                        mxe.n((mxe) mweVar.b, z);
                        tqeVar.b();
                        lre.p((lre) tqeVar.b, (mxe) mweVar.a());
                        lre lreVar = (lre) tqeVar.a();
                        sue sueVar = (sue) ylcVar3.b;
                        if (j2 != j) {
                            hue hueVar = (hue) sueVar.g();
                            hueVar.b();
                            sue.r((sue) hueVar.b, j2);
                            sueVar = (sue) hueVar.a();
                        }
                        ylcVar3.s(lreVar, sueVar);
                    } catch (Throwable th) {
                        dqd.i("BillingLogger", "Unable to log.", th);
                    }
                    gi0Var = e;
                } else {
                    gi0Var = e;
                    c(extras, gi0Var, i, kteVar, j2, z);
                }
                ((di0) fi0Var.c).m(gi0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            dqd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = dqd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((di0) fi0Var.c).m(gi0Var, arrayList, null);
    }
}
