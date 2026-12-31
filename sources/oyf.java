// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class oyf implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k61 b;
    public final /* synthetic */ sy0 c;
    public final /* synthetic */ wue d;

    public /* synthetic */ oyf(k61 k61Var, sy0 sy0Var, wue wueVar, byte b) {
        this.a = b;
        this.b = k61Var;
        this.c = sy0Var;
        this.d = wueVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        wue wueVar = this.d;
        sy0 sy0Var = this.c;
        k61 k61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                k61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new j41(sy0Var.H, wueVar).g0(str, false);
                    break;
                } else {
                    sy0Var.dismiss();
                    break;
                }
            default:
                k61Var.setLoading(false);
                if (str == null) {
                    sy0Var.dismiss();
                    break;
                } else {
                    new j41(sy0Var.H, wueVar).g0(str, false);
                    break;
                }
        }
    }
}
