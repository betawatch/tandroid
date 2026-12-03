package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzft extends ulb implements nu4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, xy2 xy2Var) {
        super(1, xy2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // og0
    public final xy2 create(xy2 xy2Var) {
        return new zzft(this.zzb, this.zzc, xy2Var);
    }

    @Override // nu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((xy2) obj)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = b7f.a(j, zzfsVar, this);
            tz2 tz2Var = tz2.a;
            if (a == tz2Var) {
                return tz2Var;
            }
        }
        return gfc.a;
    }
}
