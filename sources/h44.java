// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h44 extends yrg {
    public final /* synthetic */ yrg a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public h44(yrg yrgVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = yrgVar;
        this.b = threadPoolExecutor;
    }

    @Override // yrg
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // yrg
    public final void b(t5f t5fVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(t5fVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
