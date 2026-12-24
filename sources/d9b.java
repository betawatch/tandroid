// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;
    public final /* synthetic */ int c;

    public /* synthetic */ d9b(e9b e9bVar, int i, byte b) {
        this.a = b;
        this.b = e9bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                e9bVar.post(new d9b(e9bVar, i, b2));
                break;
            default:
                if (i == e9bVar.h) {
                    e9bVar.f = false;
                    e9bVar.d = true;
                    e9bVar.b();
                    break;
                }
                break;
        }
    }
}
