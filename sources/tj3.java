// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class tj3 implements nzc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nzc
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                rlc rlcVar = ((s3c) obj).d;
                rlcVar.getClass();
                rlcVar.u();
                pe3.c();
                break;
            case 2:
                ((rlc) obj).J();
                break;
            default:
                ((qv2) obj).e();
                break;
        }
    }
}
