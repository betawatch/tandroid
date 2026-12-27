// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ ege c;

    public /* synthetic */ jt3(ege egeVar, String str) {
        this.c = egeVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ege egeVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                egeVar.a(str);
                break;
            default:
                an.h3(new eg9(egeVar, gf9.c(str, an.M(240.0f), mb4.c, 0.75f, null), (byte) 4));
                break;
        }
    }

    public /* synthetic */ jt3(String str, ege egeVar) {
        this.b = str;
        this.c = egeVar;
    }
}
