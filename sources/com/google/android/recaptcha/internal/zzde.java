package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zzde implements dh3 {
    private final /* synthetic */ rr2 zza;

    public zzde(rr2 rr2Var) {
        this.zza = rr2Var;
    }

    @Override // i26
    public final si2 attachChild(vi2 vi2Var) {
        return ((w26) this.zza).attachChild(vi2Var);
    }

    @Override // dh3
    public final Object await(wy2 wy2Var) {
        return ((sr2) this.zza).h(wy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException j26Var;
        w26 w26Var = (w26) this.zza;
        if (th != null) {
            w26Var.getClass();
            j26Var = w26.M(w26Var, th);
        } else {
            j26Var = new j26(w26Var.l(), null, w26Var);
        }
        w26Var.j(j26Var);
        return true;
    }

    @Override // jz2
    public final Object fold(Object obj, lx4 lx4Var) {
        w26 w26Var = (w26) this.zza;
        w26Var.getClass();
        lx4Var.getClass();
        return lx4Var.invoke(obj, w26Var);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        w26 w26Var = (w26) this.zza;
        w26Var.getClass();
        return ghh.a(w26Var, iz2Var);
    }

    @Override // i26
    public final CancellationException getCancellationException() {
        return ((w26) this.zza).getCancellationException();
    }

    @Override // i26
    public final cia getChildren() {
        return ((w26) this.zza).getChildren();
    }

    @Override // dh3
    public final Object getCompleted() {
        return ((sr2) this.zza).q();
    }

    @Override // dh3
    public final Throwable getCompletionExceptionOrNull() {
        return ((w26) this.zza).getCompletionExceptionOrNull();
    }

    @Override // hz2
    public final iz2 getKey() {
        this.zza.getClass();
        return lo7.b;
    }

    public final aca getOnAwait() {
        sr2 sr2Var = (sr2) this.zza;
        sr2Var.getClass();
        k6f.a(3, t26.a);
        k6f.a(3, u26.a);
        return new hj8((Object) sr2Var, (byte) 15);
    }

    public final zba getOnJoin() {
        w26 w26Var = (w26) this.zza;
        w26Var.getClass();
        k6f.a(3, v26.a);
        return new h39(w26Var, (byte) 12);
    }

    public final i26 getParent() {
        w26 w26Var = (w26) this.zza;
        w26Var.getClass();
        si2 si2Var = (si2) ny.a.getObjectVolatile(w26Var, w26.a);
        if (si2Var != null) {
            return si2Var.getParent();
        }
        return null;
    }

    @Override // i26
    public final us3 invokeOnCompletion(xw4 xw4Var) {
        return ((w26) this.zza).invokeOnCompletion(xw4Var);
    }

    @Override // i26
    public final boolean isActive() {
        return ((w26) this.zza).isActive();
    }

    @Override // i26
    public final boolean isCancelled() {
        return ((w26) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((w26) this.zza).v() instanceof zv5);
    }

    @Override // i26
    public final Object join(wy2 wy2Var) {
        return ((w26) this.zza).join(wy2Var);
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        w26 w26Var = (w26) this.zza;
        w26Var.getClass();
        return ghh.b(w26Var, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        w26 w26Var = (w26) this.zza;
        w26Var.getClass();
        return ghh.c(w26Var, jz2Var);
    }

    @Override // i26
    public final boolean start() {
        return ((w26) this.zza).start();
    }

    @Override // i26
    public final us3 invokeOnCompletion(boolean z, boolean z2, xw4 xw4Var) {
        return ((w26) this.zza).invokeOnCompletion(z, z2, xw4Var);
    }

    public final i26 plus(i26 i26Var) {
        ((w26) this.zza).getClass();
        return i26Var;
    }

    @Override // i26
    public final void cancel(CancellationException cancellationException) {
        ((w26) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((w26) this.zza).cancel(null);
    }
}
