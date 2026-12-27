// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class que implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y71 b;
    public final /* synthetic */ d01 c;
    public final /* synthetic */ bqd d;

    public /* synthetic */ que(y71 y71Var, d01 d01Var, bqd bqdVar, byte b) {
        this.a = b;
        this.b = y71Var;
        this.c = d01Var;
        this.d = bqdVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        bqd bqdVar = this.d;
        d01 d01Var = this.c;
        y71 y71Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                y71Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new w51(d01Var.H, bqdVar).f0(str, false);
                    break;
                } else {
                    d01Var.dismiss();
                    break;
                }
            default:
                y71Var.setLoading(false);
                if (str == null) {
                    d01Var.dismiss();
                    break;
                } else {
                    new w51(d01Var.H, bqdVar).f0(str, false);
                    break;
                }
        }
    }
}
