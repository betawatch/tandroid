// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class exc implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b61 b;
    public final /* synthetic */ ly0 c;
    public final /* synthetic */ hvb d;

    public /* synthetic */ exc(b61 b61Var, ly0 ly0Var, hvb hvbVar, byte b) {
        this.a = b;
        this.b = b61Var;
        this.c = ly0Var;
        this.d = hvbVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        hvb hvbVar = this.d;
        ly0 ly0Var = this.c;
        b61 b61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                b61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new c41(ly0Var.E, hvbVar).f0(str, false);
                    break;
                } else {
                    ly0Var.dismiss();
                    break;
                }
            default:
                b61Var.setLoading(false);
                if (str == null) {
                    ly0Var.dismiss();
                    break;
                } else {
                    new c41(ly0Var.E, hvbVar).f0(str, false);
                    break;
                }
        }
    }
}
