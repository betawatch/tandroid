// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rx3 extends ome {
    public final /* synthetic */ ome a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public rx3(ome omeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = omeVar;
        this.b = threadPoolExecutor;
    }

    @Override // ome
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // ome
    public final void b(hba hbaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(hbaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
