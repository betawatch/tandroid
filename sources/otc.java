// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class otc implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ nx0 c;
    public final /* synthetic */ trb d;

    public /* synthetic */ otc(d51 d51Var, nx0 nx0Var, trb trbVar, byte b) {
        this.a = b;
        this.b = d51Var;
        this.c = nx0Var;
        this.d = trbVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        trb trbVar = this.d;
        nx0 nx0Var = this.c;
        d51 d51Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                d51Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new e31(nx0Var.F, trbVar).f0(str, false);
                    break;
                } else {
                    nx0Var.dismiss();
                    break;
                }
            default:
                d51Var.setLoading(false);
                if (str == null) {
                    nx0Var.dismiss();
                    break;
                } else {
                    new e31(nx0Var.F, trbVar).f0(str, false);
                    break;
                }
        }
    }
}
