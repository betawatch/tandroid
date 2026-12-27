// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ qhe c;

    public /* synthetic */ kt3(qhe qheVar, String str) {
        this.c = qheVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                qheVar.a(str);
                break;
            default:
                an.h3(new wg9(qheVar, gg9.c(str, an.M(240.0f), nb4.c, 0.75f, null), (byte) 7));
                break;
        }
    }

    public /* synthetic */ kt3(String str, qhe qheVar) {
        this.b = str;
        this.c = qheVar;
    }
}
