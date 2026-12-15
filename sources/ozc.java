// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ozc implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ vy0 c;
    public final /* synthetic */ rxb d;

    public /* synthetic */ ozc(o61 o61Var, vy0 vy0Var, rxb rxbVar, byte b) {
        this.a = b;
        this.b = o61Var;
        this.c = vy0Var;
        this.d = rxbVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        rxb rxbVar = this.d;
        vy0 vy0Var = this.c;
        o61 o61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new m41(vy0Var.E, rxbVar).f0(str, false);
                    break;
                } else {
                    vy0Var.dismiss();
                    break;
                }
            default:
                o61Var.setLoading(false);
                if (str == null) {
                    vy0Var.dismiss();
                    break;
                } else {
                    new m41(vy0Var.E, rxbVar).f0(str, false);
                    break;
                }
        }
    }
}
