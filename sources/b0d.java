// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0d implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ vy0 c;
    public final /* synthetic */ cyb d;

    public /* synthetic */ b0d(o61 o61Var, vy0 vy0Var, cyb cybVar, byte b) {
        this.a = b;
        this.b = o61Var;
        this.c = vy0Var;
        this.d = cybVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        cyb cybVar = this.d;
        vy0 vy0Var = this.c;
        o61 o61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new m41(vy0Var.E, cybVar).f0(str, false);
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
                    new m41(vy0Var.E, cybVar).f0(str, false);
                    break;
                }
        }
    }
}
