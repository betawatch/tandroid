// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sg3 implements lef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lef
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                fs6 fs6Var = ((lie) obj).d;
                fs6Var.getClass();
                fs6Var.y();
                nb3.c();
                break;
            case 2:
                ((fs6) obj).C();
                break;
            default:
                ((ws2) obj).e();
                break;
        }
    }
}
