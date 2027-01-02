package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzde implements ie3 {
    private final /* synthetic */ fp2 zza;

    public zzde(fp2 fp2Var) {
        this.zza = fp2Var;
    }

    @Override // vw5
    public final kg2 attachChild(ng2 ng2Var) {
        return ((jx5) this.zza).attachChild(ng2Var);
    }

    @Override // ie3
    public final Object await(iw2 iw2Var) {
        return ((gp2) this.zza).h(iw2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException ww5Var;
        jx5 jx5Var = (jx5) this.zza;
        if (th != null) {
            jx5Var.getClass();
            ww5Var = jx5.M(jx5Var, th);
        } else {
            ww5Var = new ww5(jx5Var.l(), null, jx5Var);
        }
        jx5Var.j(ww5Var);
        return true;
    }

    @Override // uw2
    public final Object fold(Object obj, bt4 bt4Var) {
        jx5 jx5Var = (jx5) this.zza;
        jx5Var.getClass();
        bt4Var.getClass();
        return bt4Var.invoke(obj, jx5Var);
    }

    @Override // uw2
    public final sw2 get(tw2 tw2Var) {
        jx5 jx5Var = (jx5) this.zza;
        jx5Var.getClass();
        return lqh.a(jx5Var, tw2Var);
    }

    @Override // vw5
    public final CancellationException getCancellationException() {
        return ((jx5) this.zza).getCancellationException();
    }

    @Override // vw5
    public final i7a getChildren() {
        return ((jx5) this.zza).getChildren();
    }

    @Override // ie3
    public final Object getCompleted() {
        return ((gp2) this.zza).q();
    }

    @Override // ie3
    public final Throwable getCompletionExceptionOrNull() {
        return ((jx5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // sw2
    public final tw2 getKey() {
        this.zza.getClass();
        return qh7.c;
    }

    public final p1a getOnAwait() {
        gp2 gp2Var = (gp2) this.zza;
        gp2Var.getClass();
        oef.a(3, gx5.a);
        oef.a(3, hx5.a);
        return new v9(gp2Var);
    }

    public final n1a getOnJoin() {
        jx5 jx5Var = (jx5) this.zza;
        jx5Var.getClass();
        oef.a(3, ix5.a);
        return new o1a(jx5Var);
    }

    public final vw5 getParent() {
        jx5 jx5Var = (jx5) this.zza;
        jx5Var.getClass();
        kg2 kg2Var = (kg2) iy.a.getObjectVolatile(jx5Var, jx5.a);
        if (kg2Var != null) {
            return kg2Var.getParent();
        }
        return null;
    }

    @Override // vw5
    public final vp3 invokeOnCompletion(ns4 ns4Var) {
        return ((jx5) this.zza).invokeOnCompletion(ns4Var);
    }

    @Override // vw5
    public final boolean isActive() {
        return ((jx5) this.zza).isActive();
    }

    @Override // vw5
    public final boolean isCancelled() {
        return ((jx5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((jx5) this.zza).v() instanceof rq5);
    }

    @Override // vw5
    public final Object join(iw2 iw2Var) {
        return ((jx5) this.zza).join(iw2Var);
    }

    @Override // uw2
    public final uw2 minusKey(tw2 tw2Var) {
        jx5 jx5Var = (jx5) this.zza;
        jx5Var.getClass();
        return lqh.b(jx5Var, tw2Var);
    }

    @Override // uw2
    public final uw2 plus(uw2 uw2Var) {
        jx5 jx5Var = (jx5) this.zza;
        jx5Var.getClass();
        return lqh.c(jx5Var, uw2Var);
    }

    @Override // vw5
    public final boolean start() {
        return ((jx5) this.zza).start();
    }

    @Override // vw5
    public final vp3 invokeOnCompletion(boolean z, boolean z2, ns4 ns4Var) {
        return ((jx5) this.zza).invokeOnCompletion(z, z2, ns4Var);
    }

    public final vw5 plus(vw5 vw5Var) {
        ((jx5) this.zza).getClass();
        return vw5Var;
    }

    @Override // vw5
    public final void cancel(CancellationException cancellationException) {
        ((jx5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((jx5) this.zza).cancel(null);
    }
}
