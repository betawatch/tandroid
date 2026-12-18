package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzde implements bj3 {
    private final /* synthetic */ kt2 zza;

    public zzde(kt2 kt2Var) {
        this.zza = kt2Var;
    }

    @Override // z66
    public final kk2 attachChild(nk2 nk2Var) {
        return ((n76) this.zza).attachChild(nk2Var);
    }

    @Override // bj3
    public final Object await(v03 v03Var) {
        return ((lt2) this.zza).h(v03Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException a76Var;
        n76 n76Var = (n76) this.zza;
        if (th != null) {
            n76Var.getClass();
            a76Var = n76.M(n76Var, th);
        } else {
            a76Var = new a76(n76Var.l(), null, n76Var);
        }
        n76Var.j(a76Var);
        return true;
    }

    @Override // i13
    public final Object fold(Object obj, l05 l05Var) {
        n76 n76Var = (n76) this.zza;
        n76Var.getClass();
        l05Var.getClass();
        return l05Var.invoke(obj, n76Var);
    }

    @Override // i13
    public final g13 get(h13 h13Var) {
        n76 n76Var = (n76) this.zza;
        n76Var.getClass();
        return f0f.a(n76Var, h13Var);
    }

    @Override // z66
    public final CancellationException getCancellationException() {
        return ((n76) this.zza).getCancellationException();
    }

    @Override // z66
    public final cpa getChildren() {
        return ((n76) this.zza).getChildren();
    }

    @Override // bj3
    public final Object getCompleted() {
        return ((lt2) this.zza).q();
    }

    @Override // bj3
    public final Throwable getCompletionExceptionOrNull() {
        return ((n76) this.zza).getCompletionExceptionOrNull();
    }

    @Override // g13
    public final h13 getKey() {
        this.zza.getClass();
        return bt7.b;
    }

    public final yia getOnAwait() {
        lt2 lt2Var = (lt2) this.zza;
        lt2Var.getClass();
        oqc.a(3, k76.a);
        oqc.a(3, l76.a);
        return new v9(lt2Var);
    }

    public final xia getOnJoin() {
        n76 n76Var = (n76) this.zza;
        n76Var.getClass();
        oqc.a(3, m76.a);
        return new x16(n76Var);
    }

    public final z66 getParent() {
        n76 n76Var = (n76) this.zza;
        n76Var.getClass();
        kk2 kk2Var = (kk2) ey.a.getObjectVolatile(n76Var, n76.a);
        if (kk2Var != null) {
            return kk2Var.getParent();
        }
        return null;
    }

    @Override // z66
    public final tu3 invokeOnCompletion(xz4 xz4Var) {
        return ((n76) this.zza).invokeOnCompletion(xz4Var);
    }

    @Override // z66
    public final boolean isActive() {
        return ((n76) this.zza).isActive();
    }

    @Override // z66
    public final boolean isCancelled() {
        return ((n76) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((n76) this.zza).v() instanceof o06);
    }

    @Override // z66
    public final Object join(v03 v03Var) {
        return ((n76) this.zza).join(v03Var);
    }

    @Override // i13
    public final i13 minusKey(h13 h13Var) {
        n76 n76Var = (n76) this.zza;
        n76Var.getClass();
        return f0f.b(n76Var, h13Var);
    }

    @Override // i13
    public final i13 plus(i13 i13Var) {
        n76 n76Var = (n76) this.zza;
        n76Var.getClass();
        return f0f.c(n76Var, i13Var);
    }

    @Override // z66
    public final boolean start() {
        return ((n76) this.zza).start();
    }

    @Override // z66
    public final tu3 invokeOnCompletion(boolean z, boolean z2, xz4 xz4Var) {
        return ((n76) this.zza).invokeOnCompletion(z, z2, xz4Var);
    }

    public final z66 plus(z66 z66Var) {
        ((n76) this.zza).getClass();
        return z66Var;
    }

    @Override // z66
    public final void cancel(CancellationException cancellationException) {
        ((n76) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((n76) this.zza).cancel(null);
    }
}
