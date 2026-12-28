// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class thg {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ thg(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(i9i i9iVar) {
        rkg rkgVar = (rkg) this.b;
        byte b = this.a;
        try {
            if (rkgVar.E == null) {
                throw null;
            }
            icg icgVar = rkgVar.E;
            String packageName = rkgVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            bkg bkgVar = new bkg(i9iVar);
            mbg mbgVar = (mbg) icgVar;
            Parcel X = mbgVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = kbg.a;
            X.writeStrongBinder(bkgVar);
            try {
                mbgVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            rkgVar.E(95, 28, wlg.p);
            djg.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            i9iVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
