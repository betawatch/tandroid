package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzft extends uyb implements v05 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, o13 o13Var) {
        super(1, o13Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // hi0
    public final o13 create(o13 o13Var) {
        return new zzft(this.zzb, this.zzc, o13Var);
    }

    @Override // v05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((o13) obj)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = y7h.a(j, zzfsVar, this);
            k23 k23Var = k23.a;
            if (a == k23Var) {
                return k23Var;
            }
        }
        return fce.a;
    }
}
