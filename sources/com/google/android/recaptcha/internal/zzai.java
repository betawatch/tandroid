package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzai extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzaj zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzai(zzxn zzxnVar, zzaj zzajVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzxnVar;
        this.zzc = zzajVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzai zzaiVar = new zzai(this.zzb, this.zzc, o13Var);
        zzaiVar.zzd = obj;
        return zzaiVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzai) create((zzhk) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzah zzahVar = new zzah(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = amg.b(zzahVar, this);
        k23 k23Var = k23.a;
        return b == k23Var ? k23Var : b;
    }
}
