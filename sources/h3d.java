// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h3d implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ ry0 c;
    public final /* synthetic */ k0c d;

    public /* synthetic */ h3d(l61 l61Var, ry0 ry0Var, k0c k0cVar, byte b) {
        this.a = b;
        this.b = l61Var;
        this.c = ry0Var;
        this.d = k0cVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        k0c k0cVar = this.d;
        ry0 ry0Var = this.c;
        l61 l61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new j41(ry0Var.E, k0cVar).f0(str, false);
                    break;
                } else {
                    ry0Var.dismiss();
                    break;
                }
            default:
                l61Var.setLoading(false);
                if (str == null) {
                    ry0Var.dismiss();
                    break;
                } else {
                    new j41(ry0Var.E, k0cVar).f0(str, false);
                    break;
                }
        }
    }
}
