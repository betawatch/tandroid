// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go2 b;

    public /* synthetic */ bo2(go2 go2Var, byte b) {
        this.a = b;
        this.b = go2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                go2Var.i0();
                break;
            default:
                ws7 notificationCenter = go2Var.getNotificationCenter();
                int i = gg7.A5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
