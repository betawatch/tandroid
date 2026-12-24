package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzbf extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzbo zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbo zzboVar, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzboVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new zzbf(this.zzb, x13Var);
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbf) create((zzgr) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i == 0) {
            zzbe zzbeVar = new zzbe(this.zzb, null);
            this.zza = 1;
            Object b = v3f.b(zzbeVar, this);
            t23 t23Var = t23.a;
            if (b == t23Var) {
                return t23Var;
            }
        }
        return nuc.a;
    }
}
