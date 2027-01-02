// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ k8d c;

    public /* synthetic */ rg(int i, k8d k8dVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = k8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k8d k8dVar = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                rd7.w1(i).d4(k8dVar, false);
                break;
            case 1:
                ConnectionsManager.lambda$onUnparsedMessageReceived$11(i, k8dVar);
                break;
            default:
                rd7.w1(i).d4(k8dVar, false);
                break;
        }
    }
}
