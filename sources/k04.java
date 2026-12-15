// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k04 extends hve {
    public final /* synthetic */ hve a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public k04(hve hveVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = hveVar;
        this.b = threadPoolExecutor;
    }

    @Override // hve
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // hve
    public final void b(q9d q9dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(q9dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
