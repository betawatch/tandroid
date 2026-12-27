// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pte implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ute b;
    public final /* synthetic */ int c;

    public /* synthetic */ pte(ute uteVar, int i, byte b) {
        this.a = b;
        this.b = uteVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ute uteVar = this.b;
        switch (b) {
            case 0:
                an.h3(new pte(uteVar, i, (byte) 2));
                break;
            case 1:
                an.h3(new pte(uteVar, i, (byte) 3));
                break;
            case 2:
                uteVar.c(i);
                break;
            default:
                uteVar.a(i);
                break;
        }
    }
}
