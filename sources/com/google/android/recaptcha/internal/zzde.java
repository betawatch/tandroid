package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zzde implements rf3 {
    private final /* synthetic */ lr2 zza;

    public zzde(lr2 lr2Var) {
        this.zza = lr2Var;
    }

    @Override // mz5
    public final mi2 attachChild(pi2 pi2Var) {
        return ((a06) this.zza).attachChild(pi2Var);
    }

    @Override // rf3
    public final Object await(wy2 wy2Var) {
        return ((mr2) this.zza).h(wy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException nz5Var;
        a06 a06Var = (a06) this.zza;
        if (th != null) {
            a06Var.getClass();
            nz5Var = a06.M(a06Var, th);
        } else {
            nz5Var = new nz5(a06Var.l(), null, a06Var);
        }
        a06Var.j(nz5Var);
        return true;
    }

    @Override // jz2
    public final Object fold(Object obj, jv4 jv4Var) {
        a06 a06Var = (a06) this.zza;
        a06Var.getClass();
        jv4Var.getClass();
        return jv4Var.invoke(obj, a06Var);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        a06 a06Var = (a06) this.zza;
        a06Var.getClass();
        return yle.a(a06Var, iz2Var);
    }

    @Override // mz5
    public final CancellationException getCancellationException() {
        return ((a06) this.zza).getCancellationException();
    }

    @Override // mz5
    public final zea getChildren() {
        return ((a06) this.zza).getChildren();
    }

    @Override // rf3
    public final Object getCompleted() {
        return ((mr2) this.zza).q();
    }

    @Override // rf3
    public final Throwable getCompletionExceptionOrNull() {
        return ((a06) this.zza).getCompletionExceptionOrNull();
    }

    @Override // hz2
    public final iz2 getKey() {
        this.zza.getClass();
        return tj5.c;
    }

    public final w8a getOnAwait() {
        mr2 mr2Var = (mr2) this.zza;
        mr2Var.getClass();
        gfc.a(3, xz5.a);
        gfc.a(3, yz5.a);
        return new su5(mr2Var);
    }

    public final v8a getOnJoin() {
        a06 a06Var = (a06) this.zza;
        a06Var.getClass();
        gfc.a(3, zz5.a);
        return new ru5(a06Var);
    }

    public final mz5 getParent() {
        a06 a06Var = (a06) this.zza;
        a06Var.getClass();
        mi2 mi2Var = (mi2) rx.a.getObjectVolatile(a06Var, a06.a);
        if (mi2Var != null) {
            return mi2Var.getParent();
        }
        return null;
    }

    @Override // mz5
    public final gr3 invokeOnCompletion(vu4 vu4Var) {
        return ((a06) this.zza).invokeOnCompletion(vu4Var);
    }

    @Override // mz5
    public final boolean isActive() {
        return ((a06) this.zza).isActive();
    }

    @Override // mz5
    public final boolean isCancelled() {
        return ((a06) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((a06) this.zza).v() instanceof jt5);
    }

    @Override // mz5
    public final Object join(wy2 wy2Var) {
        return ((a06) this.zza).join(wy2Var);
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        a06 a06Var = (a06) this.zza;
        a06Var.getClass();
        return yle.b(a06Var, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        a06 a06Var = (a06) this.zza;
        a06Var.getClass();
        return yle.c(a06Var, jz2Var);
    }

    @Override // mz5
    public final boolean start() {
        return ((a06) this.zza).start();
    }

    @Override // mz5
    public final gr3 invokeOnCompletion(boolean z, boolean z2, vu4 vu4Var) {
        return ((a06) this.zza).invokeOnCompletion(z, z2, vu4Var);
    }

    public final mz5 plus(mz5 mz5Var) {
        ((a06) this.zza).getClass();
        return mz5Var;
    }

    @Override // mz5
    public final void cancel(CancellationException cancellationException) {
        ((a06) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((a06) this.zza).cancel(null);
    }
}
