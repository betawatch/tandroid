// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ux3 extends qoe {
    public final /* synthetic */ qoe a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public ux3(qoe qoeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = qoeVar;
        this.b = threadPoolExecutor;
    }

    @Override // qoe
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // qoe
    public final void b(nca ncaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(ncaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
