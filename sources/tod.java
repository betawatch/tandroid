// default package

import android.os.Parcel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tod {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tod(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(ngf ngfVar) {
        rrd rrdVar = (rrd) this.b;
        byte b = this.a;
        try {
            if (rrdVar.E == null) {
                throw null;
            }
            hjd hjdVar = rrdVar.E;
            String packageName = rrdVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            brd brdVar = new brd(ngfVar);
            lid lidVar = (lid) hjdVar;
            Parcel X = lidVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = jid.a;
            X.writeStrongBinder(brdVar);
            try {
                lidVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            rrdVar.E(95, 28, wsd.p);
            dqd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            ngfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
