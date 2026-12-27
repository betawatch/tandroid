package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzft extends b0c implements w05 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, p13 p13Var) {
        super(1, p13Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // hi0
    public final p13 create(p13 p13Var) {
        return new zzft(this.zzb, this.zzc, p13Var);
    }

    @Override // w05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((p13) obj)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = k9h.a(j, zzfsVar, this);
            l23 l23Var = l23.a;
            if (a == l23Var) {
                return l23Var;
            }
        }
        return rde.a;
    }
}
