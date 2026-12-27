// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1b b;
    public final /* synthetic */ int c;

    public /* synthetic */ cya(s1b s1bVar, int i, byte b) {
        this.a = b;
        this.b = s1bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s1b s1bVar = this.b;
        switch (b) {
            case 0:
                s1bVar.a1(i, s1bVar.c1, s1bVar.k1);
                break;
            case 1:
                s1bVar.t1(i, false);
                break;
            case 2:
                s1bVar.u1(i);
                break;
            case 3:
                s1bVar.b1(i, s1bVar.c1, s1bVar.k1);
                break;
            default:
                s1bVar.u1(i);
                break;
        }
    }
}
