// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jof extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ jj0 c;

    public jof(jj0 jj0Var, boolean z) {
        this.c = jj0Var;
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
        jof jofVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    jofVar = this;
                    context.registerReceiver(jofVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    jofVar = this;
                    context.registerReceiver(jofVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                jofVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, kj0 kj0Var, int i, fxe fxeVar, long j, boolean z) {
        qae b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            jj0 jj0Var = this.c;
            if (byteArray == null) {
                ((bec) jj0Var.d).B(cwd.b(23, i, kj0Var, null, fxeVar), j, z);
                return;
            }
            bec becVar = (bec) jj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = qae.a;
            synchronized (qae.class) {
                try {
                    int i3 = qae.a;
                    lne lneVar = lne.c;
                    b = tce.b();
                    int i4 = qae.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            becVar.B(hue.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            bud.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        fxe fxeVar;
        kj0 e;
        long j;
        ArrayList arrayList;
        kj0 kj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        fxe fxeVar2 = fxe.d;
        fxe fxeVar3 = fxe.c;
        fxe fxeVar4 = fxe.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                fxeVar = fxeVar3;
            }
            fxeVar = fxe.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                fxeVar = fxeVar4;
            }
            fxeVar = fxe.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                fxeVar = fxeVar2;
            }
            fxeVar = fxe.b;
        }
        int i = (fxeVar.equals(fxeVar2) || fxeVar.equals(fxeVar4)) ? 2 : fxeVar.equals(fxeVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        jj0 jj0Var = this.c;
        if (extras == null) {
            bud.h("BillingBroadcastManager", "Bundle is null.");
            bec becVar = (bec) jj0Var.d;
            kj0 kj0Var2 = uwd.f;
            becVar.z(cwd.b(11, i, kj0Var2, null, fxeVar));
            gj0 gj0Var = (gj0) jj0Var.c;
            if (gj0Var != null) {
                gj0Var.m(kj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = bud.a;
            h1 a = kj0.a();
            a.a = bud.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                bud.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    bud.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = bud.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    bud.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = bud.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = bud.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!fxeVar.equals(fxeVar3) && !fxeVar.equals(fxeVar2)) {
            if (fxeVar.equals(fxeVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, fxeVar, j2, z);
                    gj0 gj0Var2 = (gj0) jj0Var.c;
                    xrd xrdVar = jsd.b;
                    gj0Var2.m(e, rud.e, null);
                    return;
                }
                jj0Var.getClass();
                bud.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                bec becVar2 = (bec) jj0Var.d;
                kj0 kj0Var3 = uwd.f;
                becVar2.B(cwd.b(77, i, kj0Var3, null, fxeVar), j2, z);
                gj0 gj0Var3 = (gj0) jj0Var.c;
                xrd xrdVar2 = jsd.b;
                gj0Var3.m(kj0Var3, rud.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = bud.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                bud.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    bec becVar3 = (bec) jj0Var.d;
                    hve c = cwd.c(i, fxeVar);
                    becVar3.getClass();
                    try {
                        pue pueVar = (pue) c.g();
                        h0f h0fVar = (h0f) c.n().g();
                        h0fVar.b();
                        h1f.n((h1f) h0fVar.b, z);
                        pueVar.b();
                        hve.p((hve) pueVar.b, (h1f) h0fVar.a());
                        hve hveVar = (hve) pueVar.a();
                        nye nyeVar = (nye) becVar3.b;
                        if (j2 != j) {
                            cye cyeVar = (cye) nyeVar.g();
                            cyeVar.b();
                            nye.r((nye) cyeVar.b, j2);
                            nyeVar = (nye) cyeVar.a();
                        }
                        becVar3.H(hveVar, nyeVar);
                    } catch (Throwable th) {
                        bud.i("BillingLogger", "Unable to log.", th);
                    }
                    kj0Var = e;
                } else {
                    kj0Var = e;
                    c(extras, kj0Var, i, fxeVar, j2, z);
                }
                ((gj0) jj0Var.c).m(kj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            bud.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = bud.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((gj0) jj0Var.c).m(kj0Var, arrayList, null);
    }
}
