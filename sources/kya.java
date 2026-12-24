// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w0b b;
    public final /* synthetic */ int c;

    public /* synthetic */ kya(w0b w0bVar, int i, byte b) {
        this.a = b;
        this.b = w0bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        w0b w0bVar = this.b;
        switch (b) {
            case 0:
                w0bVar.h.scrollBy(0, i);
                break;
            case 1:
                w0bVar.h.scrollBy(0, i);
                break;
            default:
                w0bVar.h.scrollBy(0, i);
                break;
        }
    }
}
