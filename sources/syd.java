// default package

import android.os.Parcel;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class syd {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ syd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(kqf kqfVar) {
        r1e r1eVar = (r1e) this.b;
        byte b = this.a;
        try {
            if (r1eVar.E == null) {
                throw null;
            }
            ftd ftdVar = r1eVar.E;
            String packageName = r1eVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            b1e b1eVar = new b1e(kqfVar);
            jsd jsdVar = (jsd) ftdVar;
            Parcel X = jsdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = hsd.a;
            X.writeStrongBinder(b1eVar);
            try {
                jsdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            r1eVar.E(95, 28, w2e.p);
            d0e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            kqfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
