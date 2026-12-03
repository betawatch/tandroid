// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pmf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ dj0 c;

    public pmf(dj0 dj0Var, boolean z) {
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
        pmf pmfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    pmfVar = this;
                    context.registerReceiver(pmfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    pmfVar = this;
                    context.registerReceiver(pmfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                pmfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, ej0 ej0Var, int i, lve lveVar, long j, boolean z) {
        w8e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            dj0 dj0Var = this.c;
            if (byteArray == null) {
                ((qib) dj0Var.d).A(iud.b(23, i, ej0Var, null, lveVar), j, z);
                return;
            }
            qib qibVar = (qib) dj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = w8e.a;
            synchronized (w8e.class) {
                try {
                    int i3 = w8e.a;
                    rle rleVar = rle.c;
                    b = zae.b();
                    int i4 = w8e.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            qibVar.A(nse.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            hsd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        lve lveVar;
        ej0 e;
        long j;
        ArrayList arrayList;
        ej0 ej0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        lve lveVar2 = lve.d;
        lve lveVar3 = lve.c;
        lve lveVar4 = lve.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                lveVar = lveVar3;
            }
            lveVar = lve.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                lveVar = lveVar4;
            }
            lveVar = lve.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                lveVar = lveVar2;
            }
            lveVar = lve.b;
        }
        int i = (lveVar.equals(lveVar2) || lveVar.equals(lveVar4)) ? 2 : lveVar.equals(lveVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        dj0 dj0Var = this.c;
        if (extras == null) {
            hsd.h("BillingBroadcastManager", "Bundle is null.");
            qib qibVar = (qib) dj0Var.d;
            ej0 ej0Var2 = avd.f;
            qibVar.y(iud.b(11, i, ej0Var2, null, lveVar));
            aj0 aj0Var = (aj0) dj0Var.c;
            if (aj0Var != null) {
                aj0Var.m(ej0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = hsd.a;
            h1 a = ej0.a();
            a.a = hsd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                hsd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    hsd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = hsd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    hsd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = hsd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = hsd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!lveVar.equals(lveVar3) && !lveVar.equals(lveVar2)) {
            if (lveVar.equals(lveVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, lveVar, j2, z);
                    aj0 aj0Var2 = (aj0) dj0Var.c;
                    dqd dqdVar = pqd.b;
                    aj0Var2.m(e, xsd.e, null);
                    return;
                }
                dj0Var.getClass();
                hsd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                qib qibVar2 = (qib) dj0Var.d;
                ej0 ej0Var3 = avd.f;
                qibVar2.A(iud.b(77, i, ej0Var3, null, lveVar), j2, z);
                aj0 aj0Var3 = (aj0) dj0Var.c;
                dqd dqdVar2 = pqd.b;
                aj0Var3.m(ej0Var3, xsd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = hsd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                hsd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    qib qibVar3 = (qib) dj0Var.d;
                    nte c = iud.c(i, lveVar);
                    qibVar3.getClass();
                    try {
                        vse vseVar = (vse) c.g();
                        nye nyeVar = (nye) c.n().g();
                        nyeVar.b();
                        nze.n((nze) nyeVar.b, z);
                        vseVar.b();
                        nte.p((nte) vseVar.b, (nze) nyeVar.a());
                        nte nteVar = (nte) vseVar.a();
                        twe tweVar = (twe) qibVar3.b;
                        if (j2 != j) {
                            iwe iweVar = (iwe) tweVar.g();
                            iweVar.b();
                            twe.r((twe) iweVar.b, j2);
                            tweVar = (twe) iweVar.a();
                        }
                        qibVar3.J(nteVar, tweVar);
                    } catch (Throwable th) {
                        hsd.i("BillingLogger", "Unable to log.", th);
                    }
                    ej0Var = e;
                } else {
                    ej0Var = e;
                    c(extras, ej0Var, i, lveVar, j2, z);
                }
                ((aj0) dj0Var.c).m(ej0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            hsd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = hsd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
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
