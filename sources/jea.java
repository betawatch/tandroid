// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ega b;
    public final /* synthetic */ int c;

    public /* synthetic */ jea(ega egaVar, int i, byte b) {
        this.a = b;
        this.b = egaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ega egaVar = this.b;
        switch (b) {
            case 0:
                egaVar.h.scrollBy(0, i);
                break;
            case 1:
                egaVar.h.scrollBy(0, i);
                break;
            default:
                egaVar.h.scrollBy(0, i);
                break;
        }
    }
}
