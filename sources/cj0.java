// default package

import android.os.Parcel;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(qif qifVar) {
        vtd vtdVar = (vtd) this.b;
        byte b = this.a;
        try {
            if (vtdVar.E == null) {
                throw null;
            }
            lld lldVar = vtdVar.E;
            String packageName = vtdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            ftd ftdVar = new ftd(qifVar);
            pkd pkdVar = (pkd) lldVar;
            Parcel X = pkdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = nkd.a;
            X.writeStrongBinder(ftdVar);
            try {
                pkdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            vtdVar.F(95, 28, avd.p);
            hsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            qifVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
