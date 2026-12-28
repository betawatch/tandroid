// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e14 extends xih {
    public final /* synthetic */ xih a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public e14(xih xihVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = xihVar;
        this.b = threadPoolExecutor;
    }

    @Override // xih
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // xih
    public final void b(fha fhaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(fhaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
