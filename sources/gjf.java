// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gjf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ fj0 c;

    public gjf(fj0 fj0Var, boolean z) {
        this.c = fj0Var;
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
        gjf gjfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    gjfVar = this;
                    context.registerReceiver(gjfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    gjfVar = this;
                    context.registerReceiver(gjfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                gjfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, gj0 gj0Var, int i, dse dseVar, long j, boolean z) {
        n5e d;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            fj0 fj0Var = this.c;
            if (byteArray == null) {
                ((nmb) fj0Var.d).v(yqd.b(23, i, gj0Var, null, dseVar), j, z);
                return;
            }
            nmb nmbVar = (nmb) fj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = n5e.a;
            synchronized (n5e.class) {
                try {
                    int i3 = n5e.a;
                    jie jieVar = jie.c;
                    d = r7e.d();
                    int i4 = n5e.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            nmbVar.v(fpe.n(byteArray2, d), j, z);
        } catch (Throwable unused) {
            xod.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        dse dseVar;
        gj0 e;
        long j;
        ArrayList arrayList;
        gj0 gj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        dse dseVar2 = dse.d;
        dse dseVar3 = dse.c;
        dse dseVar4 = dse.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                dseVar = dseVar3;
            }
            dseVar = dse.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                dseVar = dseVar4;
            }
            dseVar = dse.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                dseVar = dseVar2;
            }
            dseVar = dse.b;
        }
        int i = (dseVar.equals(dseVar2) || dseVar.equals(dseVar4)) ? 2 : dseVar.equals(dseVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        fj0 fj0Var = this.c;
        if (extras == null) {
            xod.h("BillingBroadcastManager", "Bundle is null.");
            nmb nmbVar = (nmb) fj0Var.d;
            gj0 gj0Var2 = qrd.f;
            nmbVar.r(yqd.b(11, i, gj0Var2, null, dseVar));
            dj0 dj0Var = (dj0) fj0Var.c;
            if (dj0Var != null) {
                dj0Var.m(gj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = xod.a;
            h1 a = gj0.a();
            a.a = xod.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                xod.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    xod.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = xod.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    xod.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = xod.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = xod.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!dseVar.equals(dseVar3) && !dseVar.equals(dseVar2)) {
            if (dseVar.equals(dseVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, dseVar, j2, z);
                    dj0 dj0Var2 = (dj0) fj0Var.c;
                    smd smdVar = end.b;
                    dj0Var2.m(e, npd.e, null);
                    return;
                }
                fj0Var.getClass();
                xod.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                nmb nmbVar2 = (nmb) fj0Var.d;
                gj0 gj0Var3 = qrd.f;
                nmbVar2.v(yqd.b(77, i, gj0Var3, null, dseVar), j2, z);
                dj0 dj0Var3 = (dj0) fj0Var.c;
                smd smdVar2 = end.b;
                dj0Var3.m(gj0Var3, npd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = xod.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                xod.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    nmb nmbVar3 = (nmb) fj0Var.d;
                    fqe c = yqd.c(i, dseVar);
                    nmbVar3.getClass();
                    try {
                        npe npeVar = (npe) c.g();
                        fve fveVar = (fve) c.n().g();
                        fveVar.b();
                        fwe.n((fwe) fveVar.b, z);
                        npeVar.b();
                        fqe.p((fqe) npeVar.b, (fwe) fveVar.a());
                        fqe fqeVar = (fqe) npeVar.a();
                        lte lteVar = (lte) nmbVar3.b;
                        if (j2 != j) {
                            ate ateVar = (ate) lteVar.g();
                            ateVar.b();
                            lte.r((lte) ateVar.b, j2);
                            lteVar = (lte) ateVar.a();
                        }
                        nmbVar3.I(fqeVar, lteVar);
                    } catch (Throwable th) {
                        xod.i("BillingLogger", "Unable to log.", th);
                    }
                    gj0Var = e;
                } else {
                    gj0Var = e;
                    c(extras, gj0Var, i, dseVar, j2, z);
                }
                ((dj0) fj0Var.c).m(gj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            xod.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = xod.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((dj0) fj0Var.c).m(gj0Var, arrayList, null);
    }
}
