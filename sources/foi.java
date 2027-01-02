// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class foi extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ xj0 c;

    public foi(xj0 xj0Var, boolean z) {
        this.c = xj0Var;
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
        foi foiVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    foiVar = this;
                    context.registerReceiver(foiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    foiVar = this;
                    context.registerReceiver(foiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                foiVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, yj0 yj0Var, int i, fxh fxhVar, long j, boolean z) {
        sah b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            xj0 xj0Var = this.c;
            if (byteArray == null) {
                ((ubg) xj0Var.d).j(gwg.b(23, i, yj0Var, null, fxhVar), j, z);
                return;
            }
            ubg ubgVar = (ubg) xj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = sah.a;
            synchronized (sah.class) {
                try {
                    int i3 = sah.a;
                    mnh mnhVar = mnh.c;
                    b = vch.b();
                    int i4 = sah.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ubgVar.j(huh.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            fug.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        fxh fxhVar;
        yj0 e;
        long j;
        ArrayList arrayList;
        yj0 yj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        fxh fxhVar2 = fxh.d;
        fxh fxhVar3 = fxh.c;
        fxh fxhVar4 = fxh.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                fxhVar = fxhVar3;
            }
            fxhVar = fxh.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                fxhVar = fxhVar4;
            }
            fxhVar = fxh.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                fxhVar = fxhVar2;
            }
            fxhVar = fxh.b;
        }
        int i = (fxhVar.equals(fxhVar2) || fxhVar.equals(fxhVar4)) ? 2 : fxhVar.equals(fxhVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        xj0 xj0Var = this.c;
        if (extras == null) {
            fug.h("BillingBroadcastManager", "Bundle is null.");
            ubg ubgVar = (ubg) xj0Var.d;
            yj0 yj0Var2 = xwg.f;
            ubgVar.h(gwg.b(11, i, yj0Var2, null, fxhVar));
            vj0 vj0Var = (vj0) xj0Var.c;
            if (vj0Var != null) {
                vj0Var.m(yj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = fug.a;
            g1 a = yj0.a();
            a.a = fug.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                fug.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    fug.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = fug.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    fug.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = fug.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = fug.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!fxhVar.equals(fxhVar3) && !fxhVar.equals(fxhVar2)) {
            if (fxhVar.equals(fxhVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, fxhVar, j2, z);
                    vj0 vj0Var2 = (vj0) xj0Var.c;
                    asg asgVar = msg.b;
                    vj0Var2.m(e, vug.e, null);
                    return;
                }
                xj0Var.getClass();
                fug.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                ubg ubgVar2 = (ubg) xj0Var.d;
                yj0 yj0Var3 = xwg.f;
                ubgVar2.j(gwg.b(77, i, yj0Var3, null, fxhVar), j2, z);
                vj0 vj0Var3 = (vj0) xj0Var.c;
                asg asgVar2 = msg.b;
                vj0Var3.m(yj0Var3, vug.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = fug.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                fug.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    ubg ubgVar3 = (ubg) xj0Var.d;
                    hvh c = gwg.c(i, fxhVar);
                    ubgVar3.getClass();
                    try {
                        puh puhVar = (puh) c.g();
                        h0i h0iVar = (h0i) c.n().g();
                        h0iVar.b();
                        h1i.n((h1i) h0iVar.b, z);
                        puhVar.b();
                        hvh.p((hvh) puhVar.b, (h1i) h0iVar.a());
                        hvh hvhVar = (hvh) puhVar.a();
                        nyh nyhVar = (nyh) ubgVar3.b;
                        if (j2 != j) {
                            cyh cyhVar = (cyh) nyhVar.g();
                            cyhVar.b();
                            nyh.r((nyh) cyhVar.b, j2);
                            nyhVar = (nyh) cyhVar.a();
                        }
                        ubgVar3.q(hvhVar, nyhVar);
                    } catch (Throwable th) {
                        fug.i("BillingLogger", "Unable to log.", th);
                    }
                    yj0Var = e;
                } else {
                    yj0Var = e;
                    c(extras, yj0Var, i, fxhVar, j2, z);
                }
                ((vj0) xj0Var.c).m(yj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            fug.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = fug.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((vj0) xj0Var.c).m(yj0Var, arrayList, null);
    }
}
