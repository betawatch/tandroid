// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class asc implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ nx0 c;
    public final /* synthetic */ kqb d;

    public /* synthetic */ asc(d51 d51Var, nx0 nx0Var, kqb kqbVar, byte b) {
        this.a = b;
        this.b = d51Var;
        this.c = nx0Var;
        this.d = kqbVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        kqb kqbVar = this.d;
        nx0 nx0Var = this.c;
        d51 d51Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                d51Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new e31(nx0Var.F, kqbVar).f0(str, false);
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
                    new e31(nx0Var.F, kqbVar).f0(str, false);
                    break;
                }
        }
    }
}
