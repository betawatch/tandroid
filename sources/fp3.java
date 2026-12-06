// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ mkc c;

    public /* synthetic */ fp3(mkc mkcVar, String str) {
        this.c = mkcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                mkcVar.a(str);
                break;
            default:
                ul.e3(new zy8(mkcVar, u59.c(str, ul.M(240.0f), x64.c, 0.75f, null), (byte) 16));
                break;
        }
    }

    public /* synthetic */ fp3(String str, mkc mkcVar) {
        this.b = str;
        this.c = mkcVar;
    }
}
