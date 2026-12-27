package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzhu extends uyb implements j15 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhu(zzib zzibVar, String str, o13 o13Var) {
        super(2, o13Var);
        this.zza = zzibVar;
        this.zzb = str;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzhu(this.zza, this.zzb, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhu) create((zzgr) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        c4h.b(obj);
        return zzib.zzb(this.zza).zzb(this.zzb);
    }
}
