// default package

import android.os.Parcel;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(ekf ekfVar) {
        kvd kvdVar = (kvd) this.b;
        byte b = this.a;
        try {
            if (kvdVar.E == null) {
                throw null;
            }
            and andVar = kvdVar.E;
            String packageName = kvdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            uud uudVar = new uud(ekfVar);
            emd emdVar = (emd) andVar;
            Parcel X = emdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = cmd.a;
            X.writeStrongBinder(uudVar);
            try {
                emdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            kvdVar.F(95, 28, pwd.p);
            wtd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            ekfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
