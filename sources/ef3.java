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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ef3 implements rmf {
    public final boolean a;
    public final nw3 b;
    public final ScheduledExecutorService c;
    public final qi d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    public ef3(boolean z, nw3 nw3Var, ScheduledExecutorService scheduledExecutorService, qi qiVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = nw3Var;
        this.c = scheduledExecutorService;
        this.d = qiVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override // rmf
    public final /* bridge */ /* synthetic */ tmf a(Context context, jm2 jm2Var, boolean z, hh2 hh2Var) {
        return c(context, jm2Var, z, mq3.a, hh2Var);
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
    public final gf3 c(final Context context, final jm2 jm2Var, final boolean z, final Executor executor, final smf smfVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = pjf.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new yr2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final pmf pmfVar = new pmf(scheduledExecutorService, z2, new ye3(smfVar, (byte) 1));
        m25 m25Var = this.b;
        final boolean z3 = m25Var == null || scheduledExecutorService2 == null;
        if (m25Var == null) {
            m25Var = new uh2((byte) 27);
        }
        final m25 m25Var2 = m25Var;
        try {
            return (gf3) scheduledExecutorService.submit(new Callable() { // from class: df3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Pair create;
                    m25 m25Var3 = m25Var2;
                    ef3 ef3Var = ef3.this;
                    boolean z4 = ef3Var.f;
                    qi qiVar = ef3Var.d;
                    byte b = ef3Var.e;
                    boolean z5 = ef3Var.a;
                    boolean z6 = ef3Var.g;
                    boolean z7 = ef3Var.h;
                    int i = gf3.z;
                    EGLDisplay p = wng.p();
                    jm2 jm2Var2 = jm2Var;
                    boolean h = jm2.h(jm2Var2);
                    int[] iArr = h ? wng.b : wng.a;
                    try {
                        EGLContext m = m25Var3.m(p, 3, iArr);
                        create = Pair.create(m, m25Var3.C(m, p));
                    } catch (v25 unused) {
                        EGLContext m2 = m25Var3.m(p, 2, iArr);
                        create = Pair.create(m2, m25Var3.C(m2, p));
                    }
                    im2 a = jm2Var2.a();
                    a.c = 1;
                    a.e = null;
                    jm2 a2 = a.a();
                    if (!h) {
                        a2 = jm2Var2;
                    }
                    smf smfVar2 = smfVar;
                    ye3 ye3Var = new ye3(smfVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    pmf pmfVar2 = pmfVar;
                    Executor executor2 = executor;
                    id1 id1Var = new id1(context2, a2, m25Var3, pmfVar2, executor2, ye3Var, z5, z6, z7);
                    EGLContext eGLContext = (EGLContext) pair.first;
                    EGLSurface eGLSurface = (EGLSurface) pair.second;
                    boolean z8 = z;
                    return new gf3(context2, m25Var3, z3, p, id1Var, pmfVar2, smfVar2, executor2, new dk4(context2, p, eGLContext, eGLSurface, jm2Var2, pmfVar2, executor2, smfVar2, qiVar, b, z8), z8, jm2Var2, z4 ? new nf9(context2, h) : null);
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
