// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class lxc implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g61 b;
    public final /* synthetic */ qy0 c;
    public final /* synthetic */ nvb d;

    public /* synthetic */ lxc(g61 g61Var, qy0 qy0Var, nvb nvbVar, byte b) {
        this.a = b;
        this.b = g61Var;
        this.c = qy0Var;
        this.d = nvbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        nvb nvbVar = this.d;
        qy0 qy0Var = this.c;
        g61 g61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                g61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new h41(qy0Var.E, nvbVar).f0(str, false);
                    break;
                } else {
                    qy0Var.dismiss();
                    break;
                }
            default:
                g61Var.setLoading(false);
                if (str == null) {
                    qy0Var.dismiss();
                    break;
                } else {
                    new h41(qy0Var.E, nvbVar).f0(str, false);
                    break;
                }
        }
    }
}
