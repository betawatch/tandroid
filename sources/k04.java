// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class k04 extends mye {
    public final /* synthetic */ mye a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public k04(mye myeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = myeVar;
        this.b = threadPoolExecutor;
    }

    @Override // mye
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // mye
    public final void b(xcd xcdVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(xcdVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
