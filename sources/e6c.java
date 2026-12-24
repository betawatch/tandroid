// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m6c b;

    public /* synthetic */ e6c(m6c m6cVar, byte b) {
        this.a = b;
        this.b = m6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m6c m6cVar = this.b;
        switch (b) {
            case 0:
                m6cVar.b(false);
                break;
            case 1:
                m6cVar.c();
                break;
            default:
                m6cVar.b(false);
                break;
        }
    }
}
