// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w7f b;
    public final /* synthetic */ String c;

    public /* synthetic */ nye(w7f w7fVar, String str, byte b) {
        this.a = b;
        this.b = w7fVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                w7fVar.a(str, Boolean.FALSE);
                break;
            case 1:
                w7fVar.a(null, str);
                break;
            case 2:
                w7fVar.a(null, str);
                break;
            default:
                w7fVar.a(null, str);
                break;
        }
    }
}
