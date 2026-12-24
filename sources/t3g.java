// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t3g extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ al0 c;

    public t3g(al0 al0Var, boolean z) {
        this.c = al0Var;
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
        t3g t3gVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    t3gVar = this;
                    context.registerReceiver(t3gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    t3gVar = this;
                    context.registerReceiver(t3gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                t3gVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, bl0 bl0Var, int i, rcf rcfVar, long j, boolean z) {
        dqe b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            al0 al0Var = this.c;
            if (byteArray == null) {
                ((s8b) al0Var.d).L(pbe.b(23, i, bl0Var, null, rcfVar), j, z);
                return;
            }
            s8b s8bVar = (s8b) al0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = dqe.a;
            synchronized (dqe.class) {
                try {
                    int i3 = dqe.a;
                    x2f x2fVar = x2f.c;
                    b = gse.b();
                    int i4 = dqe.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            s8bVar.L(t9f.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            o9e.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        rcf rcfVar;
        bl0 e;
        long j;
        ArrayList arrayList;
        bl0 bl0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        rcf rcfVar2 = rcf.d;
        rcf rcfVar3 = rcf.c;
        rcf rcfVar4 = rcf.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                rcfVar = rcfVar3;
            }
            rcfVar = rcf.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                rcfVar = rcfVar4;
            }
            rcfVar = rcf.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                rcfVar = rcfVar2;
            }
            rcfVar = rcf.b;
        }
        int i = (rcfVar.equals(rcfVar2) || rcfVar.equals(rcfVar4)) ? 2 : rcfVar.equals(rcfVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        al0 al0Var = this.c;
        if (extras == null) {
            o9e.h("BillingBroadcastManager", "Bundle is null.");
            s8b s8bVar = (s8b) al0Var.d;
            bl0 bl0Var2 = hce.f;
            s8bVar.J(pbe.b(11, i, bl0Var2, null, rcfVar));
            yk0 yk0Var = (yk0) al0Var.c;
            if (yk0Var != null) {
                yk0Var.m(bl0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = o9e.a;
            g1 a = bl0.a();
            a.a = o9e.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                o9e.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    o9e.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = o9e.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    o9e.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = o9e.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = o9e.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!rcfVar.equals(rcfVar3) && !rcfVar.equals(rcfVar2)) {
            if (rcfVar.equals(rcfVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, rcfVar, j2, z);
                    yk0 yk0Var2 = (yk0) al0Var.c;
                    j7e j7eVar = v7e.b;
                    yk0Var2.m(e, eae.e, null);
                    return;
                }
                al0Var.getClass();
                o9e.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                s8b s8bVar2 = (s8b) al0Var.d;
                bl0 bl0Var3 = hce.f;
                s8bVar2.L(pbe.b(77, i, bl0Var3, null, rcfVar), j2, z);
                yk0 yk0Var3 = (yk0) al0Var.c;
                j7e j7eVar2 = v7e.b;
                yk0Var3.m(bl0Var3, eae.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = o9e.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                o9e.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    s8b s8bVar3 = (s8b) al0Var.d;
                    taf c = pbe.c(i, rcfVar);
                    s8bVar3.getClass();
                    try {
                        baf bafVar = (baf) c.g();
                        tff tffVar = (tff) c.n().g();
                        tffVar.b();
                        tgf.n((tgf) tffVar.b, z);
                        bafVar.b();
                        taf.p((taf) bafVar.b, (tgf) tffVar.a());
                        taf tafVar = (taf) bafVar.a();
                        zdf zdfVar = (zdf) s8bVar3.b;
                        if (j2 != j) {
                            odf odfVar = (odf) zdfVar.g();
                            odfVar.b();
                            zdf.r((zdf) odfVar.b, j2);
                            zdfVar = (zdf) odfVar.a();
                        }
                        s8bVar3.R(tafVar, zdfVar);
                    } catch (Throwable th) {
                        o9e.i("BillingLogger", "Unable to log.", th);
                    }
                    bl0Var = e;
                } else {
                    bl0Var = e;
                    c(extras, bl0Var, i, rcfVar, j2, z);
                }
                ((yk0) al0Var.c).m(bl0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            o9e.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = o9e.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((yk0) al0Var.c).m(bl0Var, arrayList, null);
    }
}
