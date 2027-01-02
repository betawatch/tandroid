// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class boa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ coa b;
    public final /* synthetic */ int c;

    public /* synthetic */ boa(coa coaVar, int i, byte b) {
        this.a = b;
        this.b = coaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        coa coaVar = this.b;
        switch (b) {
            case 0:
                coaVar.post(new boa(coaVar, i, b2));
                break;
            default:
                if (i == coaVar.h) {
                    coaVar.f = false;
                    coaVar.d = true;
                    coaVar.b();
                    break;
                }
                break;
        }
    }
}
