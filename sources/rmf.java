// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rmf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v61 b;
    public final /* synthetic */ dz0 c;
    public final /* synthetic */ wie d;

    public /* synthetic */ rmf(v61 v61Var, dz0 dz0Var, wie wieVar, byte b) {
        this.a = b;
        this.b = v61Var;
        this.c = dz0Var;
        this.d = wieVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        wie wieVar = this.d;
        dz0 dz0Var = this.c;
        v61 v61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                v61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new u41(dz0Var.H, wieVar).f0(str, false);
                    break;
                } else {
                    dz0Var.dismiss();
                    break;
                }
            default:
                v61Var.setLoading(false);
                if (str == null) {
                    dz0Var.dismiss();
                    break;
                } else {
                    new u41(dz0Var.H, wieVar).f0(str, false);
                    break;
                }
        }
    }
}
