// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ri3 implements oyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ri3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oyc
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                sw6 sw6Var = ((x2c) obj).d;
                sw6Var.getClass();
                sw6Var.x();
                nd3.c();
                break;
            case 2:
                ((sw6) obj).G();
                break;
            default:
                ((pu2) obj).e();
                break;
        }
    }
}
