// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class juf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ oj0 c;

    public juf(oj0 oj0Var, boolean z) {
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
        juf jufVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    jufVar = this;
                    context.registerReceiver(jufVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    jufVar = this;
                    context.registerReceiver(jufVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                jufVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, pj0 pj0Var, int i, f3f f3fVar, long j, boolean z) {
        rge c;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            oj0 oj0Var = this.c;
            if (byteArray == null) {
                ((zob) oj0Var.d).F(e2e.b(23, i, pj0Var, null, f3fVar), j, z);
                return;
            }
            zob zobVar = (zob) oj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = rge.a;
            synchronized (rge.class) {
                try {
                    int i3 = rge.a;
                    lte lteVar = lte.c;
                    c = uie.c();
                    int i4 = rge.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            zobVar.F(h0f.n(byteArray2, c), j, z);
        } catch (Throwable unused) {
            d0e.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        f3f f3fVar;
        pj0 e;
        long j;
        ArrayList arrayList;
        pj0 pj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        f3f f3fVar2 = f3f.d;
        f3f f3fVar3 = f3f.c;
        f3f f3fVar4 = f3f.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                f3fVar = f3fVar3;
            }
            f3fVar = f3f.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                f3fVar = f3fVar4;
            }
            f3fVar = f3f.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                f3fVar = f3fVar2;
            }
            f3fVar = f3f.b;
        }
        int i = (f3fVar.equals(f3fVar2) || f3fVar.equals(f3fVar4)) ? 2 : f3fVar.equals(f3fVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        oj0 oj0Var = this.c;
        if (extras == null) {
            d0e.h("BillingBroadcastManager", "Bundle is null.");
            zob zobVar = (zob) oj0Var.d;
            pj0 pj0Var2 = w2e.f;
            zobVar.D(e2e.b(11, i, pj0Var2, null, f3fVar));
            mj0 mj0Var = (mj0) oj0Var.c;
            if (mj0Var != null) {
                mj0Var.m(pj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = d0e.a;
            h1 a = pj0.a();
            a.a = d0e.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                d0e.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    d0e.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = d0e.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    d0e.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = d0e.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = d0e.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!f3fVar.equals(f3fVar3) && !f3fVar.equals(f3fVar2)) {
            if (f3fVar.equals(f3fVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, f3fVar, j2, z);
                    mj0 mj0Var2 = (mj0) oj0Var.c;
                    xxd xxdVar = jyd.b;
                    mj0Var2.m(e, t0e.e, null);
                    return;
                }
                oj0Var.getClass();
                d0e.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                zob zobVar2 = (zob) oj0Var.d;
                pj0 pj0Var3 = w2e.f;
                zobVar2.F(e2e.b(77, i, pj0Var3, null, f3fVar), j2, z);
                mj0 mj0Var3 = (mj0) oj0Var.c;
                xxd xxdVar2 = jyd.b;
                mj0Var3.m(pj0Var3, t0e.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = d0e.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                d0e.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    zob zobVar3 = (zob) oj0Var.d;
                    h1f c = e2e.c(i, f3fVar);
                    zobVar3.getClass();
                    try {
                        p0f p0fVar = (p0f) c.g();
                        i6f i6fVar = (i6f) c.n().g();
                        i6fVar.b();
                        i7f.n((i7f) i6fVar.b, z);
                        p0fVar.b();
                        h1f.p((h1f) p0fVar.b, (i7f) i6fVar.a());
                        h1f h1fVar = (h1f) p0fVar.a();
                        o4f o4fVar = (o4f) zobVar3.b;
                        if (j2 != j) {
                            d4f d4fVar = (d4f) o4fVar.g();
                            d4fVar.b();
                            o4f.r((o4f) d4fVar.b, j2);
                            o4fVar = (o4f) d4fVar.a();
                        }
                        zobVar3.L(h1fVar, o4fVar);
                    } catch (Throwable th) {
                        d0e.i("BillingLogger", "Unable to log.", th);
                    }
                    pj0Var = e;
                } else {
                    pj0Var = e;
                    c(extras, pj0Var, i, f3fVar, j2, z);
                }
                ((mj0) oj0Var.c).m(pj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            d0e.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = d0e.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((mj0) oj0Var.c).m(pj0Var, arrayList, null);
    }
}
