// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class olf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ qi0 c;

    public olf(qi0 qi0Var, boolean z) {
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
        olf olfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    olfVar = this;
                    context.registerReceiver(olfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    olfVar = this;
                    context.registerReceiver(olfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                olfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, ri0 ri0Var, int i, mue mueVar, long j, boolean z) {
        w7e b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            qi0 qi0Var = this.c;
            if (byteArray == null) {
                ((pob) qi0Var.d).w(itd.b(23, i, ri0Var, null, mueVar), j, z);
                return;
            }
            pob pobVar = (pob) qi0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = w7e.a;
            synchronized (w7e.class) {
                try {
                    int i3 = w7e.a;
                    rke rkeVar = rke.c;
                    b = z9e.b();
                    int i4 = w7e.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            pobVar.w(nre.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            grd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        mue mueVar;
        ri0 e;
        long j;
        ArrayList arrayList;
        ri0 ri0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        mue mueVar2 = mue.d;
        mue mueVar3 = mue.c;
        mue mueVar4 = mue.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                mueVar = mueVar3;
            }
            mueVar = mue.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                mueVar = mueVar4;
            }
            mueVar = mue.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                mueVar = mueVar2;
            }
            mueVar = mue.b;
        }
        int i = (mueVar.equals(mueVar2) || mueVar.equals(mueVar4)) ? 2 : mueVar.equals(mueVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        qi0 qi0Var = this.c;
        if (extras == null) {
            grd.h("BillingBroadcastManager", "Bundle is null.");
            pob pobVar = (pob) qi0Var.d;
            ri0 ri0Var2 = aud.f;
            pobVar.p(itd.b(11, i, ri0Var2, null, mueVar));
            ni0 ni0Var = (ni0) qi0Var.c;
            if (ni0Var != null) {
                ni0Var.m(ri0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = grd.a;
            h1 a = ri0.a();
            a.a = grd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                grd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    grd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = grd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    grd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = grd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = grd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!mueVar.equals(mueVar3) && !mueVar.equals(mueVar2)) {
            if (mueVar.equals(mueVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, mueVar, j2, z);
                    ni0 ni0Var2 = (ni0) qi0Var.c;
                    cpd cpdVar = opd.b;
                    ni0Var2.m(e, wrd.e, null);
                    return;
                }
                qi0Var.getClass();
                grd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                pob pobVar2 = (pob) qi0Var.d;
                ri0 ri0Var3 = aud.f;
                pobVar2.w(itd.b(77, i, ri0Var3, null, mueVar), j2, z);
                ni0 ni0Var3 = (ni0) qi0Var.c;
                cpd cpdVar2 = opd.b;
                ni0Var3.m(ri0Var3, wrd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = grd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                grd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    pob pobVar3 = (pob) qi0Var.d;
                    nse c = itd.c(i, mueVar);
                    pobVar3.getClass();
                    try {
                        vre vreVar = (vre) c.g();
                        oxe oxeVar = (oxe) c.n().g();
                        oxeVar.b();
                        oye.n((oye) oxeVar.b, z);
                        vreVar.b();
                        nse.p((nse) vreVar.b, (oye) oxeVar.a());
                        nse nseVar = (nse) vreVar.a();
                        uve uveVar = (uve) pobVar3.b;
                        if (j2 != j) {
                            jve jveVar = (jve) uveVar.g();
                            jveVar.b();
                            uve.r((uve) jveVar.b, j2);
                            uveVar = (uve) jveVar.a();
                        }
                        pobVar3.V(nseVar, uveVar);
                    } catch (Throwable th) {
                        grd.i("BillingLogger", "Unable to log.", th);
                    }
                    ri0Var = e;
                } else {
                    ri0Var = e;
                    c(extras, ri0Var, i, mueVar, j2, z);
                }
                ((ni0) qi0Var.c).m(ri0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            grd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = grd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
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
