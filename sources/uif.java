// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uif extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ fi0 c;

    public uif(fi0 fi0Var, boolean z) {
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
        uif uifVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    uifVar = this;
                    context.registerReceiver(uifVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    uifVar = this;
                    context.registerReceiver(uifVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                uifVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, gi0 gi0Var, int i, rre rreVar, long j, boolean z) {
        a5e d;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            fi0 fi0Var = this.c;
            if (byteArray == null) {
                ((qkc) fi0Var.d).k(mqd.b(23, i, gi0Var, null, rreVar), j, z);
                return;
            }
            qkc qkcVar = (qkc) fi0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = a5e.a;
            synchronized (a5e.class) {
                try {
                    int i3 = a5e.a;
                    whe wheVar = whe.c;
                    d = d7e.d();
                    int i4 = a5e.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            qkcVar.k(toe.n(byteArray2, d), j, z);
        } catch (Throwable unused) {
            lod.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        rre rreVar;
        gi0 e;
        long j;
        ArrayList arrayList;
        gi0 gi0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        rre rreVar2 = rre.d;
        rre rreVar3 = rre.c;
        rre rreVar4 = rre.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                rreVar = rreVar3;
            }
            rreVar = rre.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                rreVar = rreVar4;
            }
            rreVar = rre.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                rreVar = rreVar2;
            }
            rreVar = rre.b;
        }
        int i = (rreVar.equals(rreVar2) || rreVar.equals(rreVar4)) ? 2 : rreVar.equals(rreVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        fi0 fi0Var = this.c;
        if (extras == null) {
            lod.h("BillingBroadcastManager", "Bundle is null.");
            qkc qkcVar = (qkc) fi0Var.d;
            gi0 gi0Var2 = erd.f;
            qkcVar.h(mqd.b(11, i, gi0Var2, null, rreVar));
            di0 di0Var = (di0) fi0Var.c;
            if (di0Var != null) {
                di0Var.m(gi0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = lod.a;
            h1 a = gi0.a();
            a.a = lod.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                lod.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    lod.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = lod.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    lod.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = lod.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = lod.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!rreVar.equals(rreVar3) && !rreVar.equals(rreVar2)) {
            if (rreVar.equals(rreVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, rreVar, j2, z);
                    di0 di0Var2 = (di0) fi0Var.c;
                    gmd gmdVar = smd.b;
                    di0Var2.m(e, bpd.e, null);
                    return;
                }
                fi0Var.getClass();
                lod.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                qkc qkcVar2 = (qkc) fi0Var.d;
                gi0 gi0Var3 = erd.f;
                qkcVar2.k(mqd.b(77, i, gi0Var3, null, rreVar), j2, z);
                di0 di0Var3 = (di0) fi0Var.c;
                gmd gmdVar2 = smd.b;
                di0Var3.m(gi0Var3, bpd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = lod.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                lod.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    qkc qkcVar3 = (qkc) fi0Var.d;
                    tpe c = mqd.c(i, rreVar);
                    qkcVar3.getClass();
                    try {
                        bpe bpeVar = (bpe) c.g();
                        tue tueVar = (tue) c.n().g();
                        tueVar.b();
                        tve.n((tve) tueVar.b, z);
                        bpeVar.b();
                        tpe.p((tpe) bpeVar.b, (tve) tueVar.a());
                        tpe tpeVar = (tpe) bpeVar.a();
                        zse zseVar = (zse) qkcVar3.b;
                        if (j2 != j) {
                            ose oseVar = (ose) zseVar.g();
                            oseVar.b();
                            zse.r((zse) oseVar.b, j2);
                            zseVar = (zse) oseVar.a();
                        }
                        qkcVar3.r(tpeVar, zseVar);
                    } catch (Throwable th) {
                        lod.i("BillingLogger", "Unable to log.", th);
                    }
                    gi0Var = e;
                } else {
                    gi0Var = e;
                    c(extras, gi0Var, i, rreVar, j2, z);
                }
                ((di0) fi0Var.c).m(gi0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            lod.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = lod.j(stringArrayList.get(i3), stringArrayList2.get(i3));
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
