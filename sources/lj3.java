// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj3 implements pie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pie
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                s4e s4eVar = ((umd) obj).d;
                s4eVar.getClass();
                s4eVar.u();
                ie3.c();
                break;
            case 2:
                ((s4e) obj).C();
                break;
            default:
                ((jv2) obj).e();
                break;
        }
    }
}
