// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e57 implements bn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bn
    public final void a(dsb dsbVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pm.h3(new tz6((n57) obj, dsbVar, (byte) 4));
                break;
            case 1:
                pm.h3(new j09((t09) obj, dsbVar));
                break;
            default:
                pm.h3(new npa(obj, (Object) dsbVar, (byte) 22));
                break;
        }
    }
}
