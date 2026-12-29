// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ y1d c;

    public /* synthetic */ gg(int i, y1d y1dVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = y1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y1d y1dVar = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                mk7.w1(i).d4(y1dVar, false);
                break;
            case 1:
                ConnectionsManager.lambda$onUnparsedMessageReceived$11(i, y1dVar);
                break;
            default:
                mk7.w1(i).d4(y1dVar, false);
                break;
        }
    }
}
