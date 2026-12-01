// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ruc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ yx0 c;
    public final /* synthetic */ ysb d;

    public /* synthetic */ ruc(o51 o51Var, yx0 yx0Var, ysb ysbVar, byte b) {
        this.a = b;
        this.b = o51Var;
        this.c = yx0Var;
        this.d = ysbVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        ysb ysbVar = this.d;
        yx0 yx0Var = this.c;
        o51 o51Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o51Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new p31(yx0Var.E, ysbVar).f0(str, false);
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
                    new p31(yx0Var.E, ysbVar).f0(str, false);
                    break;
                }
        }
    }
}
