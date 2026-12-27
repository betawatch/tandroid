package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzbf extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzbo zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbo zzboVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzboVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new zzbf(this.zzb, p13Var);
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbf) create((zzgr) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i == 0) {
            zzbe zzbeVar = new zzbe(this.zzb, null);
            this.zza = 1;
            Object b = fng.b(zzbeVar, this);
            l23 l23Var = l23.a;
            if (b == l23Var) {
                return l23Var;
            }
        }
        return rde.a;
    }
}
