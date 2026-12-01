// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ry3 extends xpe {
    public final /* synthetic */ xpe a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public ry3(xpe xpeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = xpeVar;
        this.b = threadPoolExecutor;
    }

    @Override // xpe
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // xpe
    public final void b(sda sdaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(sdaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
