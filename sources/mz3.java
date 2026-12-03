// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mz3 extends vqe {
    public final /* synthetic */ vqe a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public mz3(vqe vqeVar, ThreadPoolExecutor threadPoolExecutor) {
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
    public final void b(hea heaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(heaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
