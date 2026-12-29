// default package

import android.os.Parcel;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class nlg {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nlg(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(bdi bdiVar) {
        log logVar = (log) this.b;
        byte b = this.a;
        try {
            if (logVar.E == null) {
                throw null;
            }
            cgg cggVar = logVar.E;
            String packageName = logVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            vng vngVar = new vng(bdiVar);
            gfg gfgVar = (gfg) cggVar;
            Parcel X = gfgVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = efg.a;
            X.writeStrongBinder(vngVar);
            try {
                gfgVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            logVar.E(95, 28, qpg.p);
            xmg.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            bdiVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
