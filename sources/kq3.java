// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ ubf c;

    public /* synthetic */ kq3(ubf ubfVar, String str) {
        this.c = ubfVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ubfVar.a(str);
                break;
            default:
                nm.h3(new n99(ubfVar, a99.c(str, nm.M(240.0f), y74.c, 0.75f, null), (byte) 9));
                break;
        }
    }

    public /* synthetic */ kq3(String str, ubf ubfVar) {
        this.b = str;
        this.c = ubfVar;
    }
}
