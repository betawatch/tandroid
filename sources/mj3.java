// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class mj3 implements eke {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // eke
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                wx6 wx6Var = ((dod) obj).d;
                wx6Var.getClass();
                wx6Var.x();
                je3.c();
                break;
            case 2:
                ((wx6) obj).C();
                break;
            default:
                ((kv2) obj).e();
                break;
        }
    }
}
