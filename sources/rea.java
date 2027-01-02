// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yga b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ rea(yga ygaVar, boolean z, byte b) {
        this.a = b;
        this.b = ygaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        yga ygaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ygaVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    ygaVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
