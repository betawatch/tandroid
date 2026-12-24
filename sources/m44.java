// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m44 extends n8f {
    public final /* synthetic */ n8f a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public m44(n8f n8fVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = n8fVar;
        this.b = threadPoolExecutor;
    }

    @Override // n8f
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // n8f
    public final void b(qra qraVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(qraVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
