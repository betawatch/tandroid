// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bhi extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ ek0 c;

    public bhi(ek0 ek0Var, boolean z) {
        this.c = ek0Var;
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
        bhi bhiVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    bhiVar = this;
                    context.registerReceiver(bhiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    bhiVar = this;
                    context.registerReceiver(bhiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                bhiVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, fk0 fk0Var, int i, yph yphVar, long j, boolean z) {
        l3h b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ek0 ek0Var = this.c;
            if (byteArray == null) {
                ((uk9) ek0Var.d).h1(yog.b(23, i, fk0Var, null, yphVar), j, z);
                return;
            }
            uk9 uk9Var = (uk9) ek0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = l3h.a;
            synchronized (l3h.class) {
                try {
                    int i3 = l3h.a;
                    egh eghVar = egh.c;
                    b = o5h.b();
                    int i4 = l3h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            uk9Var.h1(anh.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            xmg.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        yph yphVar;
        fk0 e;
        long j;
        ArrayList arrayList;
        fk0 fk0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        yph yphVar2 = yph.d;
        yph yphVar3 = yph.c;
        yph yphVar4 = yph.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                yphVar = yphVar3;
            }
            yphVar = yph.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                yphVar = yphVar4;
            }
            yphVar = yph.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                yphVar = yphVar2;
            }
            yphVar = yph.b;
        }
        int i = (yphVar.equals(yphVar2) || yphVar.equals(yphVar4)) ? 2 : yphVar.equals(yphVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        ek0 ek0Var = this.c;
        if (extras == null) {
            xmg.h("BillingBroadcastManager", "Bundle is null.");
            uk9 uk9Var = (uk9) ek0Var.d;
            fk0 fk0Var2 = qpg.f;
            uk9Var.X0(yog.b(11, i, fk0Var2, null, yphVar));
            ck0 ck0Var = (ck0) ek0Var.c;
            if (ck0Var != null) {
                ck0Var.m(fk0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = xmg.a;
            g1 a = fk0.a();
            a.a = xmg.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                xmg.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    xmg.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = xmg.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    xmg.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = xmg.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = xmg.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!yphVar.equals(yphVar3) && !yphVar.equals(yphVar2)) {
            if (yphVar.equals(yphVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, yphVar, j2, z);
                    ck0 ck0Var2 = (ck0) ek0Var.c;
                    rkg rkgVar = elg.b;
                    ck0Var2.m(e, nng.e, null);
                    return;
                }
                ek0Var.getClass();
                xmg.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                uk9 uk9Var2 = (uk9) ek0Var.d;
                fk0 fk0Var3 = qpg.f;
                uk9Var2.h1(yog.b(77, i, fk0Var3, null, yphVar), j2, z);
                ck0 ck0Var3 = (ck0) ek0Var.c;
                rkg rkgVar2 = elg.b;
                ck0Var3.m(fk0Var3, nng.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = xmg.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                xmg.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    uk9 uk9Var3 = (uk9) ek0Var.d;
                    aoh c = yog.c(i, yphVar);
                    uk9Var3.getClass();
                    try {
                        inh inhVar = (inh) c.g();
                        ath athVar = (ath) c.n().g();
                        athVar.b();
                        auh.n((auh) athVar.b, z);
                        inhVar.b();
                        aoh.p((aoh) inhVar.b, (auh) athVar.a());
                        aoh aohVar = (aoh) inhVar.a();
                        grh grhVar = (grh) uk9Var3.b;
                        if (j2 != j) {
                            vqh vqhVar = (vqh) grhVar.g();
                            vqhVar.b();
                            grh.r((grh) vqhVar.b, j2);
                            grhVar = (grh) vqhVar.a();
                        }
                        uk9Var3.w1(aohVar, grhVar);
                    } catch (Throwable th) {
                        xmg.i("BillingLogger", "Unable to log.", th);
                    }
                    fk0Var = e;
                } else {
                    fk0Var = e;
                    c(extras, fk0Var, i, yphVar, j2, z);
                }
                ((ck0) ek0Var.c).m(fk0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            xmg.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = xmg.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((ck0) ek0Var.c).m(fk0Var, arrayList, null);
    }
}
