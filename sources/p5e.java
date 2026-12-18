// default package

import android.os.Parcel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p5e {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ p5e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(hxf hxfVar) {
        n8e n8eVar = (n8e) this.b;
        byte b = this.a;
        try {
            if (n8eVar.E == null) {
                throw null;
            }
            f0e f0eVar = n8eVar.E;
            String packageName = n8eVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            x7e x7eVar = new x7e(hxfVar);
            jzd jzdVar = (jzd) f0eVar;
            Parcel X = jzdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = hzd.a;
            X.writeStrongBinder(x7eVar);
            try {
                jzdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            n8eVar.E(95, 28, s9e.p);
            z6e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            hxfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
