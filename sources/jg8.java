// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bmb b;

    public /* synthetic */ jg8(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                bmbVar.dismiss();
                break;
            case 1:
                bmbVar.dismiss();
                break;
            default:
                bmbVar.onBackPressed();
                break;
        }
    }
}
