// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hdi extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ ek0 c;

    public hdi(ek0 ek0Var, boolean z) {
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
        hdi hdiVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    hdiVar = this;
                    context.registerReceiver(hdiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    hdiVar = this;
                    context.registerReceiver(hdiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                hdiVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, fk0 fk0Var, int i, emh emhVar, long j, boolean z) {
        rzg b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ek0 ek0Var = this.c;
            if (byteArray == null) {
                ((cj9) ek0Var.d).i1(elg.b(23, i, fk0Var, null, emhVar), j, z);
                return;
            }
            cj9 cj9Var = (cj9) ek0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = rzg.a;
            synchronized (rzg.class) {
                try {
                    int i3 = rzg.a;
                    kch kchVar = kch.c;
                    b = u1h.b();
                    int i4 = rzg.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            cj9Var.i1(gjh.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            djg.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        emh emhVar;
        fk0 e;
        long j;
        ArrayList arrayList;
        fk0 fk0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        emh emhVar2 = emh.d;
        emh emhVar3 = emh.c;
        emh emhVar4 = emh.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                emhVar = emhVar3;
            }
            emhVar = emh.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                emhVar = emhVar4;
            }
            emhVar = emh.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                emhVar = emhVar2;
            }
            emhVar = emh.b;
        }
        int i = (emhVar.equals(emhVar2) || emhVar.equals(emhVar4)) ? 2 : emhVar.equals(emhVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        ek0 ek0Var = this.c;
        if (extras == null) {
            djg.h("BillingBroadcastManager", "Bundle is null.");
            cj9 cj9Var = (cj9) ek0Var.d;
            fk0 fk0Var2 = wlg.f;
            cj9Var.X0(elg.b(11, i, fk0Var2, null, emhVar));
            ck0 ck0Var = (ck0) ek0Var.c;
            if (ck0Var != null) {
                ck0Var.m(fk0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = djg.a;
            g1 a = fk0.a();
            a.a = djg.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                djg.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    djg.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = djg.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    djg.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = djg.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = djg.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!emhVar.equals(emhVar3) && !emhVar.equals(emhVar2)) {
            if (emhVar.equals(emhVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, emhVar, j2, z);
                    ck0 ck0Var2 = (ck0) ek0Var.c;
                    xgg xggVar = khg.b;
                    ck0Var2.m(e, tjg.e, null);
                    return;
                }
                ek0Var.getClass();
                djg.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                cj9 cj9Var2 = (cj9) ek0Var.d;
                fk0 fk0Var3 = wlg.f;
                cj9Var2.i1(elg.b(77, i, fk0Var3, null, emhVar), j2, z);
                ck0 ck0Var3 = (ck0) ek0Var.c;
                xgg xggVar2 = khg.b;
                ck0Var3.m(fk0Var3, tjg.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = djg.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                djg.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    cj9 cj9Var3 = (cj9) ek0Var.d;
                    gkh c = elg.c(i, emhVar);
                    cj9Var3.getClass();
                    try {
                        ojh ojhVar = (ojh) c.g();
                        gph gphVar = (gph) c.n().g();
                        gphVar.b();
                        gqh.n((gqh) gphVar.b, z);
                        ojhVar.b();
                        gkh.p((gkh) ojhVar.b, (gqh) gphVar.a());
                        gkh gkhVar = (gkh) ojhVar.a();
                        mnh mnhVar = (mnh) cj9Var3.b;
                        if (j2 != j) {
                            bnh bnhVar = (bnh) mnhVar.g();
                            bnhVar.b();
                            mnh.r((mnh) bnhVar.b, j2);
                            mnhVar = (mnh) bnhVar.a();
                        }
                        cj9Var3.F1(gkhVar, mnhVar);
                    } catch (Throwable th) {
                        djg.i("BillingLogger", "Unable to log.", th);
                    }
                    fk0Var = e;
                } else {
                    fk0Var = e;
                    c(extras, fk0Var, i, emhVar, j2, z);
                }
                ((ck0) ek0Var.c).m(fk0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            djg.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = djg.j(stringArrayList.get(i3), stringArrayList2.get(i3));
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
