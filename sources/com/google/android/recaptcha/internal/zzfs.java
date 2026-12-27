package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzfs extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzgbVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new zzfs(this.zzb, p13Var);
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        fu2 fu2Var;
        int i = this.zza;
        q5h.b(obj);
        if (i == 0) {
            fu2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((gu2) fu2Var).h(this);
            l23 l23Var = l23.a;
            if (h == l23Var) {
                return l23Var;
            }
        }
        return rde.a;
    }
}
