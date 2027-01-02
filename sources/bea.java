// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dea b;

    public /* synthetic */ bea(dea deaVar, byte b) {
        this.a = b;
        this.b = deaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        dea deaVar = this.b;
        switch (b) {
            case 0:
                deaVar.post(new bea(deaVar, b2));
                break;
            default:
                deaVar.f0.N0 = true;
                deaVar.L.clear();
                deaVar.M.clear();
                deaVar.N.clear();
                deaVar.invalidate();
                break;
        }
    }
}
