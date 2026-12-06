package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zzde implements xf3 {
    private final /* synthetic */ pr2 zza;

    public zzde(pr2 pr2Var) {
        this.zza = pr2Var;
    }

    @Override // rz5
    public final ri2 attachChild(ui2 ui2Var) {
        return ((f06) this.zza).attachChild(ui2Var);
    }

    @Override // xf3
    public final Object await(bz2 bz2Var) {
        return ((qr2) this.zza).h(bz2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException sz5Var;
        f06 f06Var = (f06) this.zza;
        if (th != null) {
            f06Var.getClass();
            sz5Var = f06.M(f06Var, th);
        } else {
            sz5Var = new sz5(f06Var.l(), null, f06Var);
        }
        f06Var.j(sz5Var);
        return true;
    }

    @Override // oz2
    public final Object fold(Object obj, ov4 ov4Var) {
        f06 f06Var = (f06) this.zza;
        f06Var.getClass();
        ov4Var.getClass();
        return ov4Var.invoke(obj, f06Var);
    }

    @Override // oz2
    public final mz2 get(nz2 nz2Var) {
        f06 f06Var = (f06) this.zza;
        f06Var.getClass();
        return eme.a(f06Var, nz2Var);
    }

    @Override // rz5
    public final CancellationException getCancellationException() {
        return ((f06) this.zza).getCancellationException();
    }

    @Override // rz5
    public final kfa getChildren() {
        return ((f06) this.zza).getChildren();
    }

    @Override // xf3
    public final Object getCompleted() {
        return ((qr2) this.zza).q();
    }

    @Override // xf3
    public final Throwable getCompletionExceptionOrNull() {
        return ((f06) this.zza).getCompletionExceptionOrNull();
    }

    @Override // mz2
    public final nz2 getKey() {
        this.zza.getClass();
        return zj5.c;
    }

    public final h9a getOnAwait() {
        qr2 qr2Var = (qr2) this.zza;
        qr2Var.getClass();
        nfc.a(3, c06.a);
        nfc.a(3, d06.a);
        return new u9(qr2Var);
    }

    public final g9a getOnJoin() {
        f06 f06Var = (f06) this.zza;
        f06Var.getClass();
        nfc.a(3, e06.a);
        return new he9(f06Var, (byte) 7);
    }

    public final rz5 getParent() {
        f06 f06Var = (f06) this.zza;
        f06Var.getClass();
        ri2 ri2Var = (ri2) wx.a.getObjectVolatile(f06Var, f06.a);
        if (ri2Var != null) {
            return ri2Var.getParent();
        }
        return null;
    }

    @Override // rz5
    public final lr3 invokeOnCompletion(av4 av4Var) {
        return ((f06) this.zza).invokeOnCompletion(av4Var);
    }

    @Override // rz5
    public final boolean isActive() {
        return ((f06) this.zza).isActive();
    }

    @Override // rz5
    public final boolean isCancelled() {
        return ((f06) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((f06) this.zza).v() instanceof qt5);
    }

    @Override // rz5
    public final Object join(bz2 bz2Var) {
        return ((f06) this.zza).join(bz2Var);
    }

    @Override // oz2
    public final oz2 minusKey(nz2 nz2Var) {
        f06 f06Var = (f06) this.zza;
        f06Var.getClass();
        return eme.b(f06Var, nz2Var);
    }

    @Override // oz2
    public final oz2 plus(oz2 oz2Var) {
        f06 f06Var = (f06) this.zza;
        f06Var.getClass();
        return eme.c(f06Var, oz2Var);
    }

    @Override // rz5
    public final boolean start() {
        return ((f06) this.zza).start();
    }

    @Override // rz5
    public final lr3 invokeOnCompletion(boolean z, boolean z2, av4 av4Var) {
        return ((f06) this.zza).invokeOnCompletion(z, z2, av4Var);
    }

    public final rz5 plus(rz5 rz5Var) {
        ((f06) this.zza).getClass();
        return rz5Var;
    }

    @Override // rz5
    public final void cancel(CancellationException cancellationException) {
        ((f06) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((f06) this.zza).cancel(null);
    }
}
