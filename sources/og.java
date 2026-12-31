// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class og implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ g8d c;

    public /* synthetic */ og(int i, g8d g8dVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = g8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g8d g8dVar = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                gg7.w1(i).d4(g8dVar, false);
                break;
            case 1:
                ConnectionsManager.lambda$onUnparsedMessageReceived$11(i, g8dVar);
                break;
            default:
                gg7.w1(i).d4(g8dVar, false);
                break;
        }
    }
}
