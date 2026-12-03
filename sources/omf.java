// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class omf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ dj0 c;

    public omf(dj0 dj0Var, boolean z) {
        this.c = dj0Var;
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
        omf omfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    omfVar = this;
                    context.registerReceiver(omfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    omfVar = this;
                    context.registerReceiver(omfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                omfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, ej0 ej0Var, int i, kve kveVar, long j, boolean z) {
        v8e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            dj0 dj0Var = this.c;
            if (byteArray == null) {
                ((pib) dj0Var.d).A(hud.b(23, i, ej0Var, null, kveVar), j, z);
                return;
            }
            pib pibVar = (pib) dj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = v8e.a;
            synchronized (v8e.class) {
                try {
                    int i3 = v8e.a;
                    qle qleVar = qle.c;
                    b = yae.b();
                    int i4 = v8e.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            pibVar.A(mse.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            gsd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        kve kveVar;
        ej0 e;
        long j;
        ArrayList arrayList;
        ej0 ej0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        kve kveVar2 = kve.d;
        kve kveVar3 = kve.c;
        kve kveVar4 = kve.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                kveVar = kveVar3;
            }
            kveVar = kve.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                kveVar = kveVar4;
            }
            kveVar = kve.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                kveVar = kveVar2;
            }
            kveVar = kve.b;
        }
        int i = (kveVar.equals(kveVar2) || kveVar.equals(kveVar4)) ? 2 : kveVar.equals(kveVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        dj0 dj0Var = this.c;
        if (extras == null) {
            gsd.h("BillingBroadcastManager", "Bundle is null.");
            pib pibVar = (pib) dj0Var.d;
            ej0 ej0Var2 = zud.f;
            pibVar.y(hud.b(11, i, ej0Var2, null, kveVar));
            aj0 aj0Var = (aj0) dj0Var.c;
            if (aj0Var != null) {
                aj0Var.m(ej0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = gsd.a;
            h1 a = ej0.a();
            a.a = gsd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                gsd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    gsd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = gsd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    gsd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = gsd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = gsd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!kveVar.equals(kveVar3) && !kveVar.equals(kveVar2)) {
            if (kveVar.equals(kveVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, kveVar, j2, z);
                    aj0 aj0Var2 = (aj0) dj0Var.c;
                    cqd cqdVar = oqd.b;
                    aj0Var2.m(e, wsd.e, null);
                    return;
                }
                dj0Var.getClass();
                gsd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                pib pibVar2 = (pib) dj0Var.d;
                ej0 ej0Var3 = zud.f;
                pibVar2.A(hud.b(77, i, ej0Var3, null, kveVar), j2, z);
                aj0 aj0Var3 = (aj0) dj0Var.c;
                cqd cqdVar2 = oqd.b;
                aj0Var3.m(ej0Var3, wsd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = gsd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                gsd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    pib pibVar3 = (pib) dj0Var.d;
                    mte c = hud.c(i, kveVar);
                    pibVar3.getClass();
                    try {
                        use useVar = (use) c.g();
                        mye myeVar = (mye) c.n().g();
                        myeVar.b();
                        mze.n((mze) myeVar.b, z);
                        useVar.b();
                        mte.p((mte) useVar.b, (mze) myeVar.a());
                        mte mteVar = (mte) useVar.a();
                        swe sweVar = (swe) pibVar3.b;
                        if (j2 != j) {
                            hwe hweVar = (hwe) sweVar.g();
                            hweVar.b();
                            swe.r((swe) hweVar.b, j2);
                            sweVar = (swe) hweVar.a();
                        }
                        pibVar3.J(mteVar, sweVar);
                    } catch (Throwable th) {
                        gsd.i("BillingLogger", "Unable to log.", th);
                    }
                    ej0Var = e;
                } else {
                    ej0Var = e;
                    c(extras, ej0Var, i, kveVar, j2, z);
                }
                ((aj0) dj0Var.c).m(ej0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            gsd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = gsd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((aj0) dj0Var.c).m(ej0Var, arrayList, null);
    }
}
