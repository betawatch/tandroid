// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g44 extends nqg {
    public final /* synthetic */ nqg a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public g44(nqg nqgVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = nqgVar;
        this.b = threadPoolExecutor;
    }

    @Override // nqg
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // nqg
    public final void b(e4f e4fVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(e4fVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
