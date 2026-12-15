// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k04 extends jve {
    public final /* synthetic */ jve a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public k04(jve jveVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = jveVar;
        this.b = threadPoolExecutor;
    }

    @Override // jve
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // jve
    public final void b(s9d s9dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(s9dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
