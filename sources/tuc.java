// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tuc implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ yx0 c;
    public final /* synthetic */ atb d;

    public /* synthetic */ tuc(o51 o51Var, yx0 yx0Var, atb atbVar, byte b) {
        this.a = b;
        this.b = o51Var;
        this.c = yx0Var;
        this.d = atbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        atb atbVar = this.d;
        yx0 yx0Var = this.c;
        o51 o51Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o51Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new p31(yx0Var.E, atbVar).f0(str, false);
                    break;
                } else {
                    yx0Var.dismiss();
                    break;
                }
            default:
                o51Var.setLoading(false);
                if (str == null) {
                    yx0Var.dismiss();
                    break;
                } else {
                    new p31(yx0Var.E, atbVar).f0(str, false);
                    break;
                }
        }
    }
}
