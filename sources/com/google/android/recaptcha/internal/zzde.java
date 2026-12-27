package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzde implements xj3 {
    private final /* synthetic */ fu2 zza;

    public zzde(fu2 fu2Var) {
        this.zza = fu2Var;
    }

    @Override // z76
    public final el2 attachChild(hl2 hl2Var) {
        return ((n86) this.zza).attachChild(hl2Var);
    }

    @Override // xj3
    public final Object await(p13 p13Var) {
        return ((gu2) this.zza).h(p13Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException a86Var;
        n86 n86Var = (n86) this.zza;
        if (th != null) {
            n86Var.getClass();
            a86Var = n86.M(n86Var, th);
        } else {
            a86Var = new a86(n86Var.l(), null, n86Var);
        }
        n86Var.j(a86Var);
        return true;
    }

    @Override // c23
    public final Object fold(Object obj, k15 k15Var) {
        n86 n86Var = (n86) this.zza;
        n86Var.getClass();
        k15Var.getClass();
        return k15Var.invoke(obj, n86Var);
    }

    @Override // c23
    public final a23 get(b23 b23Var) {
        n86 n86Var = (n86) this.zza;
        n86Var.getClass();
        return fmg.a(n86Var, b23Var);
    }

    @Override // z76
    public final CancellationException getCancellationException() {
        return ((n86) this.zza).getCancellationException();
    }

    @Override // z76
    public final lqa getChildren() {
        return ((n86) this.zza).getChildren();
    }

    @Override // xj3
    public final Object getCompleted() {
        return ((gu2) this.zza).q();
    }

    @Override // xj3
    public final Throwable getCompletionExceptionOrNull() {
        return ((n86) this.zza).getCompletionExceptionOrNull();
    }

    @Override // a23
    public final b23 getKey() {
        this.zza.getClass();
        return ju7.b;
    }

    public final ika getOnAwait() {
        gu2 gu2Var = (gu2) this.zza;
        gu2Var.getClass();
        ace.a(3, k86.a);
        ace.a(3, l86.a);
        return new jka(gu2Var);
    }

    public final hka getOnJoin() {
        n86 n86Var = (n86) this.zza;
        n86Var.getClass();
        ace.a(3, m86.a);
        return new zl8(n86Var, (byte) 18);
    }

    public final z76 getParent() {
        n86 n86Var = (n86) this.zza;
        n86Var.getClass();
        el2 el2Var = (el2) cz.a.getObjectVolatile(n86Var, n86.a);
        if (el2Var != null) {
            return el2Var.getParent();
        }
        return null;
    }

    @Override // z76
    public final uv3 invokeOnCompletion(w05 w05Var) {
        return ((n86) this.zza).invokeOnCompletion(w05Var);
    }

    @Override // z76
    public final boolean isActive() {
        return ((n86) this.zza).isActive();
    }

    @Override // z76
    public final boolean isCancelled() {
        return ((n86) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((n86) this.zza).v() instanceof n16);
    }

    @Override // z76
    public final Object join(p13 p13Var) {
        return ((n86) this.zza).join(p13Var);
    }

    @Override // c23
    public final c23 minusKey(b23 b23Var) {
        n86 n86Var = (n86) this.zza;
        n86Var.getClass();
        return fmg.b(n86Var, b23Var);
    }

    @Override // c23
    public final c23 plus(c23 c23Var) {
        n86 n86Var = (n86) this.zza;
        n86Var.getClass();
        return fmg.c(n86Var, c23Var);
    }

    @Override // z76
    public final boolean start() {
        return ((n86) this.zza).start();
    }

    @Override // z76
    public final uv3 invokeOnCompletion(boolean z, boolean z2, w05 w05Var) {
        return ((n86) this.zza).invokeOnCompletion(z, z2, w05Var);
    }

    public final z76 plus(z76 z76Var) {
        ((n86) this.zza).getClass();
        return z76Var;
    }

    @Override // z76
    public final void cancel(CancellationException cancellationException) {
        ((n86) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((n86) this.zza).cancel(null);
    }
}
