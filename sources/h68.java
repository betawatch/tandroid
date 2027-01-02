// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h68 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ fq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h68(fq7 fq7Var, Object obj, kxc kxcVar, long j, Object obj2, byte b) {
        this.a = b;
        this.d = fq7Var;
        this.e = obj;
        this.b = kxcVar;
        this.c = j;
        this.f = obj2;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        fq7 fq7Var = this.d;
        switch (b) {
            case 0:
                ((d78) fq7Var).P0((boolean[]) obj4, this.b, this.c, (e68) obj3, (gsa) obj, (o11) obj2);
                break;
            default:
                bta btaVar = (bta) fq7Var;
                uy4 uy4Var = (uy4) obj3;
                ((o11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    pra praVar = btaVar.O2;
                    if (praVar != null) {
                        praVar.a(this.b, this.c, uy4Var != null);
                    }
                    if (uy4Var != null) {
                        pm.h3(new ny4(uy4Var, (byte) 3));
                        btaVar.P0 = true;
                    }
                    btaVar.dismiss();
                    break;
                }
                break;
        }
    }
}
