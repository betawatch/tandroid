// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ xjf c;

    public /* synthetic */ ln3(xjf xjfVar, String str) {
        this.c = xjfVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjf xjfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                xjfVar.a(str);
                break;
            default:
                pm.h3(new u09(xjfVar, i09.c(str, pm.M(240.0f), g44.c, 0.75f, null), (byte) 9));
                break;
        }
    }

    public /* synthetic */ ln3(String str, xjf xjfVar) {
        this.b = str;
        this.c = xjfVar;
    }
}
