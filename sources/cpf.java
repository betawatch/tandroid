// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cpf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ oj0 c;

    public cpf(oj0 oj0Var, boolean z) {
        this.c = oj0Var;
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
        cpf cpfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    cpfVar = this;
                    context.registerReceiver(cpfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    cpfVar = this;
                    context.registerReceiver(cpfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                cpfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, pj0 pj0Var, int i, yxe yxeVar, long j, boolean z) {
        jbe b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            oj0 oj0Var = this.c;
            if (byteArray == null) {
                ((vec) oj0Var.d).B(vwd.b(23, i, pj0Var, null, yxeVar), j, z);
                return;
            }
            vec vecVar = (vec) oj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = jbe.a;
            synchronized (jbe.class) {
                try {
                    int i3 = jbe.a;
                    eoe eoeVar = eoe.c;
                    b = mde.b();
                    int i4 = jbe.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            vecVar.B(ave.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            tud.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        yxe yxeVar;
        pj0 e;
        long j;
        ArrayList arrayList;
        pj0 pj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        yxe yxeVar2 = yxe.d;
        yxe yxeVar3 = yxe.c;
        yxe yxeVar4 = yxe.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                yxeVar = yxeVar3;
            }
            yxeVar = yxe.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                yxeVar = yxeVar4;
            }
            yxeVar = yxe.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                yxeVar = yxeVar2;
            }
            yxeVar = yxe.b;
        }
        int i = (yxeVar.equals(yxeVar2) || yxeVar.equals(yxeVar4)) ? 2 : yxeVar.equals(yxeVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        oj0 oj0Var = this.c;
        if (extras == null) {
            tud.h("BillingBroadcastManager", "Bundle is null.");
            vec vecVar = (vec) oj0Var.d;
            pj0 pj0Var2 = nxd.f;
            vecVar.z(vwd.b(11, i, pj0Var2, null, yxeVar));
            lj0 lj0Var = (lj0) oj0Var.c;
            if (lj0Var != null) {
                lj0Var.m(pj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = tud.a;
            h1 a = pj0.a();
            a.a = tud.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                tud.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    tud.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = tud.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    tud.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = tud.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = tud.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!yxeVar.equals(yxeVar3) && !yxeVar.equals(yxeVar2)) {
            if (yxeVar.equals(yxeVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, yxeVar, j2, z);
                    lj0 lj0Var2 = (lj0) oj0Var.c;
                    psd psdVar = btd.b;
                    lj0Var2.m(e, jvd.e, null);
                    return;
                }
                oj0Var.getClass();
                tud.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                vec vecVar2 = (vec) oj0Var.d;
                pj0 pj0Var3 = nxd.f;
                vecVar2.B(vwd.b(77, i, pj0Var3, null, yxeVar), j2, z);
                lj0 lj0Var3 = (lj0) oj0Var.c;
                psd psdVar2 = btd.b;
                lj0Var3.m(pj0Var3, jvd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = tud.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                tud.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    vec vecVar3 = (vec) oj0Var.d;
                    awe c = vwd.c(i, yxeVar);
                    vecVar3.getClass();
                    try {
                        ive iveVar = (ive) c.g();
                        b1f b1fVar = (b1f) c.n().g();
                        b1fVar.b();
                        b2f.n((b2f) b1fVar.b, z);
                        iveVar.b();
                        awe.p((awe) iveVar.b, (b2f) b1fVar.a());
                        awe aweVar = (awe) iveVar.a();
                        hze hzeVar = (hze) vecVar3.b;
                        if (j2 != j) {
                            wye wyeVar = (wye) hzeVar.g();
                            wyeVar.b();
                            hze.r((hze) wyeVar.b, j2);
                            hzeVar = (hze) wyeVar.a();
                        }
                        vecVar3.I(aweVar, hzeVar);
                    } catch (Throwable th) {
                        tud.i("BillingLogger", "Unable to log.", th);
                    }
                    pj0Var = e;
                } else {
                    pj0Var = e;
                    c(extras, pj0Var, i, yxeVar, j2, z);
                }
                ((lj0) oj0Var.c).m(pj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            tud.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = tud.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((lj0) oj0Var.c).m(pj0Var, arrayList, null);
    }
}
