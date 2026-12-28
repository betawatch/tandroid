// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class neb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ peb b;
    public final /* synthetic */ nic c;

    public /* synthetic */ neb(peb pebVar, nic nicVar, byte b) {
        this.a = b;
        this.b = pebVar;
        this.c = nicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nic nicVar = this.c;
        peb pebVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < nicVar.stories.size(); i++) {
                    pebVar.l(fj3.n(nicVar.peer), nicVar.stories.get(i));
                }
                break;
            default:
                pebVar.g(fj3.n(nicVar.peer), nicVar);
                break;
        }
    }
}
