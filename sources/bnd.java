// default package

import android.os.Parcel;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class bnd {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bnd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(vef vefVar) {
        zpd zpdVar = (zpd) this.b;
        byte b = this.a;
        try {
            if (zpdVar.E == null) {
                throw null;
            }
            phd phdVar = zpdVar.E;
            String packageName = zpdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            jpd jpdVar = new jpd(vefVar);
            tgd tgdVar = (tgd) phdVar;
            Parcel X = tgdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = rgd.a;
            X.writeStrongBinder(jpdVar);
            try {
                tgdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            zpdVar.E(95, 28, erd.p);
            lod.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            vefVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
