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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ae3 implements rmf {
    public final boolean a;
    public final nf3 b;
    public final ScheduledExecutorService c;
    public final ri d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    public ae3(boolean z, nf3 nf3Var, ScheduledExecutorService scheduledExecutorService, ri riVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = nf3Var;
        this.c = scheduledExecutorService;
        this.d = riVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override // rmf
    public final /* bridge */ /* synthetic */ tmf a(Context context, nl2 nl2Var, boolean z, mg2 mg2Var) {
        return c(context, nl2Var, z, dp3.a, mg2Var);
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
    public final ce3 c(final Context context, final nl2 nl2Var, final boolean z, final Executor executor, final smf smfVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = ojf.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new cr2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final pmf pmfVar = new pmf(scheduledExecutorService, z2, new ud3(smfVar, (byte) 1));
        q05 q05Var = this.b;
        final boolean z3 = q05Var == null || scheduledExecutorService2 == null;
        if (q05Var == null) {
            q05Var = new xy6((byte) 27);
        }
        final q05 q05Var2 = q05Var;
        try {
            return (ce3) scheduledExecutorService.submit(new Callable() { // from class: zd3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Pair create;
                    q05 q05Var3 = q05Var2;
                    ae3 ae3Var = ae3.this;
                    boolean z4 = ae3Var.f;
                    ri riVar = ae3Var.d;
                    byte b = ae3Var.e;
                    boolean z5 = ae3Var.a;
                    boolean z6 = ae3Var.g;
                    boolean z7 = ae3Var.h;
                    int i = ce3.z;
                    EGLDisplay p = kng.p();
                    nl2 nl2Var2 = nl2Var;
                    boolean h = nl2.h(nl2Var2);
                    int[] iArr = h ? kng.b : kng.a;
                    try {
                        EGLContext k = q05Var3.k(p, 3, iArr);
                        create = Pair.create(k, q05Var3.C(k, p));
                    } catch (z05 unused) {
                        EGLContext k2 = q05Var3.k(p, 2, iArr);
                        create = Pair.create(k2, q05Var3.C(k2, p));
                    }
                    ml2 a = nl2Var2.a();
                    a.c = 1;
                    a.e = null;
                    nl2 a2 = a.a();
                    if (!h) {
                        a2 = nl2Var2;
                    }
                    smf smfVar2 = smfVar;
                    ud3 ud3Var = new ud3(smfVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    pmf pmfVar2 = pmfVar;
                    Executor executor2 = executor;
                    cd1 cd1Var = new cd1(context2, a2, q05Var3, pmfVar2, executor2, ud3Var, z5, z6, z7);
                    EGLContext eGLContext = (EGLContext) pair.first;
                    EGLSurface eGLSurface = (EGLSurface) pair.second;
                    boolean z8 = z;
                    return new ce3(context2, q05Var3, z3, p, cd1Var, pmfVar2, smfVar2, executor2, new ji4(context2, p, eGLContext, eGLSurface, nl2Var2, pmfVar2, executor2, smfVar2, riVar, b, z8), z8, nl2Var2, z4 ? new ub9(context2, h) : null);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new kmf(e);
        } catch (ExecutionException e2) {
            throw new kmf(e2);
        }
    }
}
