// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ovc implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a61 b;
    public final /* synthetic */ ky0 c;
    public final /* synthetic */ stb d;

    public /* synthetic */ ovc(a61 a61Var, ky0 ky0Var, stb stbVar, byte b) {
        this.a = b;
        this.b = a61Var;
        this.c = ky0Var;
        this.d = stbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        stb stbVar = this.d;
        ky0 ky0Var = this.c;
        a61 a61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                a61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new b41(ky0Var.E, stbVar).f0(str, false);
                    break;
                } else {
                    ky0Var.dismiss();
                    break;
                }
            default:
                a61Var.setLoading(false);
                if (str == null) {
                    ky0Var.dismiss();
                    break;
                } else {
                    new b41(ky0Var.E, stbVar).f0(str, false);
                    break;
                }
        }
    }
}
