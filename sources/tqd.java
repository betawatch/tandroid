// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tqd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vqd b;
    public final /* synthetic */ uqd c;

    public /* synthetic */ tqd(vqd vqdVar, uqd uqdVar, byte b) {
        this.a = b;
        this.b = vqdVar;
        this.c = uqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uqd uqdVar = this.c;
        vqd vqdVar = this.b;
        switch (b) {
            case 0:
                vqdVar.a(uqdVar);
                break;
            case 1:
                vqdVar.a(uqdVar);
                break;
            default:
                vqdVar.a(uqdVar);
                break;
        }
    }
}
