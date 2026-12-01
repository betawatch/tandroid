package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zzde implements ye3 {
    private final /* synthetic */ xq2 zza;

    public zzde(xq2 xq2Var) {
        this.zza = xq2Var;
    }

    @Override // hy5
    public final zh2 attachChild(ci2 ci2Var) {
        return ((vy5) this.zza).attachChild(ci2Var);
    }

    @Override // ye3
    public final Object await(dy2 dy2Var) {
        return ((yq2) this.zza).h(dy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException iy5Var;
        vy5 vy5Var = (vy5) this.zza;
        if (th != null) {
            vy5Var.getClass();
            iy5Var = vy5.M(vy5Var, th);
        } else {
            iy5Var = new iy5(vy5Var.l(), null, vy5Var);
        }
        vy5Var.j(iy5Var);
        return true;
    }

    @Override // qy2
    public final Object fold(Object obj, hu4 hu4Var) {
        vy5 vy5Var = (vy5) this.zza;
        vy5Var.getClass();
        hu4Var.getClass();
        return hu4Var.invoke(obj, vy5Var);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        vy5 vy5Var = (vy5) this.zza;
        vy5Var.getClass();
        return kje.a(vy5Var, py2Var);
    }

    @Override // hy5
    public final CancellationException getCancellationException() {
        return ((vy5) this.zza).getCancellationException();
    }

    @Override // hy5
    public final cda getChildren() {
        return ((vy5) this.zza).getChildren();
    }

    @Override // ye3
    public final Object getCompleted() {
        return ((yq2) this.zza).q();
    }

    @Override // ye3
    public final Throwable getCompletionExceptionOrNull() {
        return ((vy5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // oy2
    public final py2 getKey() {
        this.zza.getClass();
        return qi5.c;
    }

    public final y6a getOnAwait() {
        yq2 yq2Var = (yq2) this.zza;
        yq2Var.getClass();
        ucc.a(3, sy5.a);
        ucc.a(3, ty5.a);
        return new z6a(yq2Var);
    }

    public final x6a getOnJoin() {
        vy5 vy5Var = (vy5) this.zza;
        vy5Var.getClass();
        ucc.a(3, uy5.a);
        return new pt5(vy5Var);
    }

    public final hy5 getParent() {
        vy5 vy5Var = (vy5) this.zza;
        vy5Var.getClass();
        zh2 zh2Var = (zh2) dx.a.getObjectVolatile(vy5Var, vy5.a);
        if (zh2Var != null) {
            return zh2Var.getParent();
        }
        return null;
    }

    @Override // hy5
    public final lq3 invokeOnCompletion(tt4 tt4Var) {
        return ((vy5) this.zza).invokeOnCompletion(tt4Var);
    }

    @Override // hy5
    public final boolean isActive() {
        return ((vy5) this.zza).isActive();
    }

    @Override // hy5
    public final boolean isCancelled() {
        return ((vy5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((vy5) this.zza).v() instanceof hs5);
    }

    @Override // hy5
    public final Object join(dy2 dy2Var) {
        return ((vy5) this.zza).join(dy2Var);
    }

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        vy5 vy5Var = (vy5) this.zza;
        vy5Var.getClass();
        return kje.b(vy5Var, py2Var);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        vy5 vy5Var = (vy5) this.zza;
        vy5Var.getClass();
        return kje.c(vy5Var, qy2Var);
    }

    @Override // hy5
    public final boolean start() {
        return ((vy5) this.zza).start();
    }

    @Override // hy5
    public final lq3 invokeOnCompletion(boolean z, boolean z2, tt4 tt4Var) {
        return ((vy5) this.zza).invokeOnCompletion(z, z2, tt4Var);
    }

    public final hy5 plus(hy5 hy5Var) {
        ((vy5) this.zza).getClass();
        return hy5Var;
    }

    @Override // hy5
    public final void cancel(CancellationException cancellationException) {
        ((vy5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((vy5) this.zza).cancel(null);
    }
}
