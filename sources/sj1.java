// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxb b;

    public /* synthetic */ sj1(jxb jxbVar, byte b) {
        this.a = b;
        this.b = jxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.b;
        switch (b) {
            case 0:
                j41.c0(jxbVar);
                break;
            default:
                if (jxbVar != null) {
                    j41.c0(jxbVar);
                    break;
                }
                break;
        }
    }
}
