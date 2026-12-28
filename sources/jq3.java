// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ d8f c;

    public /* synthetic */ jq3(d8f d8fVar, String str) {
        this.c = d8fVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                d8fVar.a(str);
                break;
            default:
                nm.h3(new e89(d8fVar, g79.c(str, nm.M(240.0f), x74.c, 0.75f, null), (byte) 4));
                break;
        }
    }

    public /* synthetic */ jq3(String str, d8f d8fVar) {
        this.b = str;
        this.c = d8fVar;
    }
}
