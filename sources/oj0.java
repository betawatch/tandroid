// default package

import android.os.Parcel;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(bnf bnfVar) {
        hyd hydVar = (hyd) this.b;
        byte b = this.a;
        try {
            if (hydVar.E == null) {
                throw null;
            }
            xpd xpdVar = hydVar.E;
            String packageName = hydVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            qxd qxdVar = new qxd(bnfVar);
            bpd bpdVar = (bpd) xpdVar;
            Parcel X = bpdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = zod.a;
            X.writeStrongBinder(qxdVar);
            try {
                bpdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            hydVar.F(95, 28, mzd.p);
            swd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            bnfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
