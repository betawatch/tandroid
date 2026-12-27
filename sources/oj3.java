// default package

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Pair;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oj3 implements sie {
    public final boolean a;
    public final ts4 b;
    public final ScheduledExecutorService c;
    public final qi d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    public oj3(boolean z, ts4 ts4Var, ScheduledExecutorService scheduledExecutorService, qi qiVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = ts4Var;
        this.c = scheduledExecutorService;
        this.d = qiVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override // sie
    public final /* bridge */ /* synthetic */ uie a(Context context, kq2 kq2Var, boolean z, fl2 fl2Var) {
        return c(context, kq2Var, z, bv3.a, fl2Var);
    }

    public final DefaultVideoFrameProcessor$Factory$Builder b() {
        DefaultVideoFrameProcessor$Factory$Builder defaultVideoFrameProcessor$Factory$Builder = new DefaultVideoFrameProcessor$Factory$Builder();
        defaultVideoFrameProcessor$Factory$Builder.a = this.c;
        defaultVideoFrameProcessor$Factory$Builder.b = this.b;
        defaultVideoFrameProcessor$Factory$Builder.c = this.d;
        defaultVideoFrameProcessor$Factory$Builder.d = this.e;
        defaultVideoFrameProcessor$Factory$Builder.e = this.f;
        defaultVideoFrameProcessor$Factory$Builder.f = !this.a;
        defaultVideoFrameProcessor$Factory$Builder.g = this.g;
        defaultVideoFrameProcessor$Factory$Builder.h = this.h;
        return defaultVideoFrameProcessor$Factory$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.concurrent.ExecutorService] */
    public final qj3 c(final Context context, final kq2 kq2Var, final boolean z, final Executor executor, final tie tieVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = ufe.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new bw2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final qie qieVar = new qie(scheduledExecutorService, z2, new ij3(tieVar, (byte) 1));
        g95 g95Var = this.b;
        final boolean z3 = g95Var == null || scheduledExecutorService2 == null;
        if (g95Var == null) {
            g95Var = new rl2((byte) 22);
        }
        final g95 g95Var2 = g95Var;
        try {
            return (qj3) scheduledExecutorService.submit(new Callable() { // from class: nj3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Pair create;
                    g95 g95Var3 = g95Var2;
                    oj3 oj3Var = oj3.this;
                    boolean z4 = oj3Var.f;
                    qi qiVar = oj3Var.d;
                    byte b = oj3Var.e;
                    boolean z5 = oj3Var.a;
                    boolean z6 = oj3Var.g;
                    boolean z7 = oj3Var.h;
                    int i = qj3.z;
                    EGLDisplay p = qkf.p();
                    kq2 kq2Var2 = kq2Var;
                    boolean h = kq2.h(kq2Var2);
                    int[] iArr = h ? qkf.b : qkf.a;
                    try {
                        EGLContext b2 = g95Var3.b(p, 3, iArr);
                        create = Pair.create(b2, g95Var3.F(b2, p));
                    } catch (p95 unused) {
                        EGLContext b3 = g95Var3.b(p, 2, iArr);
                        create = Pair.create(b3, g95Var3.F(b3, p));
                    }
                    jq2 a = kq2Var2.a();
                    a.c = 1;
                    a.e = null;
                    kq2 a2 = a.a();
                    if (!h) {
                        a2 = kq2Var2;
                    }
                    tie tieVar2 = tieVar;
                    ij3 ij3Var = new ij3(tieVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    qie qieVar2 = qieVar;
                    Executor executor2 = executor;
                    q26 q26Var = new q26(context2, a2, g95Var3, qieVar2, executor2, ij3Var, z5, z6, z7);
                    EGLContext eGLContext = (EGLContext) pair.first;
                    EGLSurface eGLSurface = (EGLSurface) pair.second;
                    boolean z8 = z;
                    return new qj3(context2, g95Var3, z3, p, q26Var, qieVar2, tieVar2, executor2, new iq4(context2, p, eGLContext, eGLSurface, kq2Var2, qieVar2, executor2, tieVar2, qiVar, b, z8), z8, kq2Var2, z4 ? new lr9(context2, h) : null);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new lie(e);
        } catch (ExecutionException e2) {
            throw new lie(e2);
        }
    }
}
