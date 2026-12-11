// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tz3 extends bte {
    public final /* synthetic */ bte a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public tz3(bte bteVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = bteVar;
        this.b = threadPoolExecutor;
    }

    @Override // bte
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // bte
    public final void b(k7d k7dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(k7dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
