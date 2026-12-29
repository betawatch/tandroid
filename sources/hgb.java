// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class hgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ igb b;
    public final /* synthetic */ flc c;

    public /* synthetic */ hgb(igb igbVar, flc flcVar, byte b) {
        this.a = b;
        this.b = igbVar;
        this.c = flcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        flc flcVar = this.c;
        igb igbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < flcVar.stories.size(); i++) {
                    igbVar.l(gj3.n(flcVar.peer), flcVar.stories.get(i));
                }
                break;
            default:
                igbVar.g(gj3.n(flcVar.peer), flcVar);
                break;
        }
    }
}
