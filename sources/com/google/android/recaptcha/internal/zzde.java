package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zzde implements ae3 {
    private final /* synthetic */ dq2 zza;

    public zzde(dq2 dq2Var) {
        this.zza = dq2Var;
    }

    @Override // fw5
    public final fh2 attachChild(ih2 ih2Var) {
        return ((tw5) this.zza).attachChild(ih2Var);
    }

    @Override // ae3
    public final Object await(ix2 ix2Var) {
        return ((eq2) this.zza).h(ix2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException gw5Var;
        tw5 tw5Var = (tw5) this.zza;
        if (th != null) {
            tw5Var.getClass();
            gw5Var = tw5.M(tw5Var, th);
        } else {
            gw5Var = new gw5(tw5Var.l(), null, tw5Var);
        }
        tw5Var.j(gw5Var);
        return true;
    }

    @Override // vx2
    public final Object fold(Object obj, ft4 ft4Var) {
        tw5 tw5Var = (tw5) this.zza;
        tw5Var.getClass();
        ft4Var.getClass();
        return ft4Var.invoke(obj, tw5Var);
    }

    @Override // vx2
    public final tx2 get(ux2 ux2Var) {
        tw5 tw5Var = (tw5) this.zza;
        tw5Var.getClass();
        return x1e.a(tw5Var, ux2Var);
    }

    @Override // fw5
    public final CancellationException getCancellationException() {
        return ((tw5) this.zza).getCancellationException();
    }

    @Override // fw5
    public final saa getChildren() {
        return ((tw5) this.zza).getChildren();
    }

    @Override // ae3
    public final Object getCompleted() {
        return ((eq2) this.zza).q();
    }

    @Override // ae3
    public final Throwable getCompletionExceptionOrNull() {
        return ((tw5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // tx2
    public final ux2 getKey() {
        this.zza.getClass();
        return og5.c;
    }

    public final o4a getOnAwait() {
        eq2 eq2Var = (eq2) this.zza;
        eq2Var.getClass();
        iac.a(3, qw5.a);
        iac.a(3, rw5.a);
        return new p4a(eq2Var);
    }

    public final n4a getOnJoin() {
        tw5 tw5Var = (tw5) this.zza;
        tw5Var.getClass();
        iac.a(3, sw5.a);
        return new or5(tw5Var);
    }

    public final fw5 getParent() {
        tw5 tw5Var = (tw5) this.zza;
        tw5Var.getClass();
        fh2 fh2Var = (fh2) ex.a.getObjectVolatile(tw5Var, tw5.a);
        if (fh2Var != null) {
            return fh2Var.getParent();
        }
        return null;
    }

    @Override // fw5
    public final op3 invokeOnCompletion(rs4 rs4Var) {
        return ((tw5) this.zza).invokeOnCompletion(rs4Var);
    }

    @Override // fw5
    public final boolean isActive() {
        return ((tw5) this.zza).isActive();
    }

    @Override // fw5
    public final boolean isCancelled() {
        return ((tw5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((tw5) this.zza).v() instanceof gq5);
    }

    @Override // fw5
    public final Object join(ix2 ix2Var) {
        return ((tw5) this.zza).join(ix2Var);
    }

    @Override // vx2
    public final vx2 minusKey(ux2 ux2Var) {
        tw5 tw5Var = (tw5) this.zza;
        tw5Var.getClass();
        return x1e.b(tw5Var, ux2Var);
    }

    @Override // vx2
    public final vx2 plus(vx2 vx2Var) {
        tw5 tw5Var = (tw5) this.zza;
        tw5Var.getClass();
        return x1e.c(tw5Var, vx2Var);
    }

    @Override // fw5
    public final boolean start() {
        return ((tw5) this.zza).start();
    }

    @Override // fw5
    public final op3 invokeOnCompletion(boolean z, boolean z2, rs4 rs4Var) {
        return ((tw5) this.zza).invokeOnCompletion(z, z2, rs4Var);
    }

    public final fw5 plus(fw5 fw5Var) {
        ((tw5) this.zza).getClass();
        return fw5Var;
    }

    @Override // fw5
    public final void cancel(CancellationException cancellationException) {
        ((tw5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((tw5) this.zza).cancel(null);
    }
}
