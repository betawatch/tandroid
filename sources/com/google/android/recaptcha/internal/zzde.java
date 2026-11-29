package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zzde implements bf3 {
    private final /* synthetic */ ar2 zza;

    public zzde(ar2 ar2Var) {
        this.zza = ar2Var;
    }

    @Override // ax5
    public final ei2 attachChild(hi2 hi2Var) {
        return ((ox5) this.zza).attachChild(hi2Var);
    }

    @Override // bf3
    public final Object await(fy2 fy2Var) {
        return ((br2) this.zza).h(fy2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException bx5Var;
        ox5 ox5Var = (ox5) this.zza;
        if (th != null) {
            ox5Var.getClass();
            bx5Var = ox5.M(ox5Var, th);
        } else {
            bx5Var = new bx5(ox5Var.l(), null, ox5Var);
        }
        ox5Var.j(bx5Var);
        return true;
    }

    @Override // sy2
    public final Object fold(Object obj, kt4 kt4Var) {
        ox5 ox5Var = (ox5) this.zza;
        ox5Var.getClass();
        kt4Var.getClass();
        return kt4Var.invoke(obj, ox5Var);
    }

    @Override // sy2
    public final qy2 get(ry2 ry2Var) {
        ox5 ox5Var = (ox5) this.zza;
        ox5Var.getClass();
        return r7e.a(ox5Var, ry2Var);
    }

    @Override // ax5
    public final CancellationException getCancellationException() {
        return ((ox5) this.zza).getCancellationException();
    }

    @Override // ax5
    public final yaa getChildren() {
        return ((ox5) this.zza).getChildren();
    }

    @Override // bf3
    public final Object getCompleted() {
        return ((br2) this.zza).q();
    }

    @Override // bf3
    public final Throwable getCompletionExceptionOrNull() {
        return ((ox5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // qy2
    public final ry2 getKey() {
        this.zza.getClass();
        return jh5.c;
    }

    public final w4a getOnAwait() {
        br2 br2Var = (br2) this.zza;
        br2Var.getClass();
        tac.a(3, lx5.a);
        tac.a(3, mx5.a);
        return new s9(br2Var);
    }

    public final v4a getOnJoin() {
        ox5 ox5Var = (ox5) this.zza;
        ox5Var.getClass();
        tac.a(3, nx5.a);
        return new js5(ox5Var);
    }

    public final ax5 getParent() {
        ox5 ox5Var = (ox5) this.zza;
        ox5Var.getClass();
        ei2 ei2Var = (ei2) fy.a.getObjectVolatile(ox5Var, ox5.a);
        if (ei2Var != null) {
            return ei2Var.getParent();
        }
        return null;
    }

    @Override // ax5
    public final lq3 invokeOnCompletion(ws4 ws4Var) {
        return ((ox5) this.zza).invokeOnCompletion(ws4Var);
    }

    @Override // ax5
    public final boolean isActive() {
        return ((ox5) this.zza).isActive();
    }

    @Override // ax5
    public final boolean isCancelled() {
        return ((ox5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((ox5) this.zza).v() instanceof cr5);
    }

    @Override // ax5
    public final Object join(fy2 fy2Var) {
        return ((ox5) this.zza).join(fy2Var);
    }

    @Override // sy2
    public final sy2 minusKey(ry2 ry2Var) {
        ox5 ox5Var = (ox5) this.zza;
        ox5Var.getClass();
        return r7e.b(ox5Var, ry2Var);
    }

    @Override // sy2
    public final sy2 plus(sy2 sy2Var) {
        ox5 ox5Var = (ox5) this.zza;
        ox5Var.getClass();
        return r7e.c(ox5Var, sy2Var);
    }

    @Override // ax5
    public final boolean start() {
        return ((ox5) this.zza).start();
    }

    @Override // ax5
    public final lq3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var) {
        return ((ox5) this.zza).invokeOnCompletion(z, z2, ws4Var);
    }

    public final ax5 plus(ax5 ax5Var) {
        ((ox5) this.zza).getClass();
        return ax5Var;
    }

    @Override // ax5
    public final void cancel(CancellationException cancellationException) {
        ((ox5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((ox5) this.zza).cancel(null);
    }
}
