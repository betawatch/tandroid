// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qc1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v8b b;

    public /* synthetic */ qc1(v8b v8bVar, byte b) {
        this.a = b;
        this.b = v8bVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        v8b v8bVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                v8bVar.setPeriod(num.intValue());
                xjf xjfVar = v8bVar.E1;
                if (xjfVar != null) {
                    xjfVar.a(num);
                    break;
                }
                break;
            default:
                xjf xjfVar2 = v8bVar.F1;
                if (xjfVar2 != null) {
                    xjfVar2.a(num);
                    break;
                }
                break;
        }
    }
}
