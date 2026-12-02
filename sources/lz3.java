// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lz3 extends wqe {
    public final /* synthetic */ wqe a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public lz3(wqe wqeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = wqeVar;
        this.b = threadPoolExecutor;
    }

    @Override // wqe
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // wqe
    public final void b(hea heaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(heaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
