// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k2g extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ al0 c;

    public k2g(al0 al0Var, boolean z) {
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
        k2g k2gVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    k2gVar = this;
                    context.registerReceiver(k2gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    k2gVar = this;
                    context.registerReceiver(k2gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                k2gVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, bl0 bl0Var, int i, ibf ibfVar, long j, boolean z) {
        uoe b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            al0 al0Var = this.c;
            if (byteArray == null) {
                ((t7b) al0Var.d).L(hae.b(23, i, bl0Var, null, ibfVar), j, z);
                return;
            }
            t7b t7bVar = (t7b) al0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = uoe.a;
            synchronized (uoe.class) {
                try {
                    int i3 = uoe.a;
                    o1f o1fVar = o1f.c;
                    b = xqe.b();
                    int i4 = uoe.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            t7bVar.L(k8f.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            f8e.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        ibf ibfVar;
        bl0 e;
        long j;
        ArrayList arrayList;
        bl0 bl0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        ibf ibfVar2 = ibf.d;
        ibf ibfVar3 = ibf.c;
        ibf ibfVar4 = ibf.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                ibfVar = ibfVar3;
            }
            ibfVar = ibf.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                ibfVar = ibfVar4;
            }
            ibfVar = ibf.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                ibfVar = ibfVar2;
            }
            ibfVar = ibf.b;
        }
        int i = (ibfVar.equals(ibfVar2) || ibfVar.equals(ibfVar4)) ? 2 : ibfVar.equals(ibfVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        al0 al0Var = this.c;
        if (extras == null) {
            f8e.h("BillingBroadcastManager", "Bundle is null.");
            t7b t7bVar = (t7b) al0Var.d;
            bl0 bl0Var2 = zae.f;
            t7bVar.J(hae.b(11, i, bl0Var2, null, ibfVar));
            yk0 yk0Var = (yk0) al0Var.c;
            if (yk0Var != null) {
                yk0Var.m(bl0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = f8e.a;
            g1 a = bl0.a();
            a.a = f8e.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                f8e.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    f8e.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = f8e.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    f8e.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = f8e.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = f8e.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!ibfVar.equals(ibfVar3) && !ibfVar.equals(ibfVar2)) {
            if (ibfVar.equals(ibfVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, ibfVar, j2, z);
                    yk0 yk0Var2 = (yk0) al0Var.c;
                    a6e a6eVar = m6e.b;
                    yk0Var2.m(e, v8e.e, null);
                    return;
                }
                al0Var.getClass();
                f8e.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                t7b t7bVar2 = (t7b) al0Var.d;
                bl0 bl0Var3 = zae.f;
                t7bVar2.L(hae.b(77, i, bl0Var3, null, ibfVar), j2, z);
                yk0 yk0Var3 = (yk0) al0Var.c;
                a6e a6eVar2 = m6e.b;
                yk0Var3.m(bl0Var3, v8e.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = f8e.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                f8e.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    t7b t7bVar3 = (t7b) al0Var.d;
                    k9f c = hae.c(i, ibfVar);
                    t7bVar3.getClass();
                    try {
                        s8f s8fVar = (s8f) c.g();
                        kef kefVar = (kef) c.n().g();
                        kefVar.b();
                        kff.n((kff) kefVar.b, z);
                        s8fVar.b();
                        k9f.p((k9f) s8fVar.b, (kff) kefVar.a());
                        k9f k9fVar = (k9f) s8fVar.a();
                        qcf qcfVar = (qcf) t7bVar3.b;
                        if (j2 != j) {
                            fcf fcfVar = (fcf) qcfVar.g();
                            fcfVar.b();
                            qcf.r((qcf) fcfVar.b, j2);
                            qcfVar = (qcf) fcfVar.a();
                        }
                        t7bVar3.R(k9fVar, qcfVar);
                    } catch (Throwable th) {
                        f8e.i("BillingLogger", "Unable to log.", th);
                    }
                    bl0Var = e;
                } else {
                    bl0Var = e;
                    c(extras, bl0Var, i, ibfVar, j2, z);
                }
                ((yk0) al0Var.c).m(bl0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            f8e.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = f8e.j(stringArrayList.get(i3), stringArrayList2.get(i3));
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
