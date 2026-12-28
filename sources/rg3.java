// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rg3 implements paf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // paf
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                gxe gxeVar = ((pfe) obj).d;
                gxeVar.getClass();
                gxeVar.v();
                mb3.c();
                break;
            case 2:
                ((gxe) obj).C();
                break;
            default:
                ((vs2) obj).e();
                break;
        }
    }
}
