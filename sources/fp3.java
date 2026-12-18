// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mp3 b;

    public /* synthetic */ fp3(mp3 mp3Var, byte b) {
        this.a = b;
        this.b = mp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mp3 mp3Var = this.b;
        switch (b) {
            case 0:
                for (ap3 ap3Var : mp3Var.V.i0) {
                    ((ug6) ap3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                mp3Var.K();
                break;
        }
    }
}
