package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zzde implements sf3 {
    private final /* synthetic */ lr2 zza;

    public zzde(lr2 lr2Var) {
        this.zza = lr2Var;
    }

    @Override // cz5
    public final ni2 attachChild(qi2 qi2Var) {
        return ((qz5) this.zza).attachChild(qi2Var);
    }

    @Override // sf3
    public final Object await(xy2 xy2Var) {
        return ((mr2) this.zza).h(xy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException dz5Var;
        qz5 qz5Var = (qz5) this.zza;
        if (th != null) {
            qz5Var.getClass();
            dz5Var = qz5.M(qz5Var, th);
        } else {
            dz5Var = new dz5(qz5Var.l(), null, qz5Var);
        }
        qz5Var.j(dz5Var);
        return true;
    }

    @Override // kz2
    public final Object fold(Object obj, bv4 bv4Var) {
        qz5 qz5Var = (qz5) this.zza;
        qz5Var.getClass();
        bv4Var.getClass();
        return bv4Var.invoke(obj, qz5Var);
    }

    @Override // kz2
    public final iz2 get(jz2 jz2Var) {
        qz5 qz5Var = (qz5) this.zza;
        qz5Var.getClass();
        return jke.a(qz5Var, jz2Var);
    }

    @Override // cz5
    public final CancellationException getCancellationException() {
        return ((qz5) this.zza).getCancellationException();
    }

    @Override // cz5
    public final sda getChildren() {
        return ((qz5) this.zza).getChildren();
    }

    @Override // sf3
    public final Object getCompleted() {
        return ((mr2) this.zza).q();
    }

    @Override // sf3
    public final Throwable getCompletionExceptionOrNull() {
        return ((qz5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // iz2
    public final jz2 getKey() {
        this.zza.getClass();
        return lj5.c;
    }

    public final p7a getOnAwait() {
        mr2 mr2Var = (mr2) this.zza;
        mr2Var.getClass();
        rdc.a(3, nz5.a);
        rdc.a(3, oz5.a);
        return new ku5(mr2Var);
    }

    public final o7a getOnJoin() {
        qz5 qz5Var = (qz5) this.zza;
        qz5Var.getClass();
        rdc.a(3, pz5.a);
        return new s9(qz5Var);
    }

    public final cz5 getParent() {
        qz5 qz5Var = (qz5) this.zza;
        qz5Var.getClass();
        ni2 ni2Var = (ni2) rx.a.getObjectVolatile(qz5Var, qz5.a);
        if (ni2Var != null) {
            return ni2Var.getParent();
        }
        return null;
    }

    @Override // cz5
    public final gr3 invokeOnCompletion(nu4 nu4Var) {
        return ((qz5) this.zza).invokeOnCompletion(nu4Var);
    }

    @Override // cz5
    public final boolean isActive() {
        return ((qz5) this.zza).isActive();
    }

    @Override // cz5
    public final boolean isCancelled() {
        return ((qz5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((qz5) this.zza).v() instanceof ct5);
    }

    @Override // cz5
    public final Object join(xy2 xy2Var) {
        return ((qz5) this.zza).join(xy2Var);
    }

    @Override // kz2
    public final kz2 minusKey(jz2 jz2Var) {
        qz5 qz5Var = (qz5) this.zza;
        qz5Var.getClass();
        return jke.b(qz5Var, jz2Var);
    }

    @Override // kz2
    public final kz2 plus(kz2 kz2Var) {
        qz5 qz5Var = (qz5) this.zza;
        qz5Var.getClass();
        return jke.c(qz5Var, kz2Var);
    }

    @Override // cz5
    public final boolean start() {
        return ((qz5) this.zza).start();
    }

    @Override // cz5
    public final gr3 invokeOnCompletion(boolean z, boolean z2, nu4 nu4Var) {
        return ((qz5) this.zza).invokeOnCompletion(z, z2, nu4Var);
    }

    public final cz5 plus(cz5 cz5Var) {
        ((qz5) this.zza).getClass();
        return cz5Var;
    }

    @Override // cz5, zf1
    public final void cancel(CancellationException cancellationException) {
        ((qz5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((qz5) this.zza).cancel(null);
    }
}
