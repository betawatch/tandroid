package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zzde implements ek3 {
    private final /* synthetic */ lu2 zza;

    public zzde(lu2 lu2Var) {
        this.zza = lu2Var;
    }

    @Override // e86
    public final ll2 attachChild(ol2 ol2Var) {
        return ((s86) this.zza).attachChild(ol2Var);
    }

    @Override // ek3
    public final Object await(v13 v13Var) {
        return ((mu2) this.zza).h(v13Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException f86Var;
        s86 s86Var = (s86) this.zza;
        if (th != null) {
            s86Var.getClass();
            f86Var = s86.M(s86Var, th);
        } else {
            f86Var = new f86(s86Var.l(), null, s86Var);
        }
        s86Var.j(f86Var);
        return true;
    }

    @Override // i23
    public final Object fold(Object obj, o15 o15Var) {
        s86 s86Var = (s86) this.zza;
        s86Var.getClass();
        o15Var.getClass();
        return o15Var.invoke(obj, s86Var);
    }

    @Override // i23
    public final g23 get(h23 h23Var) {
        s86 s86Var = (s86) this.zza;
        s86Var.getClass();
        return q1f.a(s86Var, h23Var);
    }

    @Override // e86
    public final CancellationException getCancellationException() {
        return ((s86) this.zza).getCancellationException();
    }

    @Override // e86
    public final tpa getChildren() {
        return ((s86) this.zza).getChildren();
    }

    @Override // ek3
    public final Object getCompleted() {
        return ((mu2) this.zza).q();
    }

    @Override // ek3
    public final Throwable getCompletionExceptionOrNull() {
        return ((s86) this.zza).getCompletionExceptionOrNull();
    }

    @Override // g23
    public final h23 getKey() {
        this.zza.getClass();
        return zt7.b;
    }

    public final pja getOnAwait() {
        mu2 mu2Var = (mu2) this.zza;
        mu2Var.getClass();
        nrc.a(3, p86.a);
        nrc.a(3, q86.a);
        return new ap8(mu2Var, (byte) 17);
    }

    public final nja getOnJoin() {
        s86 s86Var = (s86) this.zza;
        s86Var.getClass();
        nrc.a(3, r86.a);
        return new oja(s86Var);
    }

    public final e86 getParent() {
        s86 s86Var = (s86) this.zza;
        s86Var.getClass();
        ll2 ll2Var = (ll2) ez.a.getObjectVolatile(s86Var, s86.a);
        if (ll2Var != null) {
            return ll2Var.getParent();
        }
        return null;
    }

    @Override // e86
    public final yv3 invokeOnCompletion(a15 a15Var) {
        return ((s86) this.zza).invokeOnCompletion(a15Var);
    }

    @Override // e86
    public final boolean isActive() {
        return ((s86) this.zza).isActive();
    }

    @Override // e86
    public final boolean isCancelled() {
        return ((s86) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((s86) this.zza).v() instanceof r16);
    }

    @Override // e86
    public final Object join(v13 v13Var) {
        return ((s86) this.zza).join(v13Var);
    }

    @Override // i23
    public final i23 minusKey(h23 h23Var) {
        s86 s86Var = (s86) this.zza;
        s86Var.getClass();
        return q1f.b(s86Var, h23Var);
    }

    @Override // i23
    public final i23 plus(i23 i23Var) {
        s86 s86Var = (s86) this.zza;
        s86Var.getClass();
        return q1f.c(s86Var, i23Var);
    }

    @Override // e86
    public final boolean start() {
        return ((s86) this.zza).start();
    }

    @Override // e86
    public final yv3 invokeOnCompletion(boolean z, boolean z2, a15 a15Var) {
        return ((s86) this.zza).invokeOnCompletion(z, z2, a15Var);
    }

    public final e86 plus(e86 e86Var) {
        ((s86) this.zza).getClass();
        return e86Var;
    }

    @Override // e86
    public final void cancel(CancellationException cancellationException) {
        ((s86) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((s86) this.zza).cancel(null);
    }
}
