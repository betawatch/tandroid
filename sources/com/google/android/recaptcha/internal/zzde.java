package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzde implements wj3 {
    private final /* synthetic */ eu2 zza;

    public zzde(eu2 eu2Var) {
        this.zza = eu2Var;
    }

    @Override // x76
    public final dl2 attachChild(gl2 gl2Var) {
        return ((l86) this.zza).attachChild(gl2Var);
    }

    @Override // wj3
    public final Object await(o13 o13Var) {
        return ((fu2) this.zza).h(o13Var);
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException y76Var;
        l86 l86Var = (l86) this.zza;
        if (th != null) {
            l86Var.getClass();
            y76Var = l86.M(l86Var, th);
        } else {
            y76Var = new y76(l86Var.l(), null, l86Var);
        }
        l86Var.j(y76Var);
        return true;
    }

    @Override // b23
    public final Object fold(Object obj, j15 j15Var) {
        l86 l86Var = (l86) this.zza;
        l86Var.getClass();
        j15Var.getClass();
        return j15Var.invoke(obj, l86Var);
    }

    @Override // b23
    public final z13 get(a23 a23Var) {
        l86 l86Var = (l86) this.zza;
        l86Var.getClass();
        return wkg.a(l86Var, a23Var);
    }

    @Override // x76
    public final CancellationException getCancellationException() {
        return ((l86) this.zza).getCancellationException();
    }

    @Override // x76
    public final mpa getChildren() {
        return ((l86) this.zza).getChildren();
    }

    @Override // wj3
    public final Object getCompleted() {
        return ((fu2) this.zza).q();
    }

    @Override // wj3
    public final Throwable getCompletionExceptionOrNull() {
        return ((l86) this.zza).getCompletionExceptionOrNull();
    }

    @Override // z13
    public final a23 getKey() {
        this.zza.getClass();
        return vt7.b;
    }

    public final hja getOnAwait() {
        fu2 fu2Var = (fu2) this.zza;
        fu2Var.getClass();
        oae.a(3, i86.a);
        oae.a(3, j86.a);
        return new ija(fu2Var);
    }

    public final gja getOnJoin() {
        l86 l86Var = (l86) this.zza;
        l86Var.getClass();
        oae.a(3, k86.a);
        return new zk8(l86Var, (byte) 18);
    }

    public final x76 getParent() {
        l86 l86Var = (l86) this.zza;
        l86Var.getClass();
        dl2 dl2Var = (dl2) cz.a.getObjectVolatile(l86Var, l86.a);
        if (dl2Var != null) {
            return dl2Var.getParent();
        }
        return null;
    }

    @Override // x76
    public final tv3 invokeOnCompletion(v05 v05Var) {
        return ((l86) this.zza).invokeOnCompletion(v05Var);
    }

    @Override // x76
    public final boolean isActive() {
        return ((l86) this.zza).isActive();
    }

    @Override // x76
    public final boolean isCancelled() {
        return ((l86) this.zza).isCancelled();
    }

    public final boolean isCompleted() {
        return !(((l86) this.zza).v() instanceof l16);
    }

    @Override // x76
    public final Object join(o13 o13Var) {
        return ((l86) this.zza).join(o13Var);
    }

    @Override // b23
    public final b23 minusKey(a23 a23Var) {
        l86 l86Var = (l86) this.zza;
        l86Var.getClass();
        return wkg.b(l86Var, a23Var);
    }

    @Override // b23
    public final b23 plus(b23 b23Var) {
        l86 l86Var = (l86) this.zza;
        l86Var.getClass();
        return wkg.c(l86Var, b23Var);
    }

    @Override // x76
    public final boolean start() {
        return ((l86) this.zza).start();
    }

    @Override // x76
    public final tv3 invokeOnCompletion(boolean z, boolean z2, v05 v05Var) {
        return ((l86) this.zza).invokeOnCompletion(z, z2, v05Var);
    }

    public final x76 plus(x76 x76Var) {
        ((l86) this.zza).getClass();
        return x76Var;
    }

    @Override // x76
    public final void cancel(CancellationException cancellationException) {
        ((l86) this.zza).cancel(cancellationException);
    }

    public final /* synthetic */ void cancel() {
        ((l86) this.zza).cancel(null);
    }
}
