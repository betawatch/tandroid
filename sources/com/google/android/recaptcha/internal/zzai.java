package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzai extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzaj zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzai(zzxn zzxnVar, zzaj zzajVar, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzxnVar;
        this.zzc = zzajVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzai zzaiVar = new zzai(this.zzb, this.zzc, x13Var);
        zzaiVar.zzd = obj;
        return zzaiVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzai) create((zzhk) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzah zzahVar = new zzah(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = v3f.b(zzahVar, this);
        t23 t23Var = t23.a;
        return b == t23Var ? t23Var : b;
    }
}
