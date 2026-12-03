package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zzde implements rf3 {
    private final /* synthetic */ kr2 zza;

    public zzde(kr2 kr2Var) {
        this.zza = kr2Var;
    }

    @Override // az5
    public final mi2 attachChild(pi2 pi2Var) {
        return ((oz5) this.zza).attachChild(pi2Var);
    }

    @Override // rf3
    public final Object await(wy2 wy2Var) {
        return ((lr2) this.zza).h(wy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException bz5Var;
        oz5 oz5Var = (oz5) this.zza;
        if (th != null) {
            oz5Var.getClass();
            bz5Var = oz5.M(oz5Var, th);
        } else {
            bz5Var = new bz5(oz5Var.l(), null, oz5Var);
        }
        oz5Var.j(bz5Var);
        return true;
    }

    @Override // jz2
    public final Object fold(Object obj, zu4 zu4Var) {
        oz5 oz5Var = (oz5) this.zza;
        oz5Var.getClass();
        zu4Var.getClass();
        return zu4Var.invoke(obj, oz5Var);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        oz5 oz5Var = (oz5) this.zza;
        oz5Var.getClass();
        return jke.a(oz5Var, iz2Var);
    }

    @Override // az5
    public final CancellationException getCancellationException() {
        return ((oz5) this.zza).getCancellationException();
    }

    @Override // az5
    public final rda getChildren() {
        return ((oz5) this.zza).getChildren();
    }

    @Override // rf3
    public final Object getCompleted() {
        return ((lr2) this.zza).q();
    }

    @Override // rf3
    public final Throwable getCompletionExceptionOrNull() {
        return ((oz5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // hz2
    public final iz2 getKey() {
        this.zza.getClass();
        return jj5.c;
    }

    public final o7a getOnAwait() {
        lr2 lr2Var = (lr2) this.zza;
        lr2Var.getClass();
        qdc.a(3, lz5.a);
        qdc.a(3, mz5.a);
        return new iu5(lr2Var);
    }

    public final n7a getOnJoin() {
        oz5 oz5Var = (oz5) this.zza;
        oz5Var.getClass();
        qdc.a(3, nz5.a);
        return new s9(oz5Var);
    }

    public final az5 getParent() {
        oz5 oz5Var = (oz5) this.zza;
        oz5Var.getClass();
        mi2 mi2Var = (mi2) qx.a.getObjectVolatile(oz5Var, oz5.a);
        if (mi2Var != null) {
            return mi2Var.getParent();
        }
        return null;
    }

    @Override // az5
    public final fr3 invokeOnCompletion(lu4 lu4Var) {
        return ((oz5) this.zza).invokeOnCompletion(lu4Var);
    }

    @Override // az5
    public final boolean isActive() {
        return ((oz5) this.zza).isActive();
    }

    @Override // az5
    public final boolean isCancelled() {
        return ((oz5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((oz5) this.zza).v() instanceof at5);
    }

    @Override // az5
    public final Object join(wy2 wy2Var) {
        return ((oz5) this.zza).join(wy2Var);
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        oz5 oz5Var = (oz5) this.zza;
        oz5Var.getClass();
        return jke.b(oz5Var, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        oz5 oz5Var = (oz5) this.zza;
        oz5Var.getClass();
        return jke.c(oz5Var, jz2Var);
    }

    @Override // az5
    public final boolean start() {
        return ((oz5) this.zza).start();
    }

    @Override // az5
    public final fr3 invokeOnCompletion(boolean z, boolean z2, lu4 lu4Var) {
        return ((oz5) this.zza).invokeOnCompletion(z, z2, lu4Var);
    }

    public final az5 plus(az5 az5Var) {
        ((oz5) this.zza).getClass();
        return az5Var;
    }

    @Override // az5, yf1
    public final void cancel(CancellationException cancellationException) {
        ((oz5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((oz5) this.zza).cancel(null);
    }
}
