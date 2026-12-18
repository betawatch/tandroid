// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e34 extends a6f {
    public final /* synthetic */ a6f a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public e34(a6f a6fVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = a6fVar;
        this.b = threadPoolExecutor;
    }

    @Override // a6f
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // a6f
    public final void b(zpa zpaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(zpaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
