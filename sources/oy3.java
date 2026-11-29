// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oy3 extends ene {
    public final /* synthetic */ ene a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public oy3(ene eneVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = eneVar;
        this.b = threadPoolExecutor;
    }

    @Override // ene
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // ene
    public final void b(nba nbaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(nbaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
