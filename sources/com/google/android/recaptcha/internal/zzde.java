package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zzde implements ng3 {
    private final /* synthetic */ fs2 zza;

    public zzde(fs2 fs2Var) {
        this.zza = fs2Var;
    }

    @Override // r16
    public final hj2 attachChild(kj2 kj2Var) {
        return ((f26) this.zza).attachChild(kj2Var);
    }

    @Override // ng3
    public final Object await(qz2 qz2Var) {
        return ((gs2) this.zza).h(qz2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException s16Var;
        f26 f26Var = (f26) this.zza;
        if (th != null) {
            f26Var.getClass();
            s16Var = f26.M(f26Var, th);
        } else {
            s16Var = new s16(f26Var.l(), null, f26Var);
        }
        f26Var.j(s16Var);
        return true;
    }

    @Override // d03
    public final Object fold(Object obj, gw4 gw4Var) {
        f26 f26Var = (f26) this.zza;
        f26Var.getClass();
        gw4Var.getClass();
        return gw4Var.invoke(obj, f26Var);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        f26 f26Var = (f26) this.zza;
        f26Var.getClass();
        return xoe.a(f26Var, c03Var);
    }

    @Override // r16
    public final CancellationException getCancellationException() {
        return ((f26) this.zza).getCancellationException();
    }

    @Override // r16
    public final fha getChildren() {
        return ((f26) this.zza).getChildren();
    }

    @Override // ng3
    public final Object getCompleted() {
        return ((gs2) this.zza).q();
    }

    @Override // ng3
    public final Throwable getCompletionExceptionOrNull() {
        return ((f26) this.zza).getCompletionExceptionOrNull();
    }

    @Override // b03
    public final c03 getKey() {
        this.zza.getClass();
        return zl5.c;
    }

    public final cba getOnAwait() {
        gs2 gs2Var = (gs2) this.zza;
        gs2Var.getClass();
        vhc.a(3, c26.a);
        vhc.a(3, d26.a);
        return new xw5(gs2Var);
    }

    public final bba getOnJoin() {
        f26 f26Var = (f26) this.zza;
        f26Var.getClass();
        vhc.a(3, e26.a);
        return new v9(f26Var);
    }

    public final r16 getParent() {
        f26 f26Var = (f26) this.zza;
        f26Var.getClass();
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(f26Var, f26.a);
        if (hj2Var != null) {
            return hj2Var.getParent();
        }
        return null;
    }

    @Override // r16
    public final ds3 invokeOnCompletion(sv4 sv4Var) {
        return ((f26) this.zza).invokeOnCompletion(sv4Var);
    }

    @Override // r16
    public final boolean isActive() {
        return ((f26) this.zza).isActive();
    }

    @Override // r16
    public final boolean isCancelled() {
        return ((f26) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((f26) this.zza).v() instanceof qv5);
    }

    @Override // r16
    public final Object join(qz2 qz2Var) {
        return ((f26) this.zza).join(qz2Var);
    }

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        f26 f26Var = (f26) this.zza;
        f26Var.getClass();
        return xoe.b(f26Var, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        f26 f26Var = (f26) this.zza;
        f26Var.getClass();
        return xoe.c(f26Var, d03Var);
    }

    @Override // r16
    public final boolean start() {
        return ((f26) this.zza).start();
    }

    @Override // r16
    public final ds3 invokeOnCompletion(boolean z, boolean z2, sv4 sv4Var) {
        return ((f26) this.zza).invokeOnCompletion(z, z2, sv4Var);
    }

    public final r16 plus(r16 r16Var) {
        ((f26) this.zza).getClass();
        return r16Var;
    }

    @Override // r16
    public final void cancel(CancellationException cancellationException) {
        ((f26) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((f26) this.zza).cancel(null);
    }
}
