package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzax extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzbaVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzax zzaxVar = new zzax(this.zzb, o13Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = amg.b(zzawVar, this);
        k23 k23Var = k23.a;
        return b == k23Var ? k23Var : b;
    }
}
