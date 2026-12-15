// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h04 extends vue {
    public final /* synthetic */ vue a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public h04(vue vueVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = vueVar;
        this.b = threadPoolExecutor;
    }

    @Override // vue
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // vue
    public final void b(f9d f9dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(f9dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
