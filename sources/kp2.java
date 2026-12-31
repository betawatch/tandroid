// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kp2 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np2 b;

    public /* synthetic */ kp2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                jxb jxbVar = (jxb) obj2;
                np2Var.q.dismiss();
                np2Var.q = null;
                np2Var.r = 0;
                if (jxbVar == null) {
                    mp2 mp2Var = np2Var.h;
                    if (mp2Var != null) {
                        mp2Var.close();
                        break;
                    }
                } else {
                    np2Var.c.f0(jxbVar, false);
                    break;
                }
                break;
            case 1:
                xhd xhdVar = (xhd) obj;
                np2Var.m = false;
                if (xhdVar != null) {
                    np2Var.j.addAll(xhdVar.requests);
                    String str = xhdVar.next_offset;
                    np2Var.k = str;
                    np2Var.l = xhdVar.total_count;
                    np2Var.n = str == null;
                    np2Var.a();
                    mp2 mp2Var2 = np2Var.h;
                    if (mp2Var2 != null) {
                        mp2Var2.D0();
                        break;
                    }
                }
                break;
            default:
                jxb jxbVar2 = (jxb) obj2;
                if (jxbVar2 != null) {
                    np2Var.c.f0(jxbVar2, false);
                    break;
                }
                break;
        }
    }
}
