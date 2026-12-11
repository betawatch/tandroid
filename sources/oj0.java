// default package

import android.os.Parcel;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oj0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(vkf vkfVar) {
        bwd bwdVar = (bwd) this.b;
        byte b = this.a;
        try {
            if (bwdVar.E == null) {
                throw null;
            }
            rnd rndVar = bwdVar.E;
            String packageName = bwdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            lvd lvdVar = new lvd(vkfVar);
            vmd vmdVar = (vmd) rndVar;
            Parcel X = vmdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = tmd.a;
            X.writeStrongBinder(lvdVar);
            try {
                vmdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            bwdVar.F(95, 28, gxd.p);
            nud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            vkfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
