// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nz3 extends lse {
    public final /* synthetic */ lse a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public nz3(lse lseVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = lseVar;
        this.b = threadPoolExecutor;
    }

    @Override // lse
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // lse
    public final void b(ofa ofaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(ofaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
