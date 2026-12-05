// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dof extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ ej0 c;

    public dof(ej0 ej0Var, boolean z) {
        this.c = ej0Var;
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
        dof dofVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    dofVar = this;
                    context.registerReceiver(dofVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    dofVar = this;
                    context.registerReceiver(dofVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                dofVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, fj0 fj0Var, int i, bxe bxeVar, long j, boolean z) {
        lae b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ej0 ej0Var = this.c;
            if (byteArray == null) {
                ((dkb) ej0Var.d).F(xvd.b(23, i, fj0Var, null, bxeVar), j, z);
                return;
            }
            dkb dkbVar = (dkb) ej0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = lae.a;
            synchronized (lae.class) {
                try {
                    int i3 = lae.a;
                    fne fneVar = fne.c;
                    b = oce.b();
                    int i4 = lae.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            dkbVar.F(cue.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            wtd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        bxe bxeVar;
        fj0 e;
        long j;
        ArrayList arrayList;
        fj0 fj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        bxe bxeVar2 = bxe.d;
        bxe bxeVar3 = bxe.c;
        bxe bxeVar4 = bxe.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                bxeVar = bxeVar3;
            }
            bxeVar = bxe.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                bxeVar = bxeVar4;
            }
            bxeVar = bxe.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                bxeVar = bxeVar2;
            }
            bxeVar = bxe.b;
        }
        int i = (bxeVar.equals(bxeVar2) || bxeVar.equals(bxeVar4)) ? 2 : bxeVar.equals(bxeVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        ej0 ej0Var = this.c;
        if (extras == null) {
            wtd.h("BillingBroadcastManager", "Bundle is null.");
            dkb dkbVar = (dkb) ej0Var.d;
            fj0 fj0Var2 = pwd.f;
            dkbVar.D(xvd.b(11, i, fj0Var2, null, bxeVar));
            bj0 bj0Var = (bj0) ej0Var.c;
            if (bj0Var != null) {
                bj0Var.m(fj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = wtd.a;
            h1 a = fj0.a();
            a.a = wtd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                wtd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    wtd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = wtd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    wtd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = wtd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = wtd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!bxeVar.equals(bxeVar3) && !bxeVar.equals(bxeVar2)) {
            if (bxeVar.equals(bxeVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, bxeVar, j2, z);
                    bj0 bj0Var2 = (bj0) ej0Var.c;
                    srd srdVar = esd.b;
                    bj0Var2.m(e, mud.e, null);
                    return;
                }
                ej0Var.getClass();
                wtd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                dkb dkbVar2 = (dkb) ej0Var.d;
                fj0 fj0Var3 = pwd.f;
                dkbVar2.F(xvd.b(77, i, fj0Var3, null, bxeVar), j2, z);
                bj0 bj0Var3 = (bj0) ej0Var.c;
                srd srdVar2 = esd.b;
                bj0Var3.m(fj0Var3, mud.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = wtd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                wtd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    dkb dkbVar3 = (dkb) ej0Var.d;
                    cve c = xvd.c(i, bxeVar);
                    dkbVar3.getClass();
                    try {
                        kue kueVar = (kue) c.g();
                        d0f d0fVar = (d0f) c.n().g();
                        d0fVar.b();
                        d1f.n((d1f) d0fVar.b, z);
                        kueVar.b();
                        cve.p((cve) kueVar.b, (d1f) d0fVar.a());
                        cve cveVar = (cve) kueVar.a();
                        jye jyeVar = (jye) dkbVar3.b;
                        if (j2 != j) {
                            yxe yxeVar = (yxe) jyeVar.g();
                            yxeVar.b();
                            jye.r((jye) yxeVar.b, j2);
                            jyeVar = (jye) yxeVar.a();
                        }
                        dkbVar3.M(cveVar, jyeVar);
                    } catch (Throwable th) {
                        wtd.i("BillingLogger", "Unable to log.", th);
                    }
                    fj0Var = e;
                } else {
                    fj0Var = e;
                    c(extras, fj0Var, i, bxeVar, j2, z);
                }
                ((bj0) ej0Var.c).m(fj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            wtd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = wtd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((bj0) ej0Var.c).m(fj0Var, arrayList, null);
    }
}
