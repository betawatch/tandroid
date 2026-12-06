// default package

import android.os.Parcel;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ij0 {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ij0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(kkf kkfVar) {
        pvd pvdVar = (pvd) this.b;
        byte b = this.a;
        try {
            if (pvdVar.E == null) {
                throw null;
            }
            fnd fndVar = pvdVar.E;
            String packageName = pvdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            zud zudVar = new zud(kkfVar);
            jmd jmdVar = (jmd) fndVar;
            Parcel X = jmdVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = hmd.a;
            X.writeStrongBinder(zudVar);
            try {
                jmdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            pvdVar.F(95, 28, uwd.p);
            bud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            kkfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
