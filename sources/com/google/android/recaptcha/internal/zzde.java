package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zzde implements ng3 {
    private final /* synthetic */ fs2 zza;

    public zzde(fs2 fs2Var) {
        this.zza = fs2Var;
    }

    @Override // s16
    public final hj2 attachChild(kj2 kj2Var) {
        return ((g26) this.zza).attachChild(kj2Var);
    }

    @Override // ng3
    public final Object await(qz2 qz2Var) {
        return ((gs2) this.zza).h(qz2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException t16Var;
        g26 g26Var = (g26) this.zza;
        if (th != null) {
            g26Var.getClass();
            t16Var = g26.M(g26Var, th);
        } else {
            t16Var = new t16(g26Var.l(), null, g26Var);
        }
        g26Var.j(t16Var);
        return true;
    }

    @Override // d03
    public final Object fold(Object obj, hw4 hw4Var) {
        g26 g26Var = (g26) this.zza;
        g26Var.getClass();
        hw4Var.getClass();
        return hw4Var.invoke(obj, g26Var);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        g26 g26Var = (g26) this.zza;
        g26Var.getClass();
        return zoe.a(g26Var, c03Var);
    }

    @Override // s16
    public final CancellationException getCancellationException() {
        return ((g26) this.zza).getCancellationException();
    }

    @Override // s16
    public final gha getChildren() {
        return ((g26) this.zza).getChildren();
    }

    @Override // ng3
    public final Object getCompleted() {
        return ((gs2) this.zza).q();
    }

    @Override // ng3
    public final Throwable getCompletionExceptionOrNull() {
        return ((g26) this.zza).getCompletionExceptionOrNull();
    }

    @Override // b03
    public final c03 getKey() {
        this.zza.getClass();
        return am5.c;
    }

    public final dba getOnAwait() {
        gs2 gs2Var = (gs2) this.zza;
        gs2Var.getClass();
        xhc.a(3, d26.a);
        xhc.a(3, e26.a);
        return new yw5(gs2Var);
    }

    public final cba getOnJoin() {
        g26 g26Var = (g26) this.zza;
        g26Var.getClass();
        xhc.a(3, f26.a);
        return new v9(g26Var);
    }

    public final s16 getParent() {
        g26 g26Var = (g26) this.zza;
        g26Var.getClass();
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(g26Var, g26.a);
        if (hj2Var != null) {
            return hj2Var.getParent();
        }
        return null;
    }

    @Override // s16
    public final es3 invokeOnCompletion(tv4 tv4Var) {
        return ((g26) this.zza).invokeOnCompletion(tv4Var);
    }

    @Override // s16
    public final boolean isActive() {
        return ((g26) this.zza).isActive();
    }

    @Override // s16
    public final boolean isCancelled() {
        return ((g26) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((g26) this.zza).v() instanceof rv5);
    }

    @Override // s16
    public final Object join(qz2 qz2Var) {
        return ((g26) this.zza).join(qz2Var);
    }

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        g26 g26Var = (g26) this.zza;
        g26Var.getClass();
        return zoe.b(g26Var, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        g26 g26Var = (g26) this.zza;
        g26Var.getClass();
        return zoe.c(g26Var, d03Var);
    }

    @Override // s16
    public final boolean start() {
        return ((g26) this.zza).start();
    }

    @Override // s16
    public final es3 invokeOnCompletion(boolean z, boolean z2, tv4 tv4Var) {
        return ((g26) this.zza).invokeOnCompletion(z, z2, tv4Var);
    }

    public final s16 plus(s16 s16Var) {
        ((g26) this.zza).getClass();
        return s16Var;
    }

    @Override // s16
    public final void cancel(CancellationException cancellationException) {
        ((g26) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((g26) this.zza).cancel(null);
    }
}
