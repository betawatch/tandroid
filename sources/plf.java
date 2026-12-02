// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class plf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ qi0 c;

    public plf(qi0 qi0Var, boolean z) {
        this.c = qi0Var;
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
        plf plfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    plfVar = this;
                    context.registerReceiver(plfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    plfVar = this;
                    context.registerReceiver(plfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                plfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, ri0 ri0Var, int i, nue nueVar, long j, boolean z) {
        x7e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            qi0 qi0Var = this.c;
            if (byteArray == null) {
                ((qob) qi0Var.d).w(jtd.b(23, i, ri0Var, null, nueVar), j, z);
                return;
            }
            qob qobVar = (qob) qi0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = x7e.a;
            synchronized (x7e.class) {
                try {
                    int i3 = x7e.a;
                    ske skeVar = ske.c;
                    b = aae.b();
                    int i4 = x7e.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            qobVar.w(ore.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            hrd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        nue nueVar;
        ri0 e;
        long j;
        ArrayList arrayList;
        ri0 ri0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        nue nueVar2 = nue.d;
        nue nueVar3 = nue.c;
        nue nueVar4 = nue.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                nueVar = nueVar3;
            }
            nueVar = nue.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                nueVar = nueVar4;
            }
            nueVar = nue.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                nueVar = nueVar2;
            }
            nueVar = nue.b;
        }
        int i = (nueVar.equals(nueVar2) || nueVar.equals(nueVar4)) ? 2 : nueVar.equals(nueVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        qi0 qi0Var = this.c;
        if (extras == null) {
            hrd.h("BillingBroadcastManager", "Bundle is null.");
            qob qobVar = (qob) qi0Var.d;
            ri0 ri0Var2 = bud.f;
            qobVar.p(jtd.b(11, i, ri0Var2, null, nueVar));
            ni0 ni0Var = (ni0) qi0Var.c;
            if (ni0Var != null) {
                ni0Var.m(ri0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = hrd.a;
            h1 a = ri0.a();
            a.a = hrd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                hrd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    hrd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = hrd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    hrd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = hrd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = hrd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!nueVar.equals(nueVar3) && !nueVar.equals(nueVar2)) {
            if (nueVar.equals(nueVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, nueVar, j2, z);
                    ni0 ni0Var2 = (ni0) qi0Var.c;
                    dpd dpdVar = ppd.b;
                    ni0Var2.m(e, xrd.e, null);
                    return;
                }
                qi0Var.getClass();
                hrd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                qob qobVar2 = (qob) qi0Var.d;
                ri0 ri0Var3 = bud.f;
                qobVar2.w(jtd.b(77, i, ri0Var3, null, nueVar), j2, z);
                ni0 ni0Var3 = (ni0) qi0Var.c;
                dpd dpdVar2 = ppd.b;
                ni0Var3.m(ri0Var3, xrd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = hrd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                hrd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    qob qobVar3 = (qob) qi0Var.d;
                    ose c = jtd.c(i, nueVar);
                    qobVar3.getClass();
                    try {
                        wre wreVar = (wre) c.g();
                        pxe pxeVar = (pxe) c.n().g();
                        pxeVar.b();
                        pye.n((pye) pxeVar.b, z);
                        wreVar.b();
                        ose.p((ose) wreVar.b, (pye) pxeVar.a());
                        ose oseVar = (ose) wreVar.a();
                        vve vveVar = (vve) qobVar3.b;
                        if (j2 != j) {
                            kve kveVar = (kve) vveVar.g();
                            kveVar.b();
                            vve.r((vve) kveVar.b, j2);
                            vveVar = (vve) kveVar.a();
                        }
                        qobVar3.V(oseVar, vveVar);
                    } catch (Throwable th) {
                        hrd.i("BillingLogger", "Unable to log.", th);
                    }
                    ri0Var = e;
                } else {
                    ri0Var = e;
                    c(extras, ri0Var, i, nueVar, j2, z);
                }
                ((ni0) qi0Var.c).m(ri0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            hrd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = hrd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((ni0) qi0Var.c).m(ri0Var, arrayList, null);
    }
}
