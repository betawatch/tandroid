// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rz3 extends qse {
    public final /* synthetic */ qse a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public rz3(qse qseVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = qseVar;
        this.b = threadPoolExecutor;
    }

    @Override // qse
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // qse
    public final void b(zfa zfaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(zfaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
