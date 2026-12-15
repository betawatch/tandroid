package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zzde implements ng3 {
    private final /* synthetic */ fs2 zza;

    public zzde(fs2 fs2Var) {
        this.zza = fs2Var;
    }

    @Override // p16
    public final hj2 attachChild(kj2 kj2Var) {
        return ((d26) this.zza).attachChild(kj2Var);
    }

    @Override // ng3
    public final Object await(qz2 qz2Var) {
        return ((gs2) this.zza).h(qz2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException q16Var;
        d26 d26Var = (d26) this.zza;
        if (th != null) {
            d26Var.getClass();
            q16Var = d26.M(d26Var, th);
        } else {
            q16Var = new q16(d26Var.l(), null, d26Var);
        }
        d26Var.j(q16Var);
        return true;
    }

    @Override // d03
    public final Object fold(Object obj, ew4 ew4Var) {
        d26 d26Var = (d26) this.zza;
        d26Var.getClass();
        ew4Var.getClass();
        return ew4Var.invoke(obj, d26Var);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        d26 d26Var = (d26) this.zza;
        d26Var.getClass();
        return noe.a(d26Var, c03Var);
    }

    @Override // p16
    public final CancellationException getCancellationException() {
        return ((d26) this.zza).getCancellationException();
    }

    @Override // p16
    public final cha getChildren() {
        return ((d26) this.zza).getChildren();
    }

    @Override // ng3
    public final Object getCompleted() {
        return ((gs2) this.zza).q();
    }

    @Override // ng3
    public final Throwable getCompletionExceptionOrNull() {
        return ((d26) this.zza).getCompletionExceptionOrNull();
    }

    @Override // b03
    public final c03 getKey() {
        this.zza.getClass();
        return xl5.c;
    }

    public final zaa getOnAwait() {
        gs2 gs2Var = (gs2) this.zza;
        gs2Var.getClass();
        ohc.a(3, a26.a);
        ohc.a(3, b26.a);
        return new vw5(gs2Var);
    }

    public final yaa getOnJoin() {
        d26 d26Var = (d26) this.zza;
        d26Var.getClass();
        ohc.a(3, c26.a);
        return new v9(d26Var);
    }

    public final p16 getParent() {
        d26 d26Var = (d26) this.zza;
        d26Var.getClass();
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(d26Var, d26.a);
        if (hj2Var != null) {
            return hj2Var.getParent();
        }
        return null;
    }

    @Override // p16
    public final bs3 invokeOnCompletion(qv4 qv4Var) {
        return ((d26) this.zza).invokeOnCompletion(qv4Var);
    }

    @Override // p16
    public final boolean isActive() {
        return ((d26) this.zza).isActive();
    }

    @Override // p16
    public final boolean isCancelled() {
        return ((d26) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((d26) this.zza).v() instanceof ov5);
    }

    @Override // p16
    public final Object join(qz2 qz2Var) {
        return ((d26) this.zza).join(qz2Var);
    }

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        d26 d26Var = (d26) this.zza;
        d26Var.getClass();
        return noe.b(d26Var, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        d26 d26Var = (d26) this.zza;
        d26Var.getClass();
        return noe.c(d26Var, d03Var);
    }

    @Override // p16
    public final boolean start() {
        return ((d26) this.zza).start();
    }

    @Override // p16
    public final bs3 invokeOnCompletion(boolean z, boolean z2, qv4 qv4Var) {
        return ((d26) this.zza).invokeOnCompletion(z, z2, qv4Var);
    }

    public final p16 plus(p16 p16Var) {
        ((d26) this.zza).getClass();
        return p16Var;
    }

    @Override // p16
    public final void cancel(CancellationException cancellationException) {
        ((d26) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((d26) this.zza).cancel(null);
    }
}
