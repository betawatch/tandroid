package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zzde implements gk3 {
    private final /* synthetic */ nu2 zza;

    public zzde(nu2 nu2Var) {
        this.zza = nu2Var;
    }

    @Override // h86
    public final nl2 attachChild(ql2 ql2Var) {
        return ((v86) this.zza).attachChild(ql2Var);
    }

    @Override // gk3
    public final Object await(x13 x13Var) {
        return ((ou2) this.zza).h(x13Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException i86Var;
        v86 v86Var = (v86) this.zza;
        if (th != null) {
            v86Var.getClass();
            i86Var = v86.M(v86Var, th);
        } else {
            i86Var = new i86(v86Var.l(), null, v86Var);
        }
        v86Var.j(i86Var);
        return true;
    }

    @Override // k23
    public final Object fold(Object obj, q15 q15Var) {
        v86 v86Var = (v86) this.zza;
        v86Var.getClass();
        q15Var.getClass();
        return q15Var.invoke(obj, v86Var);
    }

    @Override // k23
    public final i23 get(j23 j23Var) {
        v86 v86Var = (v86) this.zza;
        v86Var.getClass();
        return t2f.a(v86Var, j23Var);
    }

    @Override // h86
    public final CancellationException getCancellationException() {
        return ((v86) this.zza).getCancellationException();
    }

    @Override // h86
    public final tqa getChildren() {
        return ((v86) this.zza).getChildren();
    }

    @Override // gk3
    public final Object getCompleted() {
        return ((ou2) this.zza).q();
    }

    @Override // gk3
    public final Throwable getCompletionExceptionOrNull() {
        return ((v86) this.zza).getCompletionExceptionOrNull();
    }

    @Override // i23
    public final j23 getKey() {
        this.zza.getClass();
        return nu7.b;
    }

    public final qka getOnAwait() {
        ou2 ou2Var = (ou2) this.zza;
        ou2Var.getClass();
        wsc.a(3, s86.a);
        wsc.a(3, t86.a);
        return new zp8(ou2Var, (byte) 17);
    }

    public final oka getOnJoin() {
        v86 v86Var = (v86) this.zza;
        v86Var.getClass();
        wsc.a(3, u86.a);
        return new pka(v86Var);
    }

    public final h86 getParent() {
        v86 v86Var = (v86) this.zza;
        v86Var.getClass();
        nl2 nl2Var = (nl2) ez.a.getObjectVolatile(v86Var, v86.a);
        if (nl2Var != null) {
            return nl2Var.getParent();
        }
        return null;
    }

    @Override // h86
    public final aw3 invokeOnCompletion(c15 c15Var) {
        return ((v86) this.zza).invokeOnCompletion(c15Var);
    }

    @Override // h86
    public final boolean isActive() {
        return ((v86) this.zza).isActive();
    }

    @Override // h86
    public final boolean isCancelled() {
        return ((v86) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((v86) this.zza).v() instanceof v16);
    }

    @Override // h86
    public final Object join(x13 x13Var) {
        return ((v86) this.zza).join(x13Var);
    }

    @Override // k23
    public final k23 minusKey(j23 j23Var) {
        v86 v86Var = (v86) this.zza;
        v86Var.getClass();
        return t2f.b(v86Var, j23Var);
    }

    @Override // k23
    public final k23 plus(k23 k23Var) {
        v86 v86Var = (v86) this.zza;
        v86Var.getClass();
        return t2f.c(v86Var, k23Var);
    }

    @Override // h86
    public final boolean start() {
        return ((v86) this.zza).start();
    }

    @Override // h86
    public final aw3 invokeOnCompletion(boolean z, boolean z2, c15 c15Var) {
        return ((v86) this.zza).invokeOnCompletion(z, z2, c15Var);
    }

    public final h86 plus(h86 h86Var) {
        ((v86) this.zza).getClass();
        return h86Var;
    }

    @Override // h86
    public final void cancel(CancellationException cancellationException) {
        ((v86) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((v86) this.zza).cancel(null);
    }
}
