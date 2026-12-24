// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ry9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0a b;
    public final /* synthetic */ int c;

    public /* synthetic */ ry9(b0a b0aVar, int i, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                b0aVar.m4(i);
                break;
            case 1:
                b0aVar.l4(i);
                break;
            case 2:
                b0aVar.n4(i);
                break;
            default:
                b0aVar.scrollBy(0, i);
                break;
        }
    }
}
