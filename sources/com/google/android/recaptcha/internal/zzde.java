package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zzde implements bg3 {
    private final /* synthetic */ ur2 zza;

    public zzde(ur2 ur2Var) {
        this.zza = ur2Var;
    }

    @Override // v06
    public final vi2 attachChild(yi2 yi2Var) {
        return ((j16) this.zza).attachChild(yi2Var);
    }

    @Override // bg3
    public final Object await(gz2 gz2Var) {
        return ((vr2) this.zza).h(gz2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException w06Var;
        j16 j16Var = (j16) this.zza;
        if (th != null) {
            j16Var.getClass();
            w06Var = j16.M(j16Var, th);
        } else {
            w06Var = new w06(j16Var.l(), null, j16Var);
        }
        j16Var.j(w06Var);
        return true;
    }

    @Override // tz2
    public final Object fold(Object obj, tv4 tv4Var) {
        j16 j16Var = (j16) this.zza;
        j16Var.getClass();
        tv4Var.getClass();
        return tv4Var.invoke(obj, j16Var);
    }

    @Override // tz2
    public final rz2 get(sz2 sz2Var) {
        j16 j16Var = (j16) this.zza;
        j16Var.getClass();
        return xme.a(j16Var, sz2Var);
    }

    @Override // v06
    public final CancellationException getCancellationException() {
        return ((j16) this.zza).getCancellationException();
    }

    @Override // v06
    public final fga getChildren() {
        return ((j16) this.zza).getChildren();
    }

    @Override // bg3
    public final Object getCompleted() {
        return ((vr2) this.zza).q();
    }

    @Override // bg3
    public final Throwable getCompletionExceptionOrNull() {
        return ((j16) this.zza).getCompletionExceptionOrNull();
    }

    @Override // rz2
    public final sz2 getKey() {
        this.zza.getClass();
        return dl5.c;
    }

    public final caa getOnAwait() {
        vr2 vr2Var = (vr2) this.zza;
        vr2Var.getClass();
        hgc.a(3, g16.a);
        hgc.a(3, h16.a);
        return new bw5(vr2Var);
    }

    public final baa getOnJoin() {
        j16 j16Var = (j16) this.zza;
        j16Var.getClass();
        hgc.a(3, i16.a);
        return new n19(j16Var, (byte) 10);
    }

    public final v06 getParent() {
        j16 j16Var = (j16) this.zza;
        j16Var.getClass();
        vi2 vi2Var = (vi2) cy.a.getObjectVolatile(j16Var, j16.a);
        if (vi2Var != null) {
            return vi2Var.getParent();
        }
        return null;
    }

    @Override // v06
    public final or3 invokeOnCompletion(fv4 fv4Var) {
        return ((j16) this.zza).invokeOnCompletion(fv4Var);
    }

    @Override // v06
    public final boolean isActive() {
        return ((j16) this.zza).isActive();
    }

    @Override // v06
    public final boolean isCancelled() {
        return ((j16) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((j16) this.zza).v() instanceof uu5);
    }

    @Override // v06
    public final Object join(gz2 gz2Var) {
        return ((j16) this.zza).join(gz2Var);
    }

    @Override // tz2
    public final tz2 minusKey(sz2 sz2Var) {
        j16 j16Var = (j16) this.zza;
        j16Var.getClass();
        return xme.b(j16Var, sz2Var);
    }

    @Override // tz2
    public final tz2 plus(tz2 tz2Var) {
        j16 j16Var = (j16) this.zza;
        j16Var.getClass();
        return xme.c(j16Var, tz2Var);
    }

    @Override // v06
    public final boolean start() {
        return ((j16) this.zza).start();
    }

    @Override // v06
    public final or3 invokeOnCompletion(boolean z, boolean z2, fv4 fv4Var) {
        return ((j16) this.zza).invokeOnCompletion(z, z2, fv4Var);
    }

    public final v06 plus(v06 v06Var) {
        ((j16) this.zza).getClass();
        return v06Var;
    }

    @Override // v06
    public final void cancel(CancellationException cancellationException) {
        ((j16) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((j16) this.zza).cancel(null);
    }
}
