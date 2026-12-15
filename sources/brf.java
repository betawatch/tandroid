// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class brf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ pj0 c;

    public brf(pj0 pj0Var, boolean z) {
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
        brf brfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    brfVar = this;
                    context.registerReceiver(brfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    brfVar = this;
                    context.registerReceiver(brfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                brfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, qj0 qj0Var, int i, xze xzeVar, long j, boolean z) {
        ide b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            pj0 pj0Var = this.c;
            if (byteArray == null) {
                ((ugc) pj0Var.d).D(uyd.b(23, i, qj0Var, null, xzeVar), j, z);
                return;
            }
            ugc ugcVar = (ugc) pj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = ide.a;
            synchronized (ide.class) {
                try {
                    int i3 = ide.a;
                    dqe dqeVar = dqe.c;
                    b = lfe.b();
                    int i4 = ide.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ugcVar.D(zwe.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            swd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        xze xzeVar;
        qj0 e;
        long j;
        ArrayList arrayList;
        qj0 qj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        xze xzeVar2 = xze.d;
        xze xzeVar3 = xze.c;
        xze xzeVar4 = xze.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                xzeVar = xzeVar3;
            }
            xzeVar = xze.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                xzeVar = xzeVar4;
            }
            xzeVar = xze.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                xzeVar = xzeVar2;
            }
            xzeVar = xze.b;
        }
        int i = (xzeVar.equals(xzeVar2) || xzeVar.equals(xzeVar4)) ? 2 : xzeVar.equals(xzeVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        pj0 pj0Var = this.c;
        if (extras == null) {
            swd.h("BillingBroadcastManager", "Bundle is null.");
            ugc ugcVar = (ugc) pj0Var.d;
            qj0 qj0Var2 = mzd.f;
            ugcVar.B(uyd.b(11, i, qj0Var2, null, xzeVar));
            mj0 mj0Var = (mj0) pj0Var.c;
            if (mj0Var != null) {
                mj0Var.m(qj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = swd.a;
            h1 a = qj0.a();
            a.a = swd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                swd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    swd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = swd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    swd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = swd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = swd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!xzeVar.equals(xzeVar3) && !xzeVar.equals(xzeVar2)) {
            if (xzeVar.equals(xzeVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, xzeVar, j2, z);
                    mj0 mj0Var2 = (mj0) pj0Var.c;
                    oud oudVar = avd.b;
                    mj0Var2.m(e, ixd.e, null);
                    return;
                }
                pj0Var.getClass();
                swd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                ugc ugcVar2 = (ugc) pj0Var.d;
                qj0 qj0Var3 = mzd.f;
                ugcVar2.D(uyd.b(77, i, qj0Var3, null, xzeVar), j2, z);
                mj0 mj0Var3 = (mj0) pj0Var.c;
                oud oudVar2 = avd.b;
                mj0Var3.m(qj0Var3, ixd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = swd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                swd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    ugc ugcVar3 = (ugc) pj0Var.d;
                    zxe c = uyd.c(i, xzeVar);
                    ugcVar3.getClass();
                    try {
                        hxe hxeVar = (hxe) c.g();
                        z2f z2fVar = (z2f) c.n().g();
                        z2fVar.b();
                        z3f.n((z3f) z2fVar.b, z);
                        hxeVar.b();
                        zxe.p((zxe) hxeVar.b, (z3f) z2fVar.a());
                        zxe zxeVar = (zxe) hxeVar.a();
                        f1f f1fVar = (f1f) ugcVar3.b;
                        if (j2 != j) {
                            u0f u0fVar = (u0f) f1fVar.g();
                            u0fVar.b();
                            f1f.r((f1f) u0fVar.b, j2);
                            f1fVar = (f1f) u0fVar.a();
                        }
                        ugcVar3.K(zxeVar, f1fVar);
                    } catch (Throwable th) {
                        swd.i("BillingLogger", "Unable to log.", th);
                    }
                    qj0Var = e;
                } else {
                    qj0Var = e;
                    c(extras, qj0Var, i, xzeVar, j2, z);
                }
                ((mj0) pj0Var.c).m(qj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            swd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = swd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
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
