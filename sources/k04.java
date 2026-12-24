// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
