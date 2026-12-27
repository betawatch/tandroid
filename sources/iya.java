// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1b b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ iya(s1b s1bVar, boolean z, byte b) {
        this.a = b;
        this.b = s1bVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        s1b s1bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    s1bVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    s1bVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
