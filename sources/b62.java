// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b62 implements i42, te, fg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;

    public /* synthetic */ b62(xjf xjfVar, byte b) {
        this.a = b;
        this.b = xjfVar;
    }

    @Override // fg7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // i42
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        this.b.a(new vj8(fecVar));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        xjf xjfVar = this.b;
        switch (b) {
            case 1:
                if (xjfVar != null) {
                    xjfVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                xjfVar.a(bfVar.h(i, true, true));
                break;
        }
    }
}
