// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g68 implements xjf {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g68(d78 d78Var, xk xkVar, kxc kxcVar, long j, e68 e68Var) {
        this.e = d78Var;
        this.b = xkVar;
        this.c = kxcVar;
        this.d = j;
        this.f = e68Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((d78) obj5).O0((xk) obj4, (kxc) obj3, this.d, (e68) obj2, (oqd) obj);
                break;
            case 1:
                yd9 yd9Var = (yd9) obj5;
                xk xkVar = (xk) obj4;
                kxc kxcVar = (kxc) obj3;
                oqd oqdVar = (oqd) obj;
                ((bf) obj2).dismiss();
                if (oqdVar != null) {
                    gsa gsaVar = new gsa(xkVar, oqdVar);
                    Context context = yd9Var.getContext();
                    ave aveVar = yd9Var.K0;
                    int i = yd9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(kxcVar.title);
                    sb.append(" #");
                    String n = tm6.n(kxcVar.num, ',', sb);
                    long j = this.d;
                    new hsa(context, aveVar, kxcVar, gsaVar, i, j, n, true, new rw4(yd9Var, kxcVar, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((bta) obj5).i1(this.d, (ird) obj4, longValue, (o11) obj, (mz4) obj2);
                break;
        }
    }

    public /* synthetic */ g68(yd9 yd9Var, bf bfVar, xk xkVar, kxc kxcVar, long j) {
        this.e = yd9Var;
        this.f = bfVar;
        this.b = xkVar;
        this.c = kxcVar;
        this.d = j;
    }

    public /* synthetic */ g68(bta btaVar, long j, ird irdVar, Long l, mz4 mz4Var) {
        this.e = btaVar;
        this.d = j;
        this.b = irdVar;
        this.c = l;
        this.f = mz4Var;
    }
}
