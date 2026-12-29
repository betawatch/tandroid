// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lra b;
    public final /* synthetic */ int c;

    public /* synthetic */ lpa(lra lraVar, int i, byte b) {
        this.a = b;
        this.b = lraVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lra lraVar = this.b;
        switch (b) {
            case 0:
                lraVar.h.scrollBy(0, i);
                break;
            case 1:
                lraVar.h.scrollBy(0, i);
                break;
            default:
                lraVar.h.scrollBy(0, i);
                break;
        }
    }
}
