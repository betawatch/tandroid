// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class moi extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ yj0 c;

    public moi(yj0 yj0Var, boolean z) {
        this.c = yj0Var;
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
        moi moiVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    moiVar = this;
                    context.registerReceiver(moiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    moiVar = this;
                    context.registerReceiver(moiVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                moiVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, zj0 zj0Var, int i, mxh mxhVar, long j, boolean z) {
        zah b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            yj0 yj0Var = this.c;
            if (byteArray == null) {
                ((rpg) yj0Var.d).d(nwg.b(23, i, zj0Var, null, mxhVar), j, z);
                return;
            }
            rpg rpgVar = (rpg) yj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = zah.a;
            synchronized (zah.class) {
                try {
                    int i3 = zah.a;
                    tnh tnhVar = tnh.c;
                    b = cdh.b();
                    int i4 = zah.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            rpgVar.d(ouh.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            mug.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        mxh mxhVar;
        zj0 e;
        long j;
        ArrayList arrayList;
        zj0 zj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        mxh mxhVar2 = mxh.d;
        mxh mxhVar3 = mxh.c;
        mxh mxhVar4 = mxh.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                mxhVar = mxhVar3;
            }
            mxhVar = mxh.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                mxhVar = mxhVar4;
            }
            mxhVar = mxh.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                mxhVar = mxhVar2;
            }
            mxhVar = mxh.b;
        }
        int i = (mxhVar.equals(mxhVar2) || mxhVar.equals(mxhVar4)) ? 2 : mxhVar.equals(mxhVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        yj0 yj0Var = this.c;
        if (extras == null) {
            mug.h("BillingBroadcastManager", "Bundle is null.");
            rpg rpgVar = (rpg) yj0Var.d;
            zj0 zj0Var2 = exg.f;
            rpgVar.b(nwg.b(11, i, zj0Var2, null, mxhVar));
            wj0 wj0Var = (wj0) yj0Var.c;
            if (wj0Var != null) {
                wj0Var.m(zj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = mug.a;
            g1 a = zj0.a();
            a.a = mug.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                mug.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    mug.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = mug.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    mug.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = mug.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = mug.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!mxhVar.equals(mxhVar3) && !mxhVar.equals(mxhVar2)) {
            if (mxhVar.equals(mxhVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, mxhVar, j2, z);
                    wj0 wj0Var2 = (wj0) yj0Var.c;
                    hsg hsgVar = tsg.b;
                    wj0Var2.m(e, cvg.e, null);
                    return;
                }
                yj0Var.getClass();
                mug.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                rpg rpgVar2 = (rpg) yj0Var.d;
                zj0 zj0Var3 = exg.f;
                rpgVar2.d(nwg.b(77, i, zj0Var3, null, mxhVar), j2, z);
                wj0 wj0Var3 = (wj0) yj0Var.c;
                hsg hsgVar2 = tsg.b;
                wj0Var3.m(zj0Var3, cvg.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = mug.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                mug.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    rpg rpgVar3 = (rpg) yj0Var.d;
                    ovh c = nwg.c(i, mxhVar);
                    rpgVar3.getClass();
                    try {
                        wuh wuhVar = (wuh) c.g();
                        o0i o0iVar = (o0i) c.n().g();
                        o0iVar.b();
                        o1i.n((o1i) o0iVar.b, z);
                        wuhVar.b();
                        ovh.p((ovh) wuhVar.b, (o1i) o0iVar.a());
                        ovh ovhVar = (ovh) wuhVar.a();
                        uyh uyhVar = (uyh) rpgVar3.b;
                        if (j2 != j) {
                            jyh jyhVar = (jyh) uyhVar.g();
                            jyhVar.b();
                            uyh.r((uyh) jyhVar.b, j2);
                            uyhVar = (uyh) jyhVar.a();
                        }
                        rpgVar3.j(ovhVar, uyhVar);
                    } catch (Throwable th) {
                        mug.i("BillingLogger", "Unable to log.", th);
                    }
                    zj0Var = e;
                } else {
                    zj0Var = e;
                    c(extras, zj0Var, i, mxhVar, j2, z);
                }
                ((wj0) yj0Var.c).m(zj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            mug.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = mug.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((wj0) yj0Var.c).m(zj0Var, arrayList, null);
    }
}
