// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nqf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ pj0 c;

    public nqf(pj0 pj0Var, boolean z) {
        this.c = pj0Var;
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
        nqf nqfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    nqfVar = this;
                    context.registerReceiver(nqfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    nqfVar = this;
                    context.registerReceiver(nqfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                nqfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, qj0 qj0Var, int i, jze jzeVar, long j, boolean z) {
        uce b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            pj0 pj0Var = this.c;
            if (byteArray == null) {
                ((bza) pj0Var.d).C(gyd.b(23, i, qj0Var, null, jzeVar), j, z);
                return;
            }
            bza bzaVar = (bza) pj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = uce.a;
            synchronized (uce.class) {
                try {
                    int i3 = uce.a;
                    ppe ppeVar = ppe.c;
                    b = xee.b();
                    int i4 = uce.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            bzaVar.C(lwe.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            ewd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        jze jzeVar;
        qj0 e;
        long j;
        ArrayList arrayList;
        qj0 qj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        jze jzeVar2 = jze.d;
        jze jzeVar3 = jze.c;
        jze jzeVar4 = jze.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                jzeVar = jzeVar3;
            }
            jzeVar = jze.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                jzeVar = jzeVar4;
            }
            jzeVar = jze.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                jzeVar = jzeVar2;
            }
            jzeVar = jze.b;
        }
        int i = (jzeVar.equals(jzeVar2) || jzeVar.equals(jzeVar4)) ? 2 : jzeVar.equals(jzeVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        pj0 pj0Var = this.c;
        if (extras == null) {
            ewd.h("BillingBroadcastManager", "Bundle is null.");
            bza bzaVar = (bza) pj0Var.d;
            qj0 qj0Var2 = yyd.f;
            bzaVar.z(gyd.b(11, i, qj0Var2, null, jzeVar));
            mj0 mj0Var = (mj0) pj0Var.c;
            if (mj0Var != null) {
                mj0Var.m(qj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = ewd.a;
            h1 a = qj0.a();
            a.a = ewd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                ewd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    ewd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = ewd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    ewd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = ewd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = ewd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!jzeVar.equals(jzeVar3) && !jzeVar.equals(jzeVar2)) {
            if (jzeVar.equals(jzeVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, jzeVar, j2, z);
                    mj0 mj0Var2 = (mj0) pj0Var.c;
                    aud audVar = mud.b;
                    mj0Var2.m(e, uwd.e, null);
                    return;
                }
                pj0Var.getClass();
                ewd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                bza bzaVar2 = (bza) pj0Var.d;
                qj0 qj0Var3 = yyd.f;
                bzaVar2.C(gyd.b(77, i, qj0Var3, null, jzeVar), j2, z);
                mj0 mj0Var3 = (mj0) pj0Var.c;
                aud audVar2 = mud.b;
                mj0Var3.m(qj0Var3, uwd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = ewd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                ewd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    bza bzaVar3 = (bza) pj0Var.d;
                    lxe c = gyd.c(i, jzeVar);
                    bzaVar3.getClass();
                    try {
                        twe tweVar = (twe) c.g();
                        l2f l2fVar = (l2f) c.n().g();
                        l2fVar.b();
                        l3f.n((l3f) l2fVar.b, z);
                        tweVar.b();
                        lxe.p((lxe) tweVar.b, (l3f) l2fVar.a());
                        lxe lxeVar = (lxe) tweVar.a();
                        r0f r0fVar = (r0f) bzaVar3.b;
                        if (j2 != j) {
                            g0f g0fVar = (g0f) r0fVar.g();
                            g0fVar.b();
                            r0f.r((r0f) g0fVar.b, j2);
                            r0fVar = (r0f) g0fVar.a();
                        }
                        bzaVar3.S(lxeVar, r0fVar);
                    } catch (Throwable th) {
                        ewd.i("BillingLogger", "Unable to log.", th);
                    }
                    qj0Var = e;
                } else {
                    qj0Var = e;
                    c(extras, qj0Var, i, jzeVar, j2, z);
                }
                ((mj0) pj0Var.c).m(qj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            ewd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = ewd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((mj0) pj0Var.c).m(qj0Var, arrayList, null);
    }
}
