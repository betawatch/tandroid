package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzai extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzaj zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzai(zzxn zzxnVar, zzaj zzajVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzxnVar;
        this.zzc = zzajVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzai zzaiVar = new zzai(this.zzb, this.zzc, v13Var);
        zzaiVar.zzd = obj;
        return zzaiVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzai) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzah zzahVar = new zzah(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = q2f.b(zzahVar, this);
        r23 r23Var = r23.a;
        return b == r23Var ? r23Var : b;
    }
}
