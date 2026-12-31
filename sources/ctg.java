// default package

import android.os.Parcel;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ctg {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ctg(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(oki okiVar) {
        awg awgVar = (awg) this.b;
        byte b = this.a;
        try {
            if (awgVar.E == null) {
                throw null;
            }
            rng rngVar = awgVar.E;
            String packageName = awgVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            kvg kvgVar = new kvg(okiVar);
            vmg vmgVar = (vmg) rngVar;
            Parcel X = vmgVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = tmg.a;
            X.writeStrongBinder(kvgVar);
            try {
                vmgVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            awgVar.E(95, 28, exg.p);
            mug.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            okiVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
