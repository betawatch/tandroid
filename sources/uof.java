// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uof extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ pj0 c;

    public uof(pj0 pj0Var, boolean z) {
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
        uof uofVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    uofVar = this;
                    context.registerReceiver(uofVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    uofVar = this;
                    context.registerReceiver(uofVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                uofVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, qj0 qj0Var, int i, qxe qxeVar, long j, boolean z) {
        cbe b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            pj0 pj0Var = this.c;
            if (byteArray == null) {
                ((qec) pj0Var.d).D(owd.b(23, i, qj0Var, null, qxeVar), j, z);
                return;
            }
            qec qecVar = (qec) pj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = cbe.a;
            synchronized (cbe.class) {
                try {
                    int i3 = cbe.a;
                    wne wneVar = wne.c;
                    b = fde.b();
                    int i4 = cbe.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            qecVar.D(sue.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            nud.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        qxe qxeVar;
        qj0 e;
        long j;
        ArrayList arrayList;
        qj0 qj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        qxe qxeVar2 = qxe.d;
        qxe qxeVar3 = qxe.c;
        qxe qxeVar4 = qxe.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                qxeVar = qxeVar3;
            }
            qxeVar = qxe.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                qxeVar = qxeVar4;
            }
            qxeVar = qxe.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                qxeVar = qxeVar2;
            }
            qxeVar = qxe.b;
        }
        int i = (qxeVar.equals(qxeVar2) || qxeVar.equals(qxeVar4)) ? 2 : qxeVar.equals(qxeVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        pj0 pj0Var = this.c;
        if (extras == null) {
            nud.h("BillingBroadcastManager", "Bundle is null.");
            qec qecVar = (qec) pj0Var.d;
            qj0 qj0Var2 = gxd.f;
            qecVar.B(owd.b(11, i, qj0Var2, null, qxeVar));
            mj0 mj0Var = (mj0) pj0Var.c;
            if (mj0Var != null) {
                mj0Var.m(qj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = nud.a;
            h1 a = qj0.a();
            a.a = nud.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                nud.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    nud.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = nud.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    nud.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = nud.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = nud.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!qxeVar.equals(qxeVar3) && !qxeVar.equals(qxeVar2)) {
            if (qxeVar.equals(qxeVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, qxeVar, j2, z);
                    mj0 mj0Var2 = (mj0) pj0Var.c;
                    jsd jsdVar = vsd.b;
                    mj0Var2.m(e, dvd.e, null);
                    return;
                }
                pj0Var.getClass();
                nud.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                qec qecVar2 = (qec) pj0Var.d;
                qj0 qj0Var3 = gxd.f;
                qecVar2.D(owd.b(77, i, qj0Var3, null, qxeVar), j2, z);
                mj0 mj0Var3 = (mj0) pj0Var.c;
                jsd jsdVar2 = vsd.b;
                mj0Var3.m(qj0Var3, dvd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = nud.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                nud.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    qec qecVar3 = (qec) pj0Var.d;
                    sve c = owd.c(i, qxeVar);
                    qecVar3.getClass();
                    try {
                        ave aveVar = (ave) c.g();
                        s0f s0fVar = (s0f) c.n().g();
                        s0fVar.b();
                        s1f.n((s1f) s0fVar.b, z);
                        aveVar.b();
                        sve.p((sve) aveVar.b, (s1f) s0fVar.a());
                        sve sveVar = (sve) aveVar.a();
                        yye yyeVar = (yye) qecVar3.b;
                        if (j2 != j) {
                            nye nyeVar = (nye) yyeVar.g();
                            nyeVar.b();
                            yye.r((yye) nyeVar.b, j2);
                            yyeVar = (yye) nyeVar.a();
                        }
                        qecVar3.K(sveVar, yyeVar);
                    } catch (Throwable th) {
                        nud.i("BillingLogger", "Unable to log.", th);
                    }
                    qj0Var = e;
                } else {
                    qj0Var = e;
                    c(extras, qj0Var, i, qxeVar, j2, z);
                }
                ((mj0) pj0Var.c).m(qj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            nud.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = nud.j(stringArrayList.get(i3), stringArrayList2.get(i3));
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
