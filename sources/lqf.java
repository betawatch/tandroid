// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class lqf implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w61 b;
    public final /* synthetic */ dz0 c;
    public final /* synthetic */ ule d;

    public /* synthetic */ lqf(w61 w61Var, dz0 dz0Var, ule uleVar, byte b) {
        this.a = b;
        this.b = w61Var;
        this.c = dz0Var;
        this.d = uleVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ule uleVar = this.d;
        dz0 dz0Var = this.c;
        w61 w61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                w61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new v41(dz0Var.H, uleVar).f0(str, false);
                    break;
                } else {
                    dz0Var.dismiss();
                    break;
                }
            default:
                w61Var.setLoading(false);
                if (str == null) {
                    dz0Var.dismiss();
                    break;
                } else {
                    new v41(dz0Var.H, uleVar).f0(str, false);
                    break;
                }
        }
    }
}
