// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj1 b;

    public /* synthetic */ fj1(zj1 zj1Var, byte b) {
        this.a = b;
        this.b = zj1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        zj1 zj1Var = this.b;
        switch (b) {
            case 0:
                i4h.u(zj1Var.getContext(), md6.M0(2131748005, null));
                break;
            case 1:
                i4h.u(zj1Var.getContext(), md6.M0(2131747971, null));
                break;
            case 2:
                ogf ogfVar = zj1Var.a1;
                if (ogfVar != null) {
                    boolean z = zj1Var.i0;
                    ogfVar.j3.O((zj1Var.U0 != -1) == zj1Var.d1.a());
                    if (z && zj1Var.U0 != -1) {
                        zj1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                int i = zj1Var.r0;
                pm.r(zj1Var.v1);
                if (zj1Var.m1 != zj1Var.n1) {
                    l3e l3eVar = new l3e();
                    l3eVar.channel = rd7.w1(i).j1(-zj1Var.s0);
                    l3eVar.restricted = zj1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(l3eVar, new jj1(zj1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 4:
                zj1Var.n1 = zj1Var.m1;
                break;
            case 5:
                zj1Var.b1.setVisibility(8);
                break;
            case 6:
                zj1Var.M0.setLoading(false);
                break;
            default:
                zj1Var.b1.setVisibility(8);
                break;
        }
    }
}
