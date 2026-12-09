// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eyc implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ vy0 c;
    public final /* synthetic */ iwb d;

    public /* synthetic */ eyc(l61 l61Var, vy0 vy0Var, iwb iwbVar, byte b) {
        this.a = b;
        this.b = l61Var;
        this.c = vy0Var;
        this.d = iwbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        iwb iwbVar = this.d;
        vy0 vy0Var = this.c;
        l61 l61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new m41(vy0Var.E, iwbVar).f0(str, false);
                    break;
                } else {
                    vy0Var.dismiss();
                    break;
                }
            default:
                l61Var.setLoading(false);
                if (str == null) {
                    vy0Var.dismiss();
                    break;
                } else {
                    new m41(vy0Var.E, iwbVar).f0(str, false);
                    break;
                }
        }
    }
}
