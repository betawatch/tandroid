package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zzde implements kg3 {
    private final /* synthetic */ ds2 zza;

    public zzde(ds2 ds2Var) {
        this.zza = ds2Var;
    }

    @Override // f26
    public final hj2 attachChild(kj2 kj2Var) {
        return ((t26) this.zza).attachChild(kj2Var);
    }

    @Override // kg3
    public final Object await(nz2 nz2Var) {
        return ((es2) this.zza).h(nz2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException g26Var;
        t26 t26Var = (t26) this.zza;
        if (th != null) {
            t26Var.getClass();
            g26Var = t26.M(t26Var, th);
        } else {
            g26Var = new g26(t26Var.l(), null, t26Var);
        }
        t26Var.j(g26Var);
        return true;
    }

    @Override // a03
    public final Object fold(Object obj, ow4 ow4Var) {
        t26 t26Var = (t26) this.zza;
        t26Var.getClass();
        ow4Var.getClass();
        return ow4Var.invoke(obj, t26Var);
    }

    @Override // a03
    public final yz2 get(zz2 zz2Var) {
        t26 t26Var = (t26) this.zza;
        t26Var.getClass();
        return yre.a(t26Var, zz2Var);
    }

    @Override // f26
    public final CancellationException getCancellationException() {
        return ((t26) this.zza).getCancellationException();
    }

    @Override // f26
    public final eja getChildren() {
        return ((t26) this.zza).getChildren();
    }

    @Override // kg3
    public final Object getCompleted() {
        return ((es2) this.zza).q();
    }

    @Override // kg3
    public final Throwable getCompletionExceptionOrNull() {
        return ((t26) this.zza).getCompletionExceptionOrNull();
    }

    @Override // yz2
    public final zz2 getKey() {
        this.zza.getClass();
        return nm5.c;
    }

    public final ada getOnAwait() {
        es2 es2Var = (es2) this.zza;
        es2Var.getClass();
        nkc.a(3, q26.a);
        nkc.a(3, r26.a);
        return new v9(es2Var);
    }

    public final zca getOnJoin() {
        t26 t26Var = (t26) this.zza;
        t26Var.getClass();
        nkc.a(3, s26.a);
        return new lx5(t26Var);
    }

    public final f26 getParent() {
        t26 t26Var = (t26) this.zza;
        t26Var.getClass();
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(t26Var, t26.a);
        if (hj2Var != null) {
            return hj2Var.getParent();
        }
        return null;
    }

    @Override // f26
    public final hs3 invokeOnCompletion(aw4 aw4Var) {
        return ((t26) this.zza).invokeOnCompletion(aw4Var);
    }

    @Override // f26
    public final boolean isActive() {
        return ((t26) this.zza).isActive();
    }

    @Override // f26
    public final boolean isCancelled() {
        return ((t26) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((t26) this.zza).v() instanceof dw5);
    }

    @Override // f26
    public final Object join(nz2 nz2Var) {
        return ((t26) this.zza).join(nz2Var);
    }

    @Override // a03
    public final a03 minusKey(zz2 zz2Var) {
        t26 t26Var = (t26) this.zza;
        t26Var.getClass();
        return yre.b(t26Var, zz2Var);
    }

    @Override // a03
    public final a03 plus(a03 a03Var) {
        t26 t26Var = (t26) this.zza;
        t26Var.getClass();
        return yre.c(t26Var, a03Var);
    }

    @Override // f26
    public final boolean start() {
        return ((t26) this.zza).start();
    }

    @Override // f26
    public final hs3 invokeOnCompletion(boolean z, boolean z2, aw4 aw4Var) {
        return ((t26) this.zza).invokeOnCompletion(z, z2, aw4Var);
    }

    public final f26 plus(f26 f26Var) {
        ((t26) this.zza).getClass();
        return f26Var;
    }

    @Override // f26
    public final void cancel(CancellationException cancellationException) {
        ((t26) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((t26) this.zza).cancel(null);
    }
}
