package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzft extends hob implements dv4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, dz2 dz2Var) {
        super(1, dz2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // yg0
    public final dz2 create(dz2 dz2Var) {
        return new zzft(this.zzb, this.zzc, dz2Var);
    }

    @Override // dv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((dz2) obj)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w6f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = m9f.a(j, zzfsVar, this);
            zz2 zz2Var = zz2.a;
            if (a == zz2Var) {
                return zz2Var;
            }
        }
        return mhc.a;
    }
}
