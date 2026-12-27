// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class klh extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ xk0 c;

    public klh(xk0 xk0Var, boolean z) {
        this.c = xk0Var;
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
        klh klhVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    klhVar = this;
                    context.registerReceiver(klhVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    klhVar = this;
                    context.registerReceiver(klhVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                klhVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, yk0 yk0Var, int i, iug iugVar, long j, boolean z) {
        v7g c;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            xk0 xk0Var = this.c;
            if (byteArray == null) {
                ((m7b) xk0Var.d).K(itf.b(23, i, yk0Var, null, iugVar), j, z);
                return;
            }
            m7b m7bVar = (m7b) xk0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = v7g.a;
            synchronized (v7g.class) {
                try {
                    int i3 = v7g.a;
                    okg okgVar = okg.c;
                    c = bq2.c();
                    int i4 = v7g.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            m7bVar.K(krg.n(byteArray2, c), j, z);
        } catch (Throwable unused) {
            grf.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        iug iugVar;
        yk0 e;
        long j;
        ArrayList arrayList;
        yk0 yk0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        iug iugVar2 = iug.d;
        iug iugVar3 = iug.c;
        iug iugVar4 = iug.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                iugVar = iugVar3;
            }
            iugVar = iug.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                iugVar = iugVar4;
            }
            iugVar = iug.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                iugVar = iugVar2;
            }
            iugVar = iug.b;
        }
        int i = (iugVar.equals(iugVar2) || iugVar.equals(iugVar4)) ? 2 : iugVar.equals(iugVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        xk0 xk0Var = this.c;
        if (extras == null) {
            grf.h("BillingBroadcastManager", "Bundle is null.");
            m7b m7bVar = (m7b) xk0Var.d;
            yk0 yk0Var2 = auf.f;
            m7bVar.I(itf.b(11, i, yk0Var2, null, iugVar));
            vk0 vk0Var = (vk0) xk0Var.c;
            if (vk0Var != null) {
                vk0Var.m(yk0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = grf.a;
            g1 a = yk0.a();
            a.a = grf.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                grf.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    grf.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = grf.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    grf.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = grf.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = grf.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!iugVar.equals(iugVar3) && !iugVar.equals(iugVar2)) {
            if (iugVar.equals(iugVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, iugVar, j2, z);
                    vk0 vk0Var2 = (vk0) xk0Var.c;
                    bpf bpfVar = npf.b;
                    vk0Var2.m(e, wrf.e, null);
                    return;
                }
                xk0Var.getClass();
                grf.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                m7b m7bVar2 = (m7b) xk0Var.d;
                yk0 yk0Var3 = auf.f;
                m7bVar2.K(itf.b(77, i, yk0Var3, null, iugVar), j2, z);
                vk0 vk0Var3 = (vk0) xk0Var.c;
                bpf bpfVar2 = npf.b;
                vk0Var3.m(yk0Var3, wrf.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = grf.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                grf.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    m7b m7bVar3 = (m7b) xk0Var.d;
                    ksg c = itf.c(i, iugVar);
                    m7bVar3.getClass();
                    try {
                        srg srgVar = (srg) c.g();
                        kxg kxgVar = (kxg) c.n().g();
                        kxgVar.b();
                        kyg.n((kyg) kxgVar.b, z);
                        srgVar.b();
                        ksg.p((ksg) srgVar.b, (kyg) kxgVar.a());
                        ksg ksgVar = (ksg) srgVar.a();
                        qvg qvgVar = (qvg) m7bVar3.b;
                        if (j2 != j) {
                            fvg fvgVar = (fvg) qvgVar.g();
                            fvgVar.b();
                            qvg.r((qvg) fvgVar.b, j2);
                            qvgVar = (qvg) fvgVar.a();
                        }
                        m7bVar3.R(ksgVar, qvgVar);
                    } catch (Throwable th) {
                        grf.i("BillingLogger", "Unable to log.", th);
                    }
                    yk0Var = e;
                } else {
                    yk0Var = e;
                    c(extras, yk0Var, i, iugVar, j2, z);
                }
                ((vk0) xk0Var.c).m(yk0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            grf.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = grf.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((vk0) xk0Var.c).m(yk0Var, arrayList, null);
    }
}
