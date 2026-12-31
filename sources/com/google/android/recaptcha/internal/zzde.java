package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzde implements mf3 {
    private final /* synthetic */ bq2 zza;

    public zzde(bq2 bq2Var) {
        this.zza = bq2Var;
    }

    @Override // xy5
    public final fh2 attachChild(ih2 ih2Var) {
        return ((lz5) this.zza).attachChild(ih2Var);
    }

    @Override // mf3
    public final Object await(hx2 hx2Var) {
        return ((cq2) this.zza).h(hx2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException yy5Var;
        lz5 lz5Var = (lz5) this.zza;
        if (th != null) {
            lz5Var.getClass();
            yy5Var = lz5.M(lz5Var, th);
        } else {
            yy5Var = new yy5(lz5Var.l(), null, lz5Var);
        }
        lz5Var.j(yy5Var);
        return true;
    }

    @Override // ux2
    public final Object fold(Object obj, vu4 vu4Var) {
        lz5 lz5Var = (lz5) this.zza;
        lz5Var.getClass();
        vu4Var.getClass();
        return vu4Var.invoke(obj, lz5Var);
    }

    @Override // ux2
    public final sx2 get(tx2 tx2Var) {
        lz5 lz5Var = (lz5) this.zza;
        lz5Var.getClass();
        return rqh.a(lz5Var, tx2Var);
    }

    @Override // xy5
    public final CancellationException getCancellationException() {
        return ((lz5) this.zza).getCancellationException();
    }

    @Override // xy5
    public final vba getChildren() {
        return ((lz5) this.zza).getChildren();
    }

    @Override // mf3
    public final Object getCompleted() {
        return ((cq2) this.zza).q();
    }

    @Override // mf3
    public final Throwable getCompletionExceptionOrNull() {
        return ((lz5) this.zza).getCompletionExceptionOrNull();
    }

    @Override // sx2
    public final tx2 getKey() {
        this.zza.getClass();
        return fk7.c;
    }

    public final a6a getOnAwait() {
        cq2 cq2Var = (cq2) this.zza;
        cq2Var.getClass();
        pef.a(3, iz5.a);
        pef.a(3, jz5.a);
        return new xt5(cq2Var);
    }

    public final z5a getOnJoin() {
        lz5 lz5Var = (lz5) this.zza;
        lz5Var.getClass();
        pef.a(3, kz5.a);
        return new v9(lz5Var);
    }

    public final xy5 getParent() {
        lz5 lz5Var = (lz5) this.zza;
        lz5Var.getClass();
        fh2 fh2Var = (fh2) jy.a.getObjectVolatile(lz5Var, lz5.a);
        if (fh2Var != null) {
            return fh2Var.getParent();
        }
        return null;
    }

    @Override // xy5
    public final er3 invokeOnCompletion(hu4 hu4Var) {
        return ((lz5) this.zza).invokeOnCompletion(hu4Var);
    }

    @Override // xy5
    public final boolean isActive() {
        return ((lz5) this.zza).isActive();
    }

    @Override // xy5
    public final boolean isCancelled() {
        return ((lz5) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((lz5) this.zza).v() instanceof ps5);
    }

    @Override // xy5
    public final Object join(hx2 hx2Var) {
        return ((lz5) this.zza).join(hx2Var);
    }

    @Override // ux2
    public final ux2 minusKey(tx2 tx2Var) {
        lz5 lz5Var = (lz5) this.zza;
        lz5Var.getClass();
        return rqh.b(lz5Var, tx2Var);
    }

    @Override // ux2
    public final ux2 plus(ux2 ux2Var) {
        lz5 lz5Var = (lz5) this.zza;
        lz5Var.getClass();
        return rqh.c(lz5Var, ux2Var);
    }

    @Override // xy5
    public final boolean start() {
        return ((lz5) this.zza).start();
    }

    @Override // xy5
    public final er3 invokeOnCompletion(boolean z, boolean z2, hu4 hu4Var) {
        return ((lz5) this.zza).invokeOnCompletion(z, z2, hu4Var);
    }

    public final xy5 plus(xy5 xy5Var) {
        ((lz5) this.zza).getClass();
        return xy5Var;
    }

    @Override // xy5
    public final void cancel(CancellationException cancellationException) {
        ((lz5) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((lz5) this.zza).cancel(null);
    }
}
