package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zzde implements de3 {
    private final /* synthetic */ eq2 zza;

    public zzde(eq2 eq2Var) {
        this.zza = eq2Var;
    }

    @Override // ix5
    public final gh2 attachChild(jh2 jh2Var) {
        return ((wx5) this.zza).attachChild(jh2Var);
    }

    @Override // de3
    public final Object await(kx2 kx2Var) {
        return ((fq2) this.zza).h(kx2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException jx5Var;
        wx5 wx5Var = (wx5) this.zza;
        if (th != null) {
            wx5Var.getClass();
            jx5Var = wx5.M(wx5Var, th);
        } else {
            jx5Var = new jx5(wx5Var.l(), null, wx5Var);
        }
        wx5Var.j(jx5Var);
        return true;
    }

    @Override // xx2
    public final Object fold(Object obj, kt4 kt4Var) {
        wx5 wx5Var = (wx5) this.zza;
        wx5Var.getClass();
        kt4Var.getClass();
        return kt4Var.invoke(obj, wx5Var);
    }

    @Override // xx2
    public final vx2 get(wx2 wx2Var) {
        wx5 wx5Var = (wx5) this.zza;
        wx5Var.getClass();
        return cie.a(wx5Var, wx2Var);
    }

    @Override // ix5
    public final CancellationException getCancellationException() {
        return ((wx5) this.zza).getCancellationException();
    }

    @Override // ix5
    public final yba getChildren() {
        return ((wx5) this.zza).getChildren();
    }

    @Override // de3
    public final Object getCompleted() {
        return ((fq2) this.zza).q();
    }

    @Override // de3
    public final Throwable getCompletionExceptionOrNull() {
        return ((wx5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // vx2
    public final wx2 getKey() {
        this.zza.getClass();
        return sh5.c;
    }

    public final w5a getOnAwait() {
        fq2 fq2Var = (fq2) this.zza;
        fq2Var.getClass();
        pbc.a(3, tx5.a);
        pbc.a(3, ux5.a);
        return new s9(fq2Var);
    }

    public final v5a getOnJoin() {
        wx5 wx5Var = (wx5) this.zza;
        wx5Var.getClass();
        pbc.a(3, vx5.a);
        return new rs5(wx5Var);
    }

    public final ix5 getParent() {
        wx5 wx5Var = (wx5) this.zza;
        wx5Var.getClass();
        gh2 gh2Var = (gh2) ex.a.getObjectVolatile(wx5Var, wx5.a);
        if (gh2Var != null) {
            return gh2Var.getParent();
        }
        return null;
    }

    @Override // ix5
    public final rp3 invokeOnCompletion(ws4 ws4Var) {
        return ((wx5) this.zza).invokeOnCompletion(ws4Var);
    }

    @Override // ix5
    public final boolean isActive() {
        return ((wx5) this.zza).isActive();
    }

    @Override // ix5
    public final boolean isCancelled() {
        return ((wx5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((wx5) this.zza).v() instanceof kr5);
    }

    @Override // ix5
    public final Object join(kx2 kx2Var) {
        return ((wx5) this.zza).join(kx2Var);
    }

    @Override // xx2
    public final xx2 minusKey(wx2 wx2Var) {
        wx5 wx5Var = (wx5) this.zza;
        wx5Var.getClass();
        return cie.b(wx5Var, wx2Var);
    }

    @Override // xx2
    public final xx2 plus(xx2 xx2Var) {
        wx5 wx5Var = (wx5) this.zza;
        wx5Var.getClass();
        return cie.c(wx5Var, xx2Var);
    }

    @Override // ix5
    public final boolean start() {
        return ((wx5) this.zza).start();
    }

    @Override // ix5
    public final rp3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var) {
        return ((wx5) this.zza).invokeOnCompletion(z, z2, ws4Var);
    }

    public final ix5 plus(ix5 ix5Var) {
        ((wx5) this.zza).getClass();
        return ix5Var;
    }

    @Override // ix5
    public final void cancel(CancellationException cancellationException) {
        ((wx5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((wx5) this.zza).cancel(null);
    }
}
