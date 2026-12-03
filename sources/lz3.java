// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lz3 extends vqe {
    public final /* synthetic */ vqe a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public lz3(vqe vqeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = vqeVar;
        this.b = threadPoolExecutor;
    }

    @Override // vqe
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // vqe
    public final void b(gea geaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(geaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
