// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o0b b;
    public final /* synthetic */ int c;

    public /* synthetic */ bya(o0b o0bVar, int i, byte b) {
        this.a = b;
        this.b = o0bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o0b o0bVar = this.b;
        switch (b) {
            case 0:
                o0bVar.h.scrollBy(0, i);
                break;
            case 1:
                o0bVar.h.scrollBy(0, i);
                break;
            default:
                o0bVar.h.scrollBy(0, i);
                break;
        }
    }
}
