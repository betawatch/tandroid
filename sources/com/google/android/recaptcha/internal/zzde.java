package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zzde implements ch3 {
    private final /* synthetic */ qr2 zza;

    public zzde(qr2 qr2Var) {
        this.zza = qr2Var;
    }

    @Override // h26
    public final ri2 attachChild(ui2 ui2Var) {
        return ((v26) this.zza).attachChild(ui2Var);
    }

    @Override // ch3
    public final Object await(uy2 uy2Var) {
        return ((rr2) this.zza).h(uy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException i26Var;
        v26 v26Var = (v26) this.zza;
        if (th != null) {
            v26Var.getClass();
            i26Var = v26.M(v26Var, th);
        } else {
            i26Var = new i26(v26Var.l(), null, v26Var);
        }
        v26Var.j(i26Var);
        return true;
    }

    @Override // hz2
    public final Object fold(Object obj, kx4 kx4Var) {
        v26 v26Var = (v26) this.zza;
        v26Var.getClass();
        kx4Var.getClass();
        return kx4Var.invoke(obj, v26Var);
    }

    @Override // hz2
    public final fz2 get(gz2 gz2Var) {
        v26 v26Var = (v26) this.zza;
        v26Var.getClass();
        return wdh.a(v26Var, gz2Var);
    }

    @Override // h26
    public final CancellationException getCancellationException() {
        return ((v26) this.zza).getCancellationException();
    }

    @Override // h26
    public final iga getChildren() {
        return ((v26) this.zza).getChildren();
    }

    @Override // ch3
    public final Object getCompleted() {
        return ((rr2) this.zza).q();
    }

    @Override // ch3
    public final Throwable getCompletionExceptionOrNull() {
        return ((v26) this.zza).getCompletionExceptionOrNull();
    }

    @Override // fz2
    public final gz2 getKey() {
        this.zza.getClass();
        return gn7.b;
    }

    public final faa getOnAwait() {
        rr2 rr2Var = (rr2) this.zza;
        rr2Var.getClass();
        s2f.a(3, s26.a);
        s2f.a(3, t26.a);
        return new ph8((Object) rr2Var, (byte) 15);
    }

    public final eaa getOnJoin() {
        v26 v26Var = (v26) this.zza;
        v26Var.getClass();
        s2f.a(3, u26.a);
        return new q19(v26Var, (byte) 12);
    }

    public final h26 getParent() {
        v26 v26Var = (v26) this.zza;
        v26Var.getClass();
        ri2 ri2Var = (ri2) ny.a.getObjectVolatile(v26Var, v26.a);
        if (ri2Var != null) {
            return ri2Var.getParent();
        }
        return null;
    }

    @Override // h26
    public final ts3 invokeOnCompletion(ww4 ww4Var) {
        return ((v26) this.zza).invokeOnCompletion(ww4Var);
    }

    @Override // h26
    public final boolean isActive() {
        return ((v26) this.zza).isActive();
    }

    @Override // h26
    public final boolean isCancelled() {
        return ((v26) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((v26) this.zza).v() instanceof xv5);
    }

    @Override // h26
    public final Object join(uy2 uy2Var) {
        return ((v26) this.zza).join(uy2Var);
    }

    @Override // hz2
    public final hz2 minusKey(gz2 gz2Var) {
        v26 v26Var = (v26) this.zza;
        v26Var.getClass();
        return wdh.b(v26Var, gz2Var);
    }

    @Override // hz2
    public final hz2 plus(hz2 hz2Var) {
        v26 v26Var = (v26) this.zza;
        v26Var.getClass();
        return wdh.c(v26Var, hz2Var);
    }

    @Override // h26
    public final boolean start() {
        return ((v26) this.zza).start();
    }

    @Override // h26
    public final ts3 invokeOnCompletion(boolean z, boolean z2, ww4 ww4Var) {
        return ((v26) this.zza).invokeOnCompletion(z, z2, ww4Var);
    }

    public final h26 plus(h26 h26Var) {
        ((v26) this.zza).getClass();
        return h26Var;
    }

    @Override // h26
    public final void cancel(CancellationException cancellationException) {
        ((v26) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((v26) this.zza).cancel(null);
    }
}
