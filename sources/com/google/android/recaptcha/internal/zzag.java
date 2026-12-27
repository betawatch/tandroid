package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzag extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, o13Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = amg.b(zzafVar, this);
        k23 k23Var = k23.a;
        return b == k23Var ? k23Var : b;
    }
}
