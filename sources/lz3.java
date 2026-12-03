// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lz3 extends wqe {
    public final /* synthetic */ wqe a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public lz3(wqe wqeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = wqeVar;
        this.b = threadPoolExecutor;
    }

    @Override // wqe
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // wqe
    public final void b(hea heaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(heaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
