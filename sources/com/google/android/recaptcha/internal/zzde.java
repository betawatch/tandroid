package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zzde implements ng3 {
    private final /* synthetic */ fs2 zza;

    public zzde(fs2 fs2Var) {
        this.zza = fs2Var;
    }

    @Override // u16
    public final hj2 attachChild(kj2 kj2Var) {
        return ((i26) this.zza).attachChild(kj2Var);
    }

    @Override // ng3
    public final Object await(qz2 qz2Var) {
        return ((gs2) this.zza).h(qz2Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException v16Var;
        i26 i26Var = (i26) this.zza;
        if (th != null) {
            i26Var.getClass();
            v16Var = i26.M(i26Var, th);
        } else {
            v16Var = new v16(i26Var.l(), null, i26Var);
        }
        i26Var.j(v16Var);
        return true;
    }

    @Override // d03
    public final Object fold(Object obj, jw4 jw4Var) {
        i26 i26Var = (i26) this.zza;
        i26Var.getClass();
        jw4Var.getClass();
        return jw4Var.invoke(obj, i26Var);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        i26 i26Var = (i26) this.zza;
        i26Var.getClass();
        return bpe.a(i26Var, c03Var);
    }

    @Override // u16
    public final CancellationException getCancellationException() {
        return ((i26) this.zza).getCancellationException();
    }

    @Override // u16
    public final iha getChildren() {
        return ((i26) this.zza).getChildren();
    }

    @Override // ng3
    public final Object getCompleted() {
        return ((gs2) this.zza).q();
    }

    @Override // ng3
    public final Throwable getCompletionExceptionOrNull() {
        return ((i26) this.zza).getCompletionExceptionOrNull();
    }

    @Override // b03
    public final c03 getKey() {
        this.zza.getClass();
        return cm5.c;
    }

    public final fba getOnAwait() {
        gs2 gs2Var = (gs2) this.zza;
        gs2Var.getClass();
        zhc.a(3, f26.a);
        zhc.a(3, g26.a);
        return new ax5(gs2Var);
    }

    public final eba getOnJoin() {
        i26 i26Var = (i26) this.zza;
        i26Var.getClass();
        zhc.a(3, h26.a);
        return new v9(i26Var);
    }

    public final u16 getParent() {
        i26 i26Var = (i26) this.zza;
        i26Var.getClass();
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(i26Var, i26.a);
        if (hj2Var != null) {
            return hj2Var.getParent();
        }
        return null;
    }

    @Override // u16
    public final es3 invokeOnCompletion(vv4 vv4Var) {
        return ((i26) this.zza).invokeOnCompletion(vv4Var);
    }

    @Override // u16
    public final boolean isActive() {
        return ((i26) this.zza).isActive();
    }

    @Override // u16
    public final boolean isCancelled() {
        return ((i26) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((i26) this.zza).v() instanceof tv5);
    }

    @Override // u16
    public final Object join(qz2 qz2Var) {
        return ((i26) this.zza).join(qz2Var);
    }

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        i26 i26Var = (i26) this.zza;
        i26Var.getClass();
        return bpe.b(i26Var, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        i26 i26Var = (i26) this.zza;
        i26Var.getClass();
        return bpe.c(i26Var, d03Var);
    }

    @Override // u16
    public final boolean start() {
        return ((i26) this.zza).start();
    }

    @Override // u16
    public final es3 invokeOnCompletion(boolean z, boolean z2, vv4 vv4Var) {
        return ((i26) this.zza).invokeOnCompletion(z, z2, vv4Var);
    }

    public final u16 plus(u16 u16Var) {
        ((i26) this.zza).getClass();
        return u16Var;
    }

    @Override // u16
    public final void cancel(CancellationException cancellationException) {
        ((i26) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((i26) this.zza).cancel(null);
    }
}
