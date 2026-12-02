package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zzde implements ye3 {
    private final /* synthetic */ xq2 zza;

    public zzde(xq2 xq2Var) {
        this.zza = xq2Var;
    }

    @Override // gy5
    public final zh2 attachChild(ci2 ci2Var) {
        return ((uy5) this.zza).attachChild(ci2Var);
    }

    @Override // ye3
    public final Object await(dy2 dy2Var) {
        return ((yq2) this.zza).h(dy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException hy5Var;
        uy5 uy5Var = (uy5) this.zza;
        if (th != null) {
            uy5Var.getClass();
            hy5Var = uy5.M(uy5Var, th);
        } else {
            hy5Var = new hy5(uy5Var.l(), null, uy5Var);
        }
        uy5Var.j(hy5Var);
        return true;
    }

    @Override // qy2
    public final Object fold(Object obj, gu4 gu4Var) {
        uy5 uy5Var = (uy5) this.zza;
        uy5Var.getClass();
        gu4Var.getClass();
        return gu4Var.invoke(obj, uy5Var);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        uy5 uy5Var = (uy5) this.zza;
        uy5Var.getClass();
        return lje.a(uy5Var, py2Var);
    }

    @Override // gy5
    public final CancellationException getCancellationException() {
        return ((uy5) this.zza).getCancellationException();
    }

    @Override // gy5
    public final dda getChildren() {
        return ((uy5) this.zza).getChildren();
    }

    @Override // ye3
    public final Object getCompleted() {
        return ((yq2) this.zza).q();
    }

    @Override // ye3
    public final Throwable getCompletionExceptionOrNull() {
        return ((uy5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // oy2
    public final py2 getKey() {
        this.zza.getClass();
        return pi5.c;
    }

    public final z6a getOnAwait() {
        yq2 yq2Var = (yq2) this.zza;
        yq2Var.getClass();
        wcc.a(3, ry5.a);
        wcc.a(3, sy5.a);
        return new a7a(yq2Var);
    }

    public final y6a getOnJoin() {
        uy5 uy5Var = (uy5) this.zza;
        uy5Var.getClass();
        wcc.a(3, ty5.a);
        return new ot5(uy5Var);
    }

    public final gy5 getParent() {
        uy5 uy5Var = (uy5) this.zza;
        uy5Var.getClass();
        zh2 zh2Var = (zh2) dx.a.getObjectVolatile(uy5Var, uy5.a);
        if (zh2Var != null) {
            return zh2Var.getParent();
        }
        return null;
    }

    @Override // gy5
    public final kq3 invokeOnCompletion(st4 st4Var) {
        return ((uy5) this.zza).invokeOnCompletion(st4Var);
    }

    @Override // gy5
    public final boolean isActive() {
        return ((uy5) this.zza).isActive();
    }

    @Override // gy5
    public final boolean isCancelled() {
        return ((uy5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((uy5) this.zza).v() instanceof gs5);
    }

    @Override // gy5
    public final Object join(dy2 dy2Var) {
        return ((uy5) this.zza).join(dy2Var);
    }

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        uy5 uy5Var = (uy5) this.zza;
        uy5Var.getClass();
        return lje.b(uy5Var, py2Var);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        uy5 uy5Var = (uy5) this.zza;
        uy5Var.getClass();
        return lje.c(uy5Var, qy2Var);
    }

    @Override // gy5
    public final boolean start() {
        return ((uy5) this.zza).start();
    }

    @Override // gy5
    public final kq3 invokeOnCompletion(boolean z, boolean z2, st4 st4Var) {
        return ((uy5) this.zza).invokeOnCompletion(z, z2, st4Var);
    }

    public final gy5 plus(gy5 gy5Var) {
        ((uy5) this.zza).getClass();
        return gy5Var;
    }

    @Override // gy5
    public final void cancel(CancellationException cancellationException) {
        ((uy5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((uy5) this.zza).cancel(null);
    }
}
