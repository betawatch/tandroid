// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nvc implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a61 b;
    public final /* synthetic */ ky0 c;
    public final /* synthetic */ rtb d;

    public /* synthetic */ nvc(a61 a61Var, ky0 ky0Var, rtb rtbVar, byte b) {
        this.a = b;
        this.b = a61Var;
        this.c = ky0Var;
        this.d = rtbVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        rtb rtbVar = this.d;
        ky0 ky0Var = this.c;
        a61 a61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                a61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new b41(ky0Var.E, rtbVar).f0(str, false);
                    break;
                } else {
                    ky0Var.dismiss();
                    break;
                }
            default:
                a61Var.setLoading(false);
                if (str == null) {
                    ky0Var.dismiss();
                    break;
                } else {
                    new b41(ky0Var.E, rtbVar).f0(str, false);
                    break;
                }
        }
    }
}
