package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzfs extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzgbVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzfs(this.zzb, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        eu2 eu2Var;
        int i = this.zza;
        c4h.b(obj);
        if (i == 0) {
            eu2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((fu2) eu2Var).h(this);
            k23 k23Var = k23.a;
            if (h == k23Var) {
                return k23Var;
            }
        }
        return fce.a;
    }
}
