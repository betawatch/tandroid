// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np2 b;

    public /* synthetic */ ip2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                np2Var.b0();
                break;
            default:
                es7 notificationCenter = np2Var.getNotificationCenter();
                int i = zg7.s5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
