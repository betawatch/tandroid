package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzft extends i0c implements c15 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, x13 x13Var) {
        super(1, x13Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // ki0
    public final x13 create(x13 x13Var) {
        return new zzft(this.zzb, this.zzc, x13Var);
    }

    @Override // c15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((x13) obj)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = wpf.a(j, zzfsVar, this);
            t23 t23Var = t23.a;
            if (a == t23Var) {
                return t23Var;
            }
        }
        return nuc.a;
    }
}
