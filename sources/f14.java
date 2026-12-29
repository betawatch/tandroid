// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f14 extends pmh {
    public final /* synthetic */ pmh a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public f14(pmh pmhVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = pmhVar;
        this.b = threadPoolExecutor;
    }

    @Override // pmh
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // pmh
    public final void b(zia ziaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(ziaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
