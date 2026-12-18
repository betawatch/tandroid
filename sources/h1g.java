// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h1g extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ ak0 c;

    public h1g(ak0 ak0Var, boolean z) {
        this.c = ak0Var;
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
        h1g h1gVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    h1gVar = this;
                    context.registerReceiver(h1gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    h1gVar = this;
                    context.registerReceiver(h1gVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                h1gVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, bk0 bk0Var, int i, eaf eafVar, long j, boolean z) {
        one b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ak0 ak0Var = this.c;
            if (byteArray == null) {
                ((iga) ak0Var.d).S(a9e.b(23, i, bk0Var, null, eafVar), j, z);
                return;
            }
            iga igaVar = (iga) ak0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = one.a;
            synchronized (one.class) {
                try {
                    int i3 = one.a;
                    j0f j0fVar = j0f.c;
                    b = rpe.b();
                    int i4 = one.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            igaVar.S(g7f.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            z6e.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        eaf eafVar;
        bk0 e;
        long j;
        ArrayList arrayList;
        bk0 bk0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        eaf eafVar2 = eaf.d;
        eaf eafVar3 = eaf.c;
        eaf eafVar4 = eaf.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                eafVar = eafVar3;
            }
            eafVar = eaf.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                eafVar = eafVar4;
            }
            eafVar = eaf.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                eafVar = eafVar2;
            }
            eafVar = eaf.b;
        }
        int i = (eafVar.equals(eafVar2) || eafVar.equals(eafVar4)) ? 2 : eafVar.equals(eafVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        ak0 ak0Var = this.c;
        if (extras == null) {
            z6e.h("BillingBroadcastManager", "Bundle is null.");
            iga igaVar = (iga) ak0Var.d;
            bk0 bk0Var2 = s9e.f;
            igaVar.Q(a9e.b(11, i, bk0Var2, null, eafVar));
            yj0 yj0Var = (yj0) ak0Var.c;
            if (yj0Var != null) {
                yj0Var.m(bk0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = z6e.a;
            g1 a = bk0.a();
            a.a = z6e.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                z6e.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    z6e.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = z6e.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    z6e.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = z6e.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = z6e.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!eafVar.equals(eafVar3) && !eafVar.equals(eafVar2)) {
            if (eafVar.equals(eafVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, eafVar, j2, z);
                    yj0 yj0Var2 = (yj0) ak0Var.c;
                    u4e u4eVar = g5e.b;
                    yj0Var2.m(e, p7e.e, null);
                    return;
                }
                ak0Var.getClass();
                z6e.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                iga igaVar2 = (iga) ak0Var.d;
                bk0 bk0Var3 = s9e.f;
                igaVar2.S(a9e.b(77, i, bk0Var3, null, eafVar), j2, z);
                yj0 yj0Var3 = (yj0) ak0Var.c;
                u4e u4eVar2 = g5e.b;
                yj0Var3.m(bk0Var3, p7e.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = z6e.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                z6e.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    iga igaVar3 = (iga) ak0Var.d;
                    g8f c = a9e.c(i, eafVar);
                    igaVar3.getClass();
                    try {
                        o7f o7fVar = (o7f) c.g();
                        gdf gdfVar = (gdf) c.n().g();
                        gdfVar.b();
                        gef.n((gef) gdfVar.b, z);
                        o7fVar.b();
                        g8f.p((g8f) o7fVar.b, (gef) gdfVar.a());
                        g8f g8fVar = (g8f) o7fVar.a();
                        mbf mbfVar = (mbf) igaVar3.b;
                        if (j2 != j) {
                            bbf bbfVar = (bbf) mbfVar.g();
                            bbfVar.b();
                            mbf.r((mbf) bbfVar.b, j2);
                            mbfVar = (mbf) bbfVar.a();
                        }
                        igaVar3.Y(g8fVar, mbfVar);
                    } catch (Throwable th) {
                        z6e.i("BillingLogger", "Unable to log.", th);
                    }
                    bk0Var = e;
                } else {
                    bk0Var = e;
                    c(extras, bk0Var, i, eafVar, j2, z);
                }
                ((yj0) ak0Var.c).m(bk0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            z6e.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = z6e.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((yj0) ak0Var.c).m(bk0Var, arrayList, null);
    }
}
