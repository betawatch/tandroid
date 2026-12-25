// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class nbd implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d81 b;
    public final /* synthetic */ h01 c;
    public final /* synthetic */ z6c d;

    public /* synthetic */ nbd(d81 d81Var, h01 h01Var, z6c z6cVar, byte b) {
        this.a = b;
        this.b = d81Var;
        this.c = h01Var;
        this.d = z6cVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        z6c z6cVar = this.d;
        h01 h01Var = this.c;
        d81 d81Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                d81Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new b61(h01Var.H, z6cVar).f0(str, false);
                    break;
                } else {
                    h01Var.dismiss();
                    break;
                }
            default:
                d81Var.setLoading(false);
                if (str == null) {
                    h01Var.dismiss();
                    break;
                } else {
                    new b61(h01Var.H, z6cVar).f0(str, false);
                    break;
                }
        }
    }
}
