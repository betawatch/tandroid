// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class gg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ezc c;

    public /* synthetic */ gg(int i, ezc ezcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = ezcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ezc ezcVar = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                gj7.w1(i).f4(ezcVar, false);
                break;
            case 1:
                ConnectionsManager.lambda$onUnparsedMessageReceived$11(i, ezcVar);
                break;
            default:
                gj7.w1(i).f4(ezcVar, false);
                break;
        }
    }
}
