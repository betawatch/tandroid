package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzft extends tlb implements lu4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // ng0
    public final wy2 create(wy2 wy2Var) {
        return new zzft(this.zzb, this.zzc, wy2Var);
    }

    @Override // lu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((wy2) obj)).invokeSuspend(ffc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = b7f.a(j, zzfsVar, this);
            sz2 sz2Var = sz2.a;
            if (a == sz2Var) {
                return sz2Var;
            }
        }
        return ffc.a;
    }
}
