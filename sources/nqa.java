// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class nqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fva b;
    public final /* synthetic */ kxc c;

    public /* synthetic */ nqa(fva fvaVar, kxc kxcVar, byte b) {
        this.a = b;
        this.b = fvaVar;
        this.c = kxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kxc kxcVar = this.c;
        fva fvaVar = this.b;
        switch (b) {
            case 0:
                if (fvaVar instanceof pd9) {
                    ((pd9) fvaVar).t(kxcVar);
                    break;
                }
                break;
            default:
                if (fvaVar instanceof pd9) {
                    ((pd9) fvaVar).t(kxcVar);
                    break;
                }
                break;
        }
    }
}
