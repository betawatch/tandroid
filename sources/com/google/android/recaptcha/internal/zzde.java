package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zzde implements rf3 {
    private final /* synthetic */ kr2 zza;

    public zzde(kr2 kr2Var) {
        this.zza = kr2Var;
    }

    @Override // bz5
    public final mi2 attachChild(pi2 pi2Var) {
        return ((pz5) this.zza).attachChild(pi2Var);
    }

    @Override // rf3
    public final Object await(wy2 wy2Var) {
        return ((lr2) this.zza).h(wy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException cz5Var;
        pz5 pz5Var = (pz5) this.zza;
        if (th != null) {
            pz5Var.getClass();
            cz5Var = pz5.M(pz5Var, th);
        } else {
            cz5Var = new cz5(pz5Var.l(), null, pz5Var);
        }
        pz5Var.j(cz5Var);
        return true;
    }

    @Override // jz2
    public final Object fold(Object obj, av4 av4Var) {
        pz5 pz5Var = (pz5) this.zza;
        pz5Var.getClass();
        av4Var.getClass();
        return av4Var.invoke(obj, pz5Var);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        pz5 pz5Var = (pz5) this.zza;
        pz5Var.getClass();
        return kke.a(pz5Var, iz2Var);
    }

    @Override // bz5
    public final CancellationException getCancellationException() {
        return ((pz5) this.zza).getCancellationException();
    }

    @Override // bz5
    public final sda getChildren() {
        return ((pz5) this.zza).getChildren();
    }

    @Override // rf3
    public final Object getCompleted() {
        return ((lr2) this.zza).q();
    }

    @Override // rf3
    public final Throwable getCompletionExceptionOrNull() {
        return ((pz5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // hz2
    public final iz2 getKey() {
        this.zza.getClass();
        return kj5.c;
    }

    public final p7a getOnAwait() {
        lr2 lr2Var = (lr2) this.zza;
        lr2Var.getClass();
        rdc.a(3, mz5.a);
        rdc.a(3, nz5.a);
        return new ju5(lr2Var);
    }

    public final o7a getOnJoin() {
        pz5 pz5Var = (pz5) this.zza;
        pz5Var.getClass();
        rdc.a(3, oz5.a);
        return new s9(pz5Var);
    }

    public final bz5 getParent() {
        pz5 pz5Var = (pz5) this.zza;
        pz5Var.getClass();
        mi2 mi2Var = (mi2) qx.a.getObjectVolatile(pz5Var, pz5.a);
        if (mi2Var != null) {
            return mi2Var.getParent();
        }
        return null;
    }

    @Override // bz5
    public final fr3 invokeOnCompletion(mu4 mu4Var) {
        return ((pz5) this.zza).invokeOnCompletion(mu4Var);
    }

    @Override // bz5
    public final boolean isActive() {
        return ((pz5) this.zza).isActive();
    }

    @Override // bz5
    public final boolean isCancelled() {
        return ((pz5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((pz5) this.zza).v() instanceof bt5);
    }

    @Override // bz5
    public final Object join(wy2 wy2Var) {
        return ((pz5) this.zza).join(wy2Var);
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        pz5 pz5Var = (pz5) this.zza;
        pz5Var.getClass();
        return kke.b(pz5Var, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        pz5 pz5Var = (pz5) this.zza;
        pz5Var.getClass();
        return kke.c(pz5Var, jz2Var);
    }

    @Override // bz5
    public final boolean start() {
        return ((pz5) this.zza).start();
    }

    @Override // bz5
    public final fr3 invokeOnCompletion(boolean z, boolean z2, mu4 mu4Var) {
        return ((pz5) this.zza).invokeOnCompletion(z, z2, mu4Var);
    }

    public final bz5 plus(bz5 bz5Var) {
        ((pz5) this.zza).getClass();
        return bz5Var;
    }

    @Override // bz5, yf1
    public final void cancel(CancellationException cancellationException) {
        ((pz5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((pz5) this.zza).cancel(null);
    }
}
