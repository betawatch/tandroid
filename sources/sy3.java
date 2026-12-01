// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sy3 extends wpe {
    public final /* synthetic */ wpe a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public sy3(wpe wpeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = wpeVar;
        this.b = threadPoolExecutor;
    }

    @Override // wpe
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // wpe
    public final void b(rda rdaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(rdaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
