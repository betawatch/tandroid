// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j04 extends fve {
    public final /* synthetic */ fve a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public j04(fve fveVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = fveVar;
        this.b = threadPoolExecutor;
    }

    @Override // fve
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // fve
    public final void b(o9d o9dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(o9dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
