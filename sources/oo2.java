// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oo2 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro2 b;

    public /* synthetic */ oo2(ro2 ro2Var, byte b) {
        this.a = b;
        this.b = ro2Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ro2 ro2Var = this.b;
        switch (b) {
            case 0:
                bvb bvbVar = (bvb) obj2;
                ro2Var.q.dismiss();
                ro2Var.q = null;
                ro2Var.r = 0;
                if (bvbVar == null) {
                    qo2 qo2Var = ro2Var.h;
                    if (qo2Var != null) {
                        qo2Var.close();
                        break;
                    }
                } else {
                    ro2Var.c.f0(bvbVar, false);
                    break;
                }
                break;
            case 1:
                bid bidVar = (bid) obj;
                ro2Var.m = false;
                if (bidVar != null) {
                    ro2Var.j.addAll(bidVar.requests);
                    String str = bidVar.next_offset;
                    ro2Var.k = str;
                    ro2Var.l = bidVar.total_count;
                    ro2Var.n = str == null;
                    ro2Var.a();
                    qo2 qo2Var2 = ro2Var.h;
                    if (qo2Var2 != null) {
                        qo2Var2.X();
                        break;
                    }
                }
                break;
            default:
                bvb bvbVar2 = (bvb) obj2;
                if (bvbVar2 != null) {
                    ro2Var.c.f0(bvbVar2, false);
                    break;
                }
                break;
        }
    }
}
