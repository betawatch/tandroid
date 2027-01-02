// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q68 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd2 b;

    public /* synthetic */ q68(gd2 gd2Var, byte b) {
        this.a = b;
        this.b = gd2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        a78 a78Var;
        v68 v68Var;
        byte b = this.a;
        gd2 gd2Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                v68 v68Var2 = (v68) gd2Var.f;
                cwc cwcVar = num.intValue() == 0 ? null : (cwc) v68Var2.Q.get(num);
                v68Var2.O = cwcVar;
                d78 d78Var = v68Var2.t0;
                pd9 pd9Var = v68Var2.N;
                if (cwcVar != null) {
                    if (pd9Var != null) {
                        break;
                    }
                    i = ((e) d78Var).currentAccount;
                    pd9 pd9Var2 = new pd9(i, v68Var2.O.id, new q68(gd2Var, (byte) 2));
                    pd9Var2.y = true;
                    v68Var2.N = pd9Var2;
                    pd9Var2.r(false);
                } else if (pd9Var != null) {
                    pd9Var.i();
                    v68Var2.N = null;
                }
                v68Var2.e();
                (d78Var.M.getCurrentPosition() == 1 ? d78Var.n : d78Var.h).d();
                break;
            case 1:
                v68 v68Var3 = (v68) gd2Var.f;
                v68Var3.h = ((Integer) obj).intValue();
                v68Var3.r = null;
                v68Var3.s = null;
                v68Var3.M = null;
                v68Var3.j(true);
                v68Var3.i();
                v68Var3.f(true);
                u68 u68Var = v68Var3.H;
                if (u68Var != null) {
                    u68Var.invalidate();
                }
                d78 d78Var2 = v68Var3.t0;
                v68 v68Var4 = d78Var2.n;
                if (v68Var4 != null && (a78Var = v68Var4.a) != null && (v68Var = d78Var2.h) != null) {
                    a78Var.a(v68Var.h);
                    break;
                }
                break;
            default:
                ((v68) gd2Var.f).d();
                break;
        }
    }
}
