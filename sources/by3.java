// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class by3 extends vvh {
    public final /* synthetic */ vvh a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public by3(vvh vvhVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = vvhVar;
        this.b = threadPoolExecutor;
    }

    @Override // vvh
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // vvh
    public final void b(m7g m7gVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(m7gVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
