// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class l5b implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m5b b;

    public /* synthetic */ l5b(m5b m5bVar, byte b) {
        this.a = b;
        this.b = m5bVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        m5b m5bVar = this.b;
        jpd jpdVar = (jpd) obj;
        switch (b) {
            case 0:
                m5bVar.d(jpdVar);
                break;
            default:
                m5bVar.b(jpdVar);
                break;
        }
    }
}
