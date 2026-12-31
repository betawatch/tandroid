// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class bf3 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                mo6 mo6Var = ((nre) obj).d;
                mo6Var.getClass();
                mo6Var.B();
                y93.c();
                break;
            case 2:
                ((mo6) obj).C();
                break;
            default:
                ((gr2) obj).e();
                break;
        }
    }
}
