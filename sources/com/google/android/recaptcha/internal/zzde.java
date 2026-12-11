package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zzde implements ag3 {
    private final /* synthetic */ tr2 zza;

    public zzde(tr2 tr2Var) {
        this.zza = tr2Var;
    }

    @Override // t06
    public final vi2 attachChild(yi2 yi2Var) {
        return ((h16) this.zza).attachChild(yi2Var);
    }

    @Override // ag3
    public final Object await(dz2 dz2Var) {
        return ((ur2) this.zza).h(dz2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException u06Var;
        h16 h16Var = (h16) this.zza;
        if (th != null) {
            h16Var.getClass();
            u06Var = h16.M(h16Var, th);
        } else {
            u06Var = new u06(h16Var.l(), null, h16Var);
        }
        h16Var.j(u06Var);
        return true;
    }

    @Override // qz2
    public final Object fold(Object obj, rv4 rv4Var) {
        h16 h16Var = (h16) this.zza;
        h16Var.getClass();
        rv4Var.getClass();
        return rv4Var.invoke(obj, h16Var);
    }

    @Override // qz2
    public final oz2 get(pz2 pz2Var) {
        h16 h16Var = (h16) this.zza;
        h16Var.getClass();
        return pme.a(h16Var, pz2Var);
    }

    @Override // t06
    public final CancellationException getCancellationException() {
        return ((h16) this.zza).getCancellationException();
    }

    @Override // t06
    public final xfa getChildren() {
        return ((h16) this.zza).getChildren();
    }

    @Override // ag3
    public final Object getCompleted() {
        return ((ur2) this.zza).q();
    }

    @Override // ag3
    public final Throwable getCompletionExceptionOrNull() {
        return ((h16) this.zza).getCompletionExceptionOrNull();
    }

    @Override // oz2
    public final pz2 getKey() {
        this.zza.getClass();
        return cl5.c;
    }

    public final u9a getOnAwait() {
        ur2 ur2Var = (ur2) this.zza;
        ur2Var.getClass();
        vfc.a(3, e16.a);
        vfc.a(3, f16.a);
        return new u9(ur2Var);
    }

    public final t9a getOnJoin() {
        h16 h16Var = (h16) this.zza;
        h16Var.getClass();
        vfc.a(3, g16.a);
        return new fu8(h16Var, (byte) 12);
    }

    public final t06 getParent() {
        h16 h16Var = (h16) this.zza;
        h16Var.getClass();
        vi2 vi2Var = (vi2) ay.a.getObjectVolatile(h16Var, h16.a);
        if (vi2Var != null) {
            return vi2Var.getParent();
        }
        return null;
    }

    @Override // t06
    public final nr3 invokeOnCompletion(dv4 dv4Var) {
        return ((h16) this.zza).invokeOnCompletion(dv4Var);
    }

    @Override // t06
    public final boolean isActive() {
        return ((h16) this.zza).isActive();
    }

    @Override // t06
    public final boolean isCancelled() {
        return ((h16) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((h16) this.zza).v() instanceof tu5);
    }

    @Override // t06
    public final Object join(dz2 dz2Var) {
        return ((h16) this.zza).join(dz2Var);
    }

    @Override // qz2
    public final qz2 minusKey(pz2 pz2Var) {
        h16 h16Var = (h16) this.zza;
        h16Var.getClass();
        return pme.b(h16Var, pz2Var);
    }

    @Override // qz2
    public final qz2 plus(qz2 qz2Var) {
        h16 h16Var = (h16) this.zza;
        h16Var.getClass();
        return pme.c(h16Var, qz2Var);
    }

    @Override // t06
    public final boolean start() {
        return ((h16) this.zza).start();
    }

    @Override // t06
    public final nr3 invokeOnCompletion(boolean z, boolean z2, dv4 dv4Var) {
        return ((h16) this.zza).invokeOnCompletion(z, z2, dv4Var);
    }

    public final t06 plus(t06 t06Var) {
        ((h16) this.zza).getClass();
        return t06Var;
    }

    @Override // t06
    public final void cancel(CancellationException cancellationException) {
        ((h16) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((h16) this.zza).cancel(null);
    }
}
