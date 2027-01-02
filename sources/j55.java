// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class j55 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjf b;

    public /* synthetic */ j55(qjf qjfVar, byte b) {
        this.a = b;
        this.b = qjfVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                qjfVar.a((z55) obj, (String) obj2);
                break;
            default:
                qjfVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
