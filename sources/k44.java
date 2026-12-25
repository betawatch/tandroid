// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k44 extends j7f {
    public final /* synthetic */ j7f a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public k44(j7f j7fVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = j7fVar;
        this.b = threadPoolExecutor;
    }

    @Override // j7f
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // j7f
    public final void b(qqa qqaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(qqaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
