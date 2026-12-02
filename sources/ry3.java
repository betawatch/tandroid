// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
