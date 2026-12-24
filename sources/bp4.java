// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o0c b;

    public /* synthetic */ bp4(o0c o0cVar, byte b) {
        this.a = b;
        this.b = o0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o0c o0cVar = this.b;
        switch (b) {
            case 0:
                xw7.e().k(xw7.B4, o0cVar, Boolean.TRUE, null, -1);
                break;
            default:
                o0cVar.r();
                break;
        }
    }
}
