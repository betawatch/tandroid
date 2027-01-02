// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lyf implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e61 b;
    public final /* synthetic */ ny0 c;
    public final /* synthetic */ ave d;

    public /* synthetic */ lyf(e61 e61Var, ny0 ny0Var, ave aveVar, byte b) {
        this.a = b;
        this.b = e61Var;
        this.c = ny0Var;
        this.d = aveVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        ave aveVar = this.d;
        ny0 ny0Var = this.c;
        e61 e61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                e61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new d41(ny0Var.H, aveVar).g0(str, false);
                    break;
                } else {
                    ny0Var.dismiss();
                    break;
                }
            default:
                e61Var.setLoading(false);
                if (str == null) {
                    ny0Var.dismiss();
                    break;
                } else {
                    new d41(ny0Var.H, aveVar).g0(str, false);
                    break;
                }
        }
    }
}
