// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ovc implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b61 b;
    public final /* synthetic */ ly0 c;
    public final /* synthetic */ stb d;

    public /* synthetic */ ovc(b61 b61Var, ly0 ly0Var, stb stbVar, byte b) {
        this.a = b;
        this.b = b61Var;
        this.c = ly0Var;
        this.d = stbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        stb stbVar = this.d;
        ly0 ly0Var = this.c;
        b61 b61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                b61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new c41(ly0Var.E, stbVar).f0(str, false);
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
                    new c41(ly0Var.E, stbVar).f0(str, false);
                    break;
                }
        }
    }
}
